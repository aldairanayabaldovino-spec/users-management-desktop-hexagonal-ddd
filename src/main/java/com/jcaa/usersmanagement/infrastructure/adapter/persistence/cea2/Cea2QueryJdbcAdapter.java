
package com.jcaa.usersmanagement.infrastructure.adapter.persistence.cea2;

import com.jcaa.usersmanagement.application.port.out.Cea2QueryPort;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class Cea2QueryJdbcAdapter implements Cea2QueryPort {

    private final Connection connection;

    public Cea2QueryJdbcAdapter(final Connection connection) {
        this.connection = Objects.requireNonNull(
                connection,
                "La conexión a CEA2 no puede ser nula."
        );
    }

    @Override
    public List<Map<String, Object>> ejecutarConsulta(
            final String identificador,
            final Map<String, Object> parametros) {

        final String sql = obtenerSql(identificador);

        try (PreparedStatement statement = connection.prepareStatement(sql)) {

            asignarParametros(statement, identificador, parametros);

            try (ResultSet resultSet = statement.executeQuery()) {
                return convertirResultados(resultSet);
            }

        } catch (final SQLException exception) {
            throw new IllegalStateException(
                    "Error al ejecutar la consulta CEA2: " + identificador,
                    exception
            );
        }
    }

    private String obtenerSql(final String identificador) {
        return switch (identificador) {

            case "CEA1" -> """
    SELECT e.documento,
           e.nombres,
           e.apellidos,
           p.nombre AS puesto,
           c.sueldo_base
    FROM empleado e
    INNER JOIN contrato c
        ON e.id_empleado = c.id_empleado
    INNER JOIN puesto p
        ON c.id_puesto = p.id_puesto
    WHERE c.estado = 'ACTIVO'
      AND c.sueldo_base = (
          SELECT MAX(sueldo_base)
          FROM contrato
          WHERE estado = 'ACTIVO'
      )
    """;

            case "CEA3" -> """
                SELECT e.nombres,
                       e.apellidos,
                       t.numero_trienio,
                       t.fecha_devengo,
                       t.importe
                FROM trienio t
                INNER JOIN contrato c
                    ON t.id_contrato = c.id_contrato
                INNER JOIN empleado e
                    ON c.id_empleado = e.id_empleado
                WHERE t.fecha_devengo BETWEEN ? AND ?
                ORDER BY t.fecha_devengo
                """;

            case "CEA4" -> """
                SELECT DISTINCT
                       e.documento,
                       e.nombres,
                       e.apellidos,
                       p.nombre AS puesto
                FROM empleado e
                INNER JOIN contrato c
                    ON e.id_empleado = c.id_empleado
                INNER JOIN puesto p
                    ON c.id_puesto = p.id_puesto
                WHERE c.estado = 'Activo'
                  AND (
                      LOWER(p.nombre) LIKE '%jefe%'
                      OR LOWER(p.nombre) LIKE '%gerente%'
                  )
                ORDER BY e.apellidos, e.nombres
                """;

            case "CEA7" -> """
                SELECT e.nombres,
                       e.apellidos,
                       d.nombre AS deduccion,
                       nd.importe
                FROM nomina_deduccion nd
                INNER JOIN deduccion d
                    ON nd.id_deduccion = d.id_deduccion
                INNER JOIN nomina n
                    ON nd.id_nomina = n.id_nomina
                INNER JOIN contrato c
                    ON n.id_contrato = c.id_contrato
                INNER JOIN empleado e
                    ON c.id_empleado = e.id_empleado
                WHERE LOWER(d.nombre) LIKE ?
                   OR LOWER(d.nombre) LIKE ?
                ORDER BY e.apellidos, e.nombres
                """;

            case "CEA14" -> """
                SELECT e.documento,
                       e.nombres,
                       e.apellidos,
                       TIMESTAMPDIFF(YEAR, e.fecha_nacimiento, ?) AS edad
                FROM empleado e
                WHERE TIMESTAMPDIFF(YEAR, e.fecha_nacimiento, ?) >= ?
                ORDER BY edad DESC
                """;

            default -> throw new IllegalArgumentException(
                    "Identificador de consulta no válido: " + identificador
            );
        };
    }

    private void asignarParametros(
            final PreparedStatement statement,
            final String identificador,
            final Map<String, Object> parametros) throws SQLException {

        if (parametros == null) {
            throw new IllegalArgumentException(
                    "Debe proporcionar los parámetros de la consulta."
            );
        }

        switch (identificador) {

            case "CEA1", "CEA4" -> {
                // Estas consultas no requieren parámetros.
            }

            case "CEA3" -> {
                statement.setObject(1, obtenerParametro(parametros, "fechaInicio"));
                statement.setObject(2, obtenerParametro(parametros, "fechaFin"));
            }

            case "CEA7" -> {
                statement.setObject(1, obtenerParametro(parametros, "filtroAdelanto"));
                statement.setObject(2, obtenerParametro(parametros, "filtroLibranza"));
            }

            case "CEA14" -> {
                final Object fechaReferencia =
                        obtenerParametro(parametros, "fechaReferencia");

                statement.setObject(1, fechaReferencia);
                statement.setObject(2, fechaReferencia);
                statement.setObject(3, obtenerParametro(parametros, "edadMinima"));
            }

            default -> throw new IllegalArgumentException(
                    "No se pueden asignar parámetros para: " + identificador
            );
        }
    }

    private Object obtenerParametro(
            final Map<String, Object> parametros,
            final String nombre) {

        if (!parametros.containsKey(nombre) || parametros.get(nombre) == null) {
            throw new IllegalArgumentException(
                    "Falta el parámetro obligatorio: " + nombre
            );
        }

        return parametros.get(nombre);
    }

    private List<Map<String, Object>> convertirResultados(
            final ResultSet resultSet) throws SQLException {

        final List<Map<String, Object>> resultados = new ArrayList<>();
        final ResultSetMetaData metadata = resultSet.getMetaData();
        final int cantidadColumnas = metadata.getColumnCount();

        while (resultSet.next()) {
            final Map<String, Object> fila = new LinkedHashMap<>();

            for (int i = 1; i <= cantidadColumnas; i++) {
                fila.put(
                        metadata.getColumnLabel(i),
                        resultSet.getObject(i)
                );
            }

            resultados.add(fila);
        }

        return resultados;
    }
}
