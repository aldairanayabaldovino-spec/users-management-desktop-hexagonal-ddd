package com.jcaa.usersmanagement.application.port.out;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public interface ResultadoExporter {

    Path exportar(
            String nombreConsulta,
            List<Map<String, Object>> resultados
    ) throws IOException;

    String obtenerFormato();
}