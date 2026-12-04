
package com.jcaa.usersmanagement.application.service;

import com.jcaa.usersmanagement.application.port.out.Cea2QueryPort;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class EjecutarConsultaCea2Service {

    private final Cea2QueryPort cea2QueryPort;

    public EjecutarConsultaCea2Service(
            final Cea2QueryPort cea2QueryPort) {

        this.cea2QueryPort = Objects.requireNonNull(
                cea2QueryPort,
                "El puerto de consultas CEA2 no puede ser nulo."
        );
    }

    public List<Map<String, Object>> ejecutar(
            final String identificador,
            final Map<String, Object> parametros) {

        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException(
                    "Debe indicar el identificador de la consulta."
            );
        }

        return cea2QueryPort.ejecutarConsulta(
                identificador.trim().toUpperCase(),
                parametros
        );
    }
}
