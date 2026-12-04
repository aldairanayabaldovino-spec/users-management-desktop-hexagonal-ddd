
package com.jcaa.usersmanagement.infrastructure.adapter.persistence.testconnection;

import com.jcaa.usersmanagement.infrastructure.adapter.persistence.config.DatabaseConfig;
import com.jcaa.usersmanagement.infrastructure.adapter.persistence.config.DatabaseConnectionFactory;
import com.jcaa.usersmanagement.infrastructure.config.AppProperties;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TiDBConnectionTest {

    public static void main(String[] args) {

        AppProperties properties = new AppProperties();

        DatabaseConfig config = new DatabaseConfig(
                properties.get("cea2.db.host"),
                properties.getInt("cea2.db.port"),
                properties.get("cea2.db.name"),
                properties.get("cea2.db.username"),
                properties.get("cea2.db.password")
        );

        String sql = "SELECT COUNT(*) AS total_empleados FROM empleado";

        try (Connection connection =
                     DatabaseConnectionFactory.createConnection(config)) {

            System.out.println("¡Conexión exitosa con TiDB Cloud!");
            System.out.println("Base de datos: "
                    + connection.getCatalog());

            try (PreparedStatement statement =
                         connection.prepareStatement(sql);
                 ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    int totalEmpleados = result.getInt("total_empleados");

                    System.out.println(
                            "Total de empleados: " + totalEmpleados
                    );

                    if (totalEmpleados == 6) {
                        System.out.println(
                                "VERIFICACIÓN EXITOSA: los 6 empleados están disponibles."
                        );
                    } else {
                        System.out.println(
                                "ADVERTENCIA: el total no coincide con los 6 registros esperados."
                        );
                    }
                }
            }

        } catch (Exception exception) {
            System.err.println("Error al conectar o consultar TiDB Cloud:");
            exception.printStackTrace();
        }
    }
}
