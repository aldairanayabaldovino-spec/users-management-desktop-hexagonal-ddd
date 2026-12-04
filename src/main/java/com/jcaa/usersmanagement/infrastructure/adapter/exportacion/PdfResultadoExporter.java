
package com.jcaa.usersmanagement.infrastructure.adapter.exportacion;

import com.jcaa.usersmanagement.application.port.out.ResultadoExporter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;

public class PdfResultadoExporter implements ResultadoExporter {

    @Override
    public Path exportar(
            final String nombreConsulta,
            final List<Map<String, Object>> resultados
    ) throws IOException {

        final Path directorio = Path.of("exportaciones");
        Files.createDirectories(directorio);

        final String nombreArchivo = nombreConsulta
                .replaceAll("[^a-zA-Z0-9_-]", "_")
                + ".pdf";

        final Path archivo = directorio.resolve(nombreArchivo);

        try (PDDocument documento = new PDDocument()) {

            PDPage pagina = new PDPage();
            documento.addPage(pagina);

            final PDType1Font fuente =
                    new PDType1Font(Standard14Fonts.FontName.HELVETICA);

            float posicionY = 750;

            try (PDPageContentStream contenido =
                    new PDPageContentStream(documento, pagina)) {

                contenido.beginText();
                contenido.setFont(fuente, 12);
                contenido.newLineAtOffset(50, posicionY);

                contenido.showText("Resultados de " + nombreConsulta);
                contenido.newLineAtOffset(0, -25);

                if (resultados.isEmpty()) {
                    contenido.showText("No se encontraron registros.");
                } else {
                    int numeroRegistro = 1;

                    for (Map<String, Object> fila : resultados) {

                        contenido.showText("Registro " + numeroRegistro);
                        contenido.newLineAtOffset(0, -18);

                        for (Map.Entry<String, Object> campo : fila.entrySet()) {

                            final String linea = campo.getKey()
                                    + ": "
                                    + (campo.getValue() == null
                                            ? ""
                                            : campo.getValue().toString());

                            contenido.showText(linea);
                            contenido.newLineAtOffset(0, -18);
                        }

                        contenido.newLineAtOffset(0, -10);
                        numeroRegistro++;
                    }
                }

                contenido.endText();
            }

            documento.save(archivo.toFile());
        }

        return archivo;
    }

    @Override
    public String obtenerFormato() {
        return "PDF";
    }
}
