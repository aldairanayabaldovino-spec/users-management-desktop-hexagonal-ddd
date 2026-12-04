
package com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli;

import com.jcaa.usersmanagement.application.service.ExportacionNotificationService;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.handler.CreateUserHandler;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.handler.DeleteUserHandler;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.handler.FindUserByIdHandler;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.handler.ListUsersHandler;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.handler.LoginHandler;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.handler.OperationHandler;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.handler.UpdateUserHandler;

import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.handler.CreateEmpleadoHandler;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.handler.DeleteEmpleadoHandler;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.handler.FindEmpleadoByIdHandler;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.handler.ListEmpleadosHandler;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.handler.UpdateEmpleadoHandler;

import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.io.ConsoleIO;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.io.UserResponsePrinter;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.io.EmpleadoResponsePrinter;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.menu.MenuOption;

import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.controller.UserController;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.controller.EmpleadoController;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.controller.Cea2QueryController;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.controller.ExportarResultadoController;

import jakarta.validation.ConstraintViolationException;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public final class UserManagementCli {

    private static final String BANNER =
            """
            ==========================================
                 Users Management System
            ==========================================""";

    private static final String MENU_BORDER =
            "  ==========================================";

    private final ExportacionNotificationService exportacionNotificationService;
    private final UserController userController;
    private final EmpleadoController empleadoController;
    private final Cea2QueryController cea2QueryController;
    private final ExportarResultadoController exportarResultadoController;
    private final ConsoleIO console;

    public void start() {
        console.println(BANNER);

        final UserResponsePrinter userPrinter =
                new UserResponsePrinter(console);

        final EmpleadoResponsePrinter empleadoPrinter =
                new EmpleadoResponsePrinter();

        runLoop(buildHandlers(userPrinter, empleadoPrinter));
    }

    private void runLoop(
            final Map<MenuOption, OperationHandler> handlers) {

        boolean running = true;

        while (running) {
            printMenu();

            final int choice = console.readInt("\n  Option: ");

            final Optional<MenuOption> option =
                    MenuOption.fromNumber(choice);

            if (option.isEmpty()) {
                console.println("  Invalid option. Please try again.");

            } else if (option.get() == MenuOption.EXIT) {
                console.println("\n  Goodbye!\n");
                running = false;

            } else {
                executeHandler(handlers, option.get());
            }
        }
    }

    private void executeHandler(
            final Map<MenuOption, OperationHandler> handlers,
            final MenuOption option) {

        try {
            final OperationHandler handler = handlers.get(option);

            if (handler == null) {
                console.println("  Option not implemented yet.");
                return;
            }

            handler.handle();

        } catch (final ConstraintViolationException exception) {
            console.println("  Validation errors:");

            exception.getConstraintViolations()
                    .forEach(violation ->
                            console.println("    - " + violation.getMessage()));

        } catch (final RuntimeException exception) {
            console.println("  Unexpected error: " + exception.getMessage());
        }
    }

    private Map<MenuOption, OperationHandler> buildHandlers(
            final UserResponsePrinter userPrinter,
            final EmpleadoResponsePrinter empleadoPrinter) {

        return Map.ofEntries(
                Map.entry(MenuOption.LIST_USERS,
                        new ListUsersHandler(userController, userPrinter)),

                Map.entry(MenuOption.FIND_USER,
                        new FindUserByIdHandler(userController, console, userPrinter)),

                Map.entry(MenuOption.CREATE_USER,
                        new CreateUserHandler(userController, console, userPrinter)),

                Map.entry(MenuOption.UPDATE_USER,
                        new UpdateUserHandler(userController, console, userPrinter)),

                Map.entry(MenuOption.DELETE_USER,
                        new DeleteUserHandler(userController, console)),

                Map.entry(MenuOption.LOGIN,
                        new LoginHandler(userController, console, userPrinter)),

                Map.entry(MenuOption.LIST_EMPLEADOS,
                        new ListEmpleadosHandler(empleadoController, empleadoPrinter)),

                Map.entry(MenuOption.FIND_EMPLEADO,
                        new FindEmpleadoByIdHandler(empleadoController, console, empleadoPrinter)),

                Map.entry(MenuOption.CREATE_EMPLEADO,
                        new CreateEmpleadoHandler(empleadoController, console, empleadoPrinter)),

                Map.entry(MenuOption.UPDATE_EMPLEADO,
                        new UpdateEmpleadoHandler(empleadoController, console, empleadoPrinter)),

                Map.entry(MenuOption.DELETE_EMPLEADO,
                        new DeleteEmpleadoHandler(empleadoController, console, empleadoPrinter)),

                Map.entry(MenuOption.CEA1,
                        crearHandlerConsulta("CEA1", Map.of())),

                Map.entry(MenuOption.CEA3,
                        crearHandlerConsulta("CEA3", Map.of(
                                "fechaInicio", "2020-01-01",
                                "fechaFin", "2026-12-31"
                        ))),

                Map.entry(MenuOption.CEA4,
                        crearHandlerConsulta("CEA4", Map.of())),

                Map.entry(MenuOption.CEA7,
                        crearHandlerConsulta("CEA7", Map.of(
                                "filtroAdelanto", "%adelanto%",
                                "filtroLibranza", "%libranza%"
                        ))),

                Map.entry(MenuOption.CEA14,
                        crearHandlerConsulta("CEA14", Map.of(
                                "fechaReferencia", "2026-12-03",
                                "edadMinima", 58
                        )))
        );
    }

    private OperationHandler crearHandlerConsulta(
            final String identificador,
            final Map<String, Object> parametros) {

        return () -> {
            console.println("\n  Ejecutando consulta " + identificador + "...");

            final List<Map<String, Object>> resultados =
                    cea2QueryController.ejecutarConsulta(
                            identificador,
                            parametros
                    );

            console.println("\n  Resultados de " + identificador + ":");

            if (resultados.isEmpty()) {
                console.println("  No se encontraron registros.");
            } else {
                for (final Map<String, Object> fila : resultados) {
                    console.println("------------------------------------------");

                    fila.forEach((columna, valor) ->
                            console.println("  " + columna + ": " + valor));
                }

                console.println("------------------------------------------");
            }

            console.println("  Total de registros: " + resultados.size());

            solicitarExportacion(identificador, resultados);
        };
    }


private void solicitarExportacion(
        final String identificador,
        final List<Map<String, Object>> resultados) {

    console.println("\n  ¿Desea exportar los resultados?");
    console.println("    [1] JSON");
    console.println("    [2] Excel (.xlsx)");
    console.println("    [3] PDF");
    console.println("    [0] Volver al menú");

    final int opcion = console.readInt("\n  Formato: ");

    final String formato = switch (opcion) {
        case 1 -> "JSON";
        case 2 -> "EXCEL";
        case 3 -> "PDF";
        case 0 -> null;
        default -> {
            console.println("  Formato no válido.");
            yield null;
        }
    };

    if (formato == null) {
        console.println("  No se realizó ninguna exportación.");
        return;
    }

    try {
        final Path archivo = exportarResultadoController.exportar(
                identificador,
                resultados,
                formato
        );

        console.println("\n  Exportación realizada correctamente.");
        console.println("  Formato: " + formato);
        console.println("  Archivo: " + archivo.toAbsolutePath());
        console.println("  Registros exportados: " + resultados.size());

        // Notificar la exportación mediante correo electrónico.
        final String destinatario =
                System.getenv("SMTP_NOTIFICATION_TO_ADDRESS");

        if (destinatario == null || destinatario.isBlank()) {
            console.println("\n  No se envió la notificación: "
                    + "no está configurado el destinatario.");
            return;
        }

        try {
            exportacionNotificationService.notificarExportacion(
                    destinatario,
                    "Destinatario",
                    identificador,
                    formato,
                    resultados.size()
            );

            console.println("\n  Notificación enviada correctamente.");

        } catch (final Exception exception) {
            console.println("\n  El archivo se generó correctamente, "
                    + "pero no se pudo enviar el correo.");
            console.println("  Detalle: " + exception.getMessage());
        }

    } catch (final IOException exception) {
        console.println("\n  Error al generar el archivo: "
                + exception.getMessage());
    }
}

    private void printMenu() {
        console.println();
        console.println(MENU_BORDER);
        console.println("    Main Menu");
        console.println(MENU_BORDER);

        for (final MenuOption option : MenuOption.values()) {
            console.printf("    [%d] %s%n",
                    option.getNumber(), option.getDescription());
        }

        console.println(MENU_BORDER);
    }
}
