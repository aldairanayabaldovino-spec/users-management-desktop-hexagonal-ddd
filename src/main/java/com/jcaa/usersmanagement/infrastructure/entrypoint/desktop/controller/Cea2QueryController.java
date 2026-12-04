
package com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.controller;

import com.jcaa.usersmanagement.application.service.EjecutarConsultaCea2Service;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public final class Cea2QueryController {

    private final EjecutarConsultaCea2Service ejecutarConsultaCea2Service;

    public List<Map<String, Object>> ejecutarConsulta(
            final String identificador,
            final Map<String, Object> parametros) {

        return ejecutarConsultaCea2Service.ejecutar(
                identificador,
                parametros
        );
    }
}
