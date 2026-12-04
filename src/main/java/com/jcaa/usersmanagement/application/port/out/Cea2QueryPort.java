package com.jcaa.usersmanagement.application.port.out;

import java.util.List;
import java.util.Map;

public interface Cea2QueryPort {

    List<Map<String, Object>> ejecutarConsulta(
            String identificador,
            Map<String, Object> parametros
    );
}