package com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.controller;

import com.jcaa.usersmanagement.application.service.ExportarResultadoService;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public final class ExportarResultadoController {

    private final ExportarResultadoService exportarResultadoService;

    public Path exportar(
            final String nombreConsulta,
            final List<Map<String, Object>> resultados,
            final String formato
    ) throws IOException {

        return exportarResultadoService.exportar(
                nombreConsulta,
                resultados,
                formato
        );
    }
}