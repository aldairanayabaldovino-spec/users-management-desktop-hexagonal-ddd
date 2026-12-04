package com.jcaa.usersmanagement.application.service;

import com.jcaa.usersmanagement.application.port.out.ResultadoExporter;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class ExportarResultadoService {

    private final List<ResultadoExporter> exportadores;

    public ExportarResultadoService(
            final List<ResultadoExporter> exportadores) {

        this.exportadores = List.copyOf(
                Objects.requireNonNull(exportadores)
        );
    }

    public Path exportar(
            final String nombreConsulta,
            final List<Map<String, Object>> resultados,
            final String formato
    ) throws IOException {

        if (formato == null || formato.isBlank()) {
            throw new IllegalArgumentException(
                    "Debe indicar el formato de exportación."
            );
        }

        final ResultadoExporter exportador = exportadores.stream()
                .filter(item -> item.obtenerFormato()
                        .equalsIgnoreCase(formato.trim()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Formato de exportación no soportado: " + formato
                ));

        return exportador.exportar(nombreConsulta, resultados);
    }
}