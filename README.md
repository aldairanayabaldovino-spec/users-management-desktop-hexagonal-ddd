# Gestión de Usuarios y Empleados - CEA

Aplicación de escritorio desarrollada en Java que permite gestionar usuarios y empleados mediante operaciones CRUDL (crear, consultar, actualizar, eliminar y listar). El proyecto utiliza arquitectura hexagonal, principios de Domain-Driven Design (DDD), consultas SQL mediante JDBC, generación de reportes y notificaciones por correo electrónico.

El sistema también incorpora funcionalidades de consulta y exportación de información relacionadas con las actividades CEA, permitiendo obtener resultados desde una base de datos en la nube y generar archivos en diferentes formatos.

## Tecnologías utilizadas

- **Java 17:** lenguaje de programación utilizado para el desarrollo de la aplicación.
- **Maven:** herramienta para la gestión de dependencias y construcción del proyecto.
- **MySQL:** sistema de gestión de bases de datos utilizado para la persistencia de usuarios y empleados.
- **TiDB Cloud:** servicio de base de datos en la nube utilizado para las consultas CEA2.
- **JDBC:** tecnología utilizada para establecer conexiones y ejecutar consultas SQL.
- **JSON:** formato utilizado para la exportación de resultados.
- **Excel (.xlsx):** formato utilizado para generar archivos de hojas de cálculo.
- **PDF:** formato utilizado para generar documentos con los resultados de las consultas.
- **JavaMail:** biblioteca utilizada para implementar el envío de correos electrónicos.
- **Brevo:** servicio SMTP utilizado para el envío de notificaciones.
- **JUnit 5:** framework utilizado para las pruebas unitarias.
- **JaCoCo:** herramienta utilizada para medir la cobertura de las pruebas.
- **Apache NetBeans:** entorno de desarrollo utilizado para trabajar con el proyecto.

## Arquitectura del proyecto

El proyecto está organizado siguiendo los principios de la arquitectura hexagonal, separando las responsabilidades del sistema en diferentes capas:

- **Dominio:** contiene los modelos, objetos de valor, eventos, excepciones y patrones relacionados con las reglas del negocio.
- **Aplicación:** contiene los casos de uso, servicios y puertos que coordinan las operaciones del sistema.
- **Infraestructura:** contiene los adaptadores, mecanismos de persistencia, conexiones a bases de datos, configuración y componentes de entrada y salida.

Esta organización permite mantener una separación entre la lógica del negocio y los detalles técnicos de infraestructura.

## Elementos de Domain-Driven Design implementados

### Modelo de dominio

`EmpleadoModel` representa al empleado y utiliza objetos de valor para manejar sus datos principales.

### Objetos de valor (Value Objects)

Se implementaron:

- `NombreEmpleado`
- `DocumentoEmpleado`
- `CargoEmpleado`
- `Salario`

Estas clases centralizan validaciones y representan conceptos del dominio.

### Eventos de dominio

Se implementaron:

- `EmpleadoRegistradoDomainEvent`
- `EmpleadoActualizadoDomainEvent`

Representan hechos importantes relacionados con los empleados. Las clases están creadas y probadas, aunque su publicación y consumo todavía no están conectados al flujo de los casos de uso.

### Fábrica (Factory)

`EmpleadoFactory` permite crear instancias de `EmpleadoModel` centralizando el proceso de construcción.

### Especificación (Specification)

`EmpleadoConSalarioMinimoSpecification` permite comprobar si un empleado cumple una condición relacionada con su salario mínimo.

### Excepciones de dominio

`EmpleadoInvalidoException` representa errores relacionados con datos inválidos de un empleado.

## Funcionalidades del sistema

### Gestión de usuarios

La aplicación permite realizar las siguientes operaciones:

- Registrar usuarios.
- Consultar usuarios.
- Actualizar información de usuarios.
- Eliminar usuarios.
- Listar usuarios registrados.

### Gestión de empleados

Se implementan las operaciones CRUDL para la administración de empleados:

- Registrar empleados.
- Consultar empleados por identificador.
- Actualizar información de empleados.
- Eliminar empleados.
- Listar empleados registrados.

### Consultas CEA2 mediante JDBC

El proyecto incorpora un módulo de consultas que permite recuperar información desde una base de datos TiDB Cloud mediante JDBC.

Se implementaron cinco consultas identificadas como:

- CEA1.
- CEA3.
- CEA4.
- CEA7.
- CEA14.

Las consultas utilizan JDBC y `PreparedStatement` para ejecutar instrucciones SQL y obtener los resultados de la base de datos.

La conexión permite trabajar con información alojada en TiDB Cloud sin depender de una instancia local para este módulo.

### Exportación de resultados

El sistema permite exportar los resultados obtenidos de las consultas CEA2 en tres formatos:

- **JSON:** genera archivos con los resultados estructurados en formato JSON.
- **Excel (.xlsx):** genera hojas de cálculo con la información consultada.
- **PDF:** genera documentos con los resultados de las consultas.

Los archivos generados se almacenan en el directorio `exportaciones` del proyecto.

La exportación está integrada con el flujo de consultas, permitiendo seleccionar el formato deseado desde la interfaz de consola.

### Notificaciones por correo electrónico

Se integró un mecanismo de notificación mediante correo electrónico utilizando JavaMail y el servicio SMTP de Brevo.

Después de realizar una exportación, el sistema intenta enviar una notificación al destinatario configurado.

El mensaje incluye información relacionada con:

- Identificador de la consulta.
- Fecha y hora de la exportación.
- Formato del archivo generado.
- Cantidad de registros exportados.

El envío de notificaciones está separado mediante un puerto de salida y un adaptador de infraestructura, manteniendo los principios de la arquitectura hexagonal.

Si ocurre un error durante el envío del correo, el sistema informa la situación al usuario y conserva el archivo exportado.

## Persistencia y conexión a bases de datos

El proyecto utiliza mecanismos de conexión y persistencia diferenciados según las funcionalidades:

- **MySQL:** utilizado para la persistencia de usuarios y empleados.
- **TiDB Cloud:** utilizado para ejecutar las consultas CEA2.
- **JDBC:** utilizado para la comunicación con la base de datos y la ejecución de consultas SQL.

La configuración de las conexiones se administra mediante los componentes de infraestructura del proyecto.

## Pruebas

El proyecto incluye pruebas unitarias para verificar el comportamiento de los modelos, objetos de valor, eventos, excepciones y patrones implementados.

También se realizaron verificaciones funcionales de las consultas y funcionalidades de exportación y notificación.

Entre las pruebas realizadas se encuentran:

- Ejecución de las consultas CEA2.
- Recuperación de registros desde TiDB Cloud.
- Exportación de resultados a JSON.
- Generación de archivos Excel.
- Generación de documentos PDF.
- Envío real de notificaciones mediante Brevo.
- Simulación de errores de conexión SMTP.
- Verificación de que los archivos exportados se conservan cuando ocurre un fallo en el envío del correo.

La cobertura de las pruebas unitarias se verifica mediante JaCoCo.

## Configuración y ejecución

### Requisitos

Para ejecutar el proyecto se requiere:

- Java Development Kit (JDK) 17.
- Apache NetBeans.
- Maven.
- Acceso a las bases de datos correspondientes.
- Configuración de las variables de entorno necesarias para las conexiones y el servicio de correo electrónico.

### Apertura del proyecto

1. Abrir Apache NetBeans.
2. Seleccionar la opción para abrir un proyecto existente.
3. Ubicar la carpeta del proyecto.
4. Abrirlo como proyecto Maven.
5. Esperar a que Maven resuelva las dependencias.
6. Ejecutar la construcción del proyecto mediante Clean and Build.
7. Ejecutar la clase principal de la aplicación.

### Configuración del correo electrónico

Para habilitar el envío de notificaciones mediante Brevo, se deben configurar las siguientes variables de entorno:

| Variable | Descripción |
|---|---|
| `SMTP_HOST` | Servidor SMTP de Brevo. |
| `SMTP_PORT` | Puerto de conexión SMTP. |
| `SMTP_USERNAME` | Usuario SMTP proporcionado por Brevo. |
| `SMTP_PASSWORD` | Contraseña SMTP. |
| `SMTP_FROM_ADDRESS` | Dirección de correo remitente verificada. |
| `SMTP_FROM_NAME` | Nombre del remitente. |
| `SMTP_NOTIFICATION_TO_ADDRESS` | Dirección de correo que recibirá las notificaciones. |

Las credenciales deben configurarse mediante variables de entorno y no deben almacenarse directamente en el código fuente ni publicarse en el repositorio.

## Estructura general del proyecto

El proyecto se organiza en los siguientes componentes principales:

- `domain`: modelos, objetos de valor, eventos y excepciones del dominio.
- `application`: servicios, casos de uso y puertos de comunicación.
- `infrastructure`: adaptadores, persistencia, configuración y conexiones externas.
- `exportaciones`: directorio destinado a almacenar los archivos generados por las consultas.

La estructura mantiene la separación de responsabilidades y facilita la incorporación de nuevas funcionalidades.

## Propósito académico

Este proyecto se desarrolla como parte de las actividades de Desarrollo de Software, con el propósito de aplicar arquitectura hexagonal, conceptos de Domain-Driven Design, patrones de diseño, pruebas automatizadas, persistencia de datos, consultas SQL, generación de reportes, integración de servicios externos y control de versiones con Git.

El desarrollo permite integrar los conocimientos adquiridos durante las actividades académicas en una aplicación de escritorio organizada por capas y orientada a la separación de responsabilidades.