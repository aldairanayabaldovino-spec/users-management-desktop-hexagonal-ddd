package com.jcaa.usersmanagement.infrastructure.adapter.exportacion;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jcaa.usersmanagement.application.port.out.ResultadoExporter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public class JsonResultadoExporter implements ResultadoExporter {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public Path exportar(
            final String nombreConsulta,
            final List<Map<String, Object>> resultados
    ) throws IOException {

        final Path directorio = Path.of("exportaciones");
        Files.createDirectories(directorio);

        final String nombreArchivo = nombreConsulta
                .replaceAll("[^a-zA-Z0-9_-]", "_")
                + ".json";

        final Path archivo = directorio.resolve(nombreArchivo);

        objectMapper.writerWithDefaultPrettyPrinter()
                .writeValue(archivo.toFile(), resultados);

        return archivo;
    }

    @Override
    public String obtenerFormato() {
        return "JSON";
    }
}