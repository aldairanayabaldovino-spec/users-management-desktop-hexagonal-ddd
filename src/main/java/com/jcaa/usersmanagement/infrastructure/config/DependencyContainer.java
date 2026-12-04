
package com.jcaa.usersmanagement.infrastructure.config;

import com.jcaa.usersmanagement.application.port.in.CreateUserUseCase;
import com.jcaa.usersmanagement.application.port.in.DeleteUserUseCase;
import com.jcaa.usersmanagement.application.port.in.GetAllUsersUseCase;
import com.jcaa.usersmanagement.application.port.in.GetUserByIdUseCase;
import com.jcaa.usersmanagement.application.port.in.LoginUseCase;
import com.jcaa.usersmanagement.application.port.in.UpdateUserUseCase;

import com.jcaa.usersmanagement.application.port.in.CreateEmpleadoUseCase;
import com.jcaa.usersmanagement.application.port.in.DeleteEmpleadoUseCase;
import com.jcaa.usersmanagement.application.port.in.GetAllEmpleadosUseCase;
import com.jcaa.usersmanagement.application.port.in.GetEmpleadoByIdUseCase;
import com.jcaa.usersmanagement.application.port.in.UpdateEmpleadoUseCase;

import com.jcaa.usersmanagement.application.service.CreateUserService;
import com.jcaa.usersmanagement.application.service.DeleteUserService;
import com.jcaa.usersmanagement.application.service.EmailNotificationService;
import com.jcaa.usersmanagement.application.service.ExportacionNotificationService;
import com.jcaa.usersmanagement.application.service.GetAllUsersService;
import com.jcaa.usersmanagement.application.service.GetUserByIdService;
import com.jcaa.usersmanagement.application.service.LoginService;
import com.jcaa.usersmanagement.application.service.UpdateUserService;

import com.jcaa.usersmanagement.application.service.CreateEmpleadoService;
import com.jcaa.usersmanagement.application.service.DeleteEmpleadoService;
import com.jcaa.usersmanagement.application.service.GetAllEmpleadosService;
import com.jcaa.usersmanagement.application.service.GetEmpleadoByIdService;
import com.jcaa.usersmanagement.application.service.UpdateEmpleadoService;
import com.jcaa.usersmanagement.application.service.EjecutarConsultaCea2Service;
import com.jcaa.usersmanagement.application.service.ExportarResultadoService;

import com.jcaa.usersmanagement.infrastructure.adapter.email.JavaMailEmailSenderAdapter;
import com.jcaa.usersmanagement.infrastructure.adapter.email.SmtpConfig;
import com.jcaa.usersmanagement.infrastructure.adapter.exportacion.JsonResultadoExporter;
import com.jcaa.usersmanagement.infrastructure.adapter.exportacion.ExcelResultadoExporter;
import com.jcaa.usersmanagement.infrastructure.adapter.exportacion.PdfResultadoExporter;
import com.jcaa.usersmanagement.infrastructure.adapter.persistence.cea2.Cea2QueryJdbcAdapter;
import com.jcaa.usersmanagement.infrastructure.adapter.persistence.config.DatabaseConfig;
import com.jcaa.usersmanagement.infrastructure.adapter.persistence.config.DatabaseConnectionFactory;
import com.jcaa.usersmanagement.infrastructure.adapter.persistence.repository.UserRepositoryMySQL;
import com.jcaa.usersmanagement.infrastructure.adapter.persistence.memory.EmpleadoRepositoryMemory;

import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.controller.UserController;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.controller.EmpleadoController;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.controller.Cea2QueryController;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.controller.ExportarResultadoController;

import java.sql.Connection;
import java.util.List;
import jakarta.validation.Validator;

public final class DependencyContainer {

    private static final String DB_HOST = "db.host";
    private static final String DB_PORT = "db.port";
    private static final String DB_NAME = "db.name";
    private static final String DB_USER = "db.username";
    private static final String DB_PASSWORD = "db.password";

    private static final String CEA2_DB_HOST = "cea2.db.host";
    private static final String CEA2_DB_PORT = "cea2.db.port";
    private static final String CEA2_DB_NAME = "cea2.db.name";
    private static final String CEA2_DB_USER = "cea2.db.username";
    private static final String CEA2_DB_PASSWORD = "cea2.db.password";

    private static final String SMTP_HOST = "smtp.host";
    private static final String SMTP_PORT = "smtp.port";
    private static final String SMTP_USER = "smtp.username";
    private static final String SMTP_PASSWORD = "smtp.password";
    private static final String SMTP_FROM = "smtp.from.address";
    private static final String SMTP_FROM_NAME = "smtp.from.name";

    private final UserController userController;
    private final EmpleadoController empleadoController;
    private final ExportarResultadoController exportarResultadoController;
    private final ExportacionNotificationService exportacionNotificationService;

    private Cea2QueryController cea2QueryController;

    private Connection cea2Connection;
    private final AppProperties properties;

    public DependencyContainer() {
        this.properties = new AppProperties();

        final Connection connection =
                buildDatabaseConnection(properties);

        final UserRepositoryMySQL userRepository =
                new UserRepositoryMySQL(connection);

        final EmpleadoRepositoryMemory empleadoRepository =
                new EmpleadoRepositoryMemory();

        final JavaMailEmailSenderAdapter emailSender =
                new JavaMailEmailSenderAdapter(
                        buildSmtpConfig(properties)
                );

        final EmailNotificationService emailNotification =
                new EmailNotificationService(emailSender);

        this.exportacionNotificationService =
                new ExportacionNotificationService(emailSender);

        final ExportarResultadoService exportarResultadoService =
                new ExportarResultadoService(
                        List.of(
                                new JsonResultadoExporter(),
                                new ExcelResultadoExporter(),
                                new PdfResultadoExporter()
                        )
                );

        this.exportarResultadoController =
                new ExportarResultadoController(exportarResultadoService);

        final Validator validator =
                ValidatorProvider.buildValidator();

        final CreateUserUseCase createUserUseCase =
                new CreateUserService(
                        userRepository,
                        userRepository,
                        emailNotification,
                        validator
                );

        final UpdateUserUseCase updateUserUseCase =
                new UpdateUserService(
                        userRepository,
                        userRepository,
                        userRepository,
                        emailNotification,
                        validator
                );

        final DeleteUserUseCase deleteUserUseCase =
                new DeleteUserService(
                        userRepository,
                        userRepository,
                        validator
                );

        final GetUserByIdUseCase getUserByIdUseCase =
                new GetUserByIdService(
                        userRepository,
                        validator
                );

        final GetAllUsersUseCase getAllUsersUseCase =
                new GetAllUsersService(userRepository);

        final LoginUseCase loginUseCase =
                new LoginService(
                        userRepository,
                        validator
                );

        this.userController = new UserController(
                createUserUseCase,
                updateUserUseCase,
                deleteUserUseCase,
                getUserByIdUseCase,
                getAllUsersUseCase,
                loginUseCase
        );

        final CreateEmpleadoUseCase createEmpleadoUseCase =
                new CreateEmpleadoService(
                        empleadoRepository,
                        empleadoRepository
                );

        final GetEmpleadoByIdUseCase getEmpleadoByIdUseCase =
                new GetEmpleadoByIdService(empleadoRepository);

        final GetAllEmpleadosUseCase getAllEmpleadosUseCase =
                new GetAllEmpleadosService(empleadoRepository);

        final UpdateEmpleadoUseCase updateEmpleadoUseCase =
                new UpdateEmpleadoService(empleadoRepository);

        final DeleteEmpleadoUseCase deleteEmpleadoUseCase =
                new DeleteEmpleadoService(empleadoRepository);

        this.empleadoController = new EmpleadoController(
                createEmpleadoUseCase,
                getEmpleadoByIdUseCase,
                getAllEmpleadosUseCase,
                updateEmpleadoUseCase,
                deleteEmpleadoUseCase
        );
    }

    public UserController userController() {
        return userController;
    }

    public EmpleadoController empleadoController() {
        return empleadoController;
    }

    public ExportarResultadoController exportarResultadoController() {
        return exportarResultadoController;
    }

    public ExportacionNotificationService exportacionNotificationService() {
        return exportacionNotificationService;
    }

    public synchronized Cea2QueryController cea2QueryController() {
        if (cea2QueryController == null) {
            cea2QueryController = new Cea2QueryController(
                    ejecutarConsultaCea2Service()
            );
        }

        return cea2QueryController;
    }

    public synchronized Connection cea2Connection() {
        try {
            if (cea2Connection == null || cea2Connection.isClosed()) {
                cea2Connection =
                        buildCea2DatabaseConnection(properties);
            }

            return cea2Connection;

        } catch (java.sql.SQLException exception) {
            throw new IllegalStateException(
                    "No se pudo verificar la conexión con TiDB Cloud.",
                    exception
            );
        }
    }

    public Cea2QueryJdbcAdapter cea2QueryAdapter() {
        return new Cea2QueryJdbcAdapter(cea2Connection());
    }

    public EjecutarConsultaCea2Service ejecutarConsultaCea2Service() {
        return new EjecutarConsultaCea2Service(
                cea2QueryAdapter()
        );
    }

    private static Connection buildDatabaseConnection(
            final AppProperties properties) {

        final DatabaseConfig config = new DatabaseConfig(
                properties.get(DB_HOST),
                properties.getInt(DB_PORT),
                properties.get(DB_NAME),
                properties.get(DB_USER),
                properties.get(DB_PASSWORD),
                false
        );

        return DatabaseConnectionFactory.createConnection(config);
    }

    private static Connection buildCea2DatabaseConnection(
            final AppProperties properties) {

        final DatabaseConfig config = new DatabaseConfig(
                properties.get(CEA2_DB_HOST),
                properties.getInt(CEA2_DB_PORT),
                properties.get(CEA2_DB_NAME),
                properties.get(CEA2_DB_USER),
                properties.get(CEA2_DB_PASSWORD),
                true
        );

        return DatabaseConnectionFactory.createConnection(config);
    }

    private static SmtpConfig buildSmtpConfig(
            final AppProperties properties) {

        return new SmtpConfig(
                properties.get(SMTP_HOST),
                properties.getInt(SMTP_PORT),
                properties.get(SMTP_USER),
                properties.get(SMTP_PASSWORD),
                properties.get(SMTP_FROM),
                properties.get(SMTP_FROM_NAME)
        );
    }
}
