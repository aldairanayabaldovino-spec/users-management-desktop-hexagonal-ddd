package com.jcaa.usersmanagement.infrastructure.adapter.exportacion;

import com.jcaa.usersmanagement.application.port.out.ResultadoExporter;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelResultadoExporter implements ResultadoExporter {

    @Override
    public Path exportar(
            final String nombreConsulta,
            final List<Map<String, Object>> resultados
    ) throws IOException {

        final Path directorio = Path.of("exportaciones");
        Files.createDirectories(directorio);

        final String nombreArchivo = nombreConsulta
                .replaceAll("[^a-zA-Z0-9_-]", "_")
                + ".xlsx";

        final Path archivo = directorio.resolve(nombreArchivo);

        try (Workbook workbook = new XSSFWorkbook()) {

            final Sheet sheet = workbook.createSheet("Resultados");

            if (!resultados.isEmpty()) {

                final Map<String, Object> primeraFila = resultados.get(0);
                final Row encabezado = sheet.createRow(0);

                int columna = 0;

                for (String nombreColumna : primeraFila.keySet()) {
                    encabezado.createCell(columna++).setCellValue(nombreColumna);
                }

                int numeroFila = 1;

                for (Map<String, Object> resultado : resultados) {
                    final Row fila = sheet.createRow(numeroFila++);
                    columna = 0;

                    for (Object valor : resultado.values()) {
                        fila.createCell(columna++)
                                .setCellValue(valor == null ? "" : valor.toString());
                    }
                }

                for (int i = 0; i < primeraFila.size(); i++) {
                    sheet.autoSizeColumn(i);
                }
            }

            try (OutputStream output = Files.newOutputStream(archivo)) {
                workbook.write(output);
            }
        }

        return archivo;
    }

    @Override
    public String obtenerFormato() {
        return "EXCEL";
    }
}