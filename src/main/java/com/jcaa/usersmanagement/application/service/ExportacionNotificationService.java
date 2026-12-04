package com.jcaa.usersmanagement.application.service;

import com.jcaa.usersmanagement.application.port.out.EmailSenderPort;
import com.jcaa.usersmanagement.domain.model.EmailDestinationModel;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ExportacionNotificationService {

    private final EmailSenderPort emailSenderPort;

    public void notificarExportacion(
            String destinatarioEmail,
            String destinatarioNombre,
            String nombreConsulta,
            String formato,
            int cantidadRegistros) {

        String fecha = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")
        );

        String asunto = "Exportación de consulta CEA2 - " + nombreConsulta;

        String cuerpo = """
                Se ha realizado una exportación de resultados.

                Consulta: %s
                Fecha: %s
                Formato: %s
                Cantidad de registros: %d

                Este es un mensaje automático del sistema CEA Nómina.
                """.formatted(
                nombreConsulta,
                fecha,
                formato,
                cantidadRegistros
        );

        EmailDestinationModel destino = new EmailDestinationModel(
                destinatarioEmail,
                destinatarioNombre,
                asunto,
                cuerpo
        );

        emailSenderPort.send(destino);
    }
}