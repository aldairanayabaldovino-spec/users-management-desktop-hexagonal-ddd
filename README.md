Gestión de Usuarios y Empleados -- Caso de Estudio Asignado 2
Aplicación de consola desarrollada en Java 17 para la gestión de
usuarios y empleados mediante operaciones CRUDL (crear, consultar,
actualizar, eliminar y listar). El proyecto utiliza arquitectura
hexagonal y principios de Domain-Driven Design (DDD).

Como parte de la Unidad 4 de Desarrollo de Software, se incorporó un
módulo de cinco consultas del Caso de Estudio Asignado número 2 (CEA
2). Las consultas se ejecutan mediante JDBC contra una base de datos
remota en TiDB Cloud y sus resultados pueden exportarse a JSON, Excel y
PDF, con opción de enviar una notificación por correo electrónico.
Tecnologías utilizadas
- Java 17: lenguaje de programación.
- Maven: gestión de dependencias y construcción.
- MySQL: persistencia de usuarios y empleados.
- TiDB Cloud: base de datos relacional remota para las consultas
  del CEA 2.
- JDBC y PreparedStatement: conexión y ejecución de consultas SQL
  parametrizadas.
- JSON, Excel (.xlsx) y PDF: formatos de exportación.
- JavaMail: integración para el envío de correo.
- Brevo: proveedor SMTP utilizado para las notificaciones.
- JUnit 5: pruebas unitarias.
- JaCoCo: medición de cobertura.
- Apache NetBeans: entorno de desarrollo.
Arquitectura del proyecto
El proyecto sigue los principios de arquitectura hexagonal y separa las
responsabilidades en:
- Dominio: modelos, objetos de valor, eventos, excepciones y
  reglas del negocio.
- Aplicación: casos de uso, servicios y puertos que coordinan las
  operaciones.
- Infraestructura: adaptadores, persistencia, conexiones a bases
  de datos, configuración y componentes de entrada y salida.
Esta separación mantiene la lógica del negocio independiente de los
detalles técnicos.
Elementos de Domain-Driven Design implementados
Modelo de dominio
EmpleadoModel representa al empleado y utiliza objetos de valor para
manejar y validar sus datos principales.
Objetos de valor
Se implementaron NombreEmpleado, DocumentoEmpleado, CargoEmpleado
y Salario. Estas clases centralizan validaciones y representan
conceptos propios del dominio.
Eventos de dominio
Se implementaron EmpleadoRegistradoDomainEvent y
EmpleadoActualizadoDomainEvent. Representan hechos importantes
relacionados con los empleados. Las clases están creadas y probadas,
aunque su publicación y consumo todavía no están conectados al flujo de
los casos de uso.
Fábrica
EmpleadoFactory centraliza la creación de instancias de
EmpleadoModel.
Especificación
EmpleadoConSalarioMinimoSpecification permite comprobar si un empleado
cumple una condición relacionada con su salario mínimo.
Excepciones de dominio
EmpleadoInvalidoException representa errores relacionados con datos
inválidos de un empleado.
Funcionalidades
Gestión de usuarios
- Registrar usuarios.
- Consultar usuarios.
- Actualizar información de usuarios.
- Eliminar usuarios.
- Listar usuarios registrados.
Gestión de empleados
- Registrar empleados.
- Consultar empleados por identificador.
- Actualizar información de empleados.
- Eliminar empleados.
- Listar empleados registrados.
Consultas del Caso de Estudio Asignado 2 (CEA 2)
Se implementaron cinco consultas seleccionadas del listado de preguntas
del CEA 2. Sus identificadores originales son CEA 1, CEA 3, CEA 4, CEA 7
y CEA 14. Estos números identifican las preguntas del caso de estudio y
no representan casos de estudio diferentes.

Las consultas se ejecutan desde el menú de consola mediante JDBC y
PreparedStatement.
CEA 1 -- Empleado con el sueldo base más alto
- Qué consulta: identifica al empleado o empleados que tienen el
  sueldo base más alto entre los contratos activos.
- Filtros/parámetros: no recibe parámetros externos. La consulta
  considera únicamente contratos cuyo estado es ACTIVO y compara el
  sueldo con el máximo de los contratos activos.
- Tablas relacionadas: empleado, contrato y puesto.
- Resultado esperado: documento, nombres, apellidos, sueldo base y
  puesto del empleado que tenga el mayor sueldo base activo. Si existe
  un empate, devuelve los empleados que compartan ese máximo.
CEA 3 -- Trienios y contratos nuevos con sueldo mayor
- Qué consulta: reúne dos situaciones: trienios devengados y
  contratos nuevos cuyo sueldo base supera el sueldo de los contratos
  anteriores del mismo empleado.
- Filtros/parámetros: rango de fechas configurado para la
  consulta. En la integración de consola se suministran fechaInicio
  y fechaFin (2020-01-01 y 2026-12-31).
- Tablas relacionadas: trienio, contrato y empleado.
- Resultado esperado: filas con documento, nombres, apellidos,
  motivo, fecha y valor. El motivo identifica si el registro
  corresponde a un trienio devengado o a un contrato nuevo con sueldo
  mayor. La consulta combina ambos conjuntos mediante UNION.
CEA 4 -- Empleados con cargos de jefe o gerente
- Qué consulta: identifica empleados que tienen un contrato activo
  asociado a un puesto cuyo nombre corresponde a jefe o gerente.
- Filtros/parámetros: no recibe parámetros externos. Aplica el
  estado ACTIVO y busca nombres de puesto que contengan Jefe o
  Gerente.
- Tablas relacionadas: empleado, contrato y puesto.
- Resultado esperado: documento, nombres, apellidos, nombre del
  cargo y estado del contrato de los empleados que cumplan las
  condiciones.
CEA 7 -- Adelantos de sueldo y libranzas
- Qué consulta: identifica deducciones de nómina correspondientes
  a adelantos de sueldo y libranzas.
- Filtros/parámetros: utiliza los patrones "%adelanto%" y
  "%libranza%" como filtros de concepto en la configuración de la
  consulta.
- Tablas relacionadas: nomina_deduccion, deduccion, nomina,
  contrato y empleado.
- Resultado esperado: documento, nombres, apellidos, concepto de
  deducción, importe y periodo de nómina (año y mes) para los
  adelantos y libranzas encontrados.
CEA 14 -- Empleados con edad igual o superior a 58 años
- Qué consulta: identifica empleados cuya edad calculada alcanza o
  supera los 58 años.
- Filtros/parámetros: fecha de referencia configurada en
  fechaReferencia (2026-12-03) y edad mínima de 58 años. Se excluyen
  registros sin fecha de nacimiento.
- Tablas relacionadas: empleado.
- Resultado esperado: documento, nombres, apellidos, fecha de
  nacimiento y edad calculada. Los resultados se ordenan de mayor a
  menor edad.
Nota sobre los filtros: los valores indicados corresponden a los
parámetros configurados en el menú de la aplicación. Las consultas
utilizan PreparedStatement para enlazar los valores en la ejecución
JDBC.

Base de datos remota
Las consultas del CEA 2 se ejecutan contra la base de datos
cea2_nomina_examen, alojada en TiDB Cloud. El esquema contiene las
siguientes tablas:
- empleado
- departamento
- puesto
- contrato
- complemento
- contrato_complemento
- deduccion
- nomina
- nomina_deduccion
- trienio
La estructura utiliza claves primarias, claves foráneas y restricciones
de integridad para representar las relaciones entre las entidades. La
conexión se realiza mediante JDBC, sin utilizar un ORM.

El proyecto también utiliza MySQL para la persistencia de usuarios y
empleados. La conexión de cada módulo se configura de manera
independiente.
Exportación de resultados
Los resultados de cualquiera de las consultas implementadas pueden
exportarse en tres formatos:
- JSON: almacena los resultados como información estructurada.
- Excel (.xlsx): genera una hoja de cálculo con los registros
  consultados.
- PDF: genera un documento con los resultados.
Los archivos generados se almacenan en el directorio exportaciones del
proyecto. La implementación aplica el patrón Strategy, con un
contrato común y una estrategia específica para cada formato de
exportación.
Notificaciones por correo electrónico
Se integró JavaMail con el servicio SMTP de Brevo. Después de generar
una exportación, la aplicación permite enviar una notificación a la
dirección configurada.

El mensaje informa:
- Nombre o identificador de la consulta.
- Fecha y hora de la exportación.
- Formato del archivo.
- Cantidad de registros exportados.
El envío se encuentra separado mediante un puerto de salida y un
adaptador de infraestructura. Si ocurre un error durante el envío del
correo, la aplicación informa el estado de la notificación y conserva el
archivo generado.
Pruebas y verificaciones
Se realizaron pruebas unitarias y verificaciones funcionales
relacionadas con el dominio y las funcionalidades de la Unidad 4, entre
ellas:
- Ejecución de las cinco consultas contra TiDB Cloud.
- Recuperación de registros mediante JDBC.
- Exportación de resultados a JSON, Excel y PDF.
- Envío real de notificaciones mediante Brevo.
- Simulación de un error de conexión SMTP.
- Comprobación de que el archivo exportado se conserva cuando falla la
  notificación.
La cobertura de las pruebas unitarias se mide mediante JaCoCo. La
construcción del proyecto se realiza desde Apache NetBeans mediante
Maven.
Configuración y ejecución
Requisitos
- JDK 17.
- Apache NetBeans.
- Maven.
- Acceso a la base de datos MySQL utilizada por el módulo de usuarios
  y empleados.
- Acceso a TiDB Cloud para ejecutar las consultas del CEA 2.
- Variables de entorno para las conexiones y el servicio de correo.
Apertura y ejecución
1. Abrir Apache NetBeans.
2. Seleccionar la opción para abrir un proyecto existente.
3. Ubicar la carpeta del proyecto y abrirlo como proyecto Maven.
4. Esperar a que Maven resuelva las dependencias.
5. Ejecutar Clean and Build.
6. Ejecutar la clase principal de la aplicación.
Variables de entorno de TiDB Cloud
  Variable             Descripción
  CEA2_DB_HOST       Host del servidor TiDB Cloud.
CEA2_DB_PORT       Puerto de conexión.
CEA2_DB_NAME       Nombre de la base de datos.
CEA2_DB_USERNAME   Usuario de conexión.
DB_PASSWORD        Contraseña de la base de datos.

Se debe utilizar la configuración SSL requerida por TiDB Cloud.
Variables de entorno de Brevo
  Variable                            Descripción
  SMTP_HOST                         Servidor SMTP.

  SMTP_PORT                         Puerto SMTP.

  SMTP_USERNAME                     Usuario SMTP proporcionado por
Brevo.

  SMTP_PASSWORD                     Contraseña SMTP.

  SMTP_FROM_ADDRESS                 Dirección remitente verificada.

  SMTP_FROM_NAME                    Nombre del remitente.
SMTP_NOTIFICATION_TO_ADDRESS      Dirección que recibe las
notificaciones.
Las credenciales deben configurarse mediante variables de entorno. No
deben almacenarse en el código fuente ni publicarse en el repositorio.
Las contraseñas también deben excluirse de los reportes y correos.
Estructura general
El proyecto se organiza en los siguientes componentes principales:
- domain: modelos, objetos de valor, eventos y excepciones del
  dominio.
- application: servicios, casos de uso y puertos.
- infrastructure: adaptadores, persistencia, configuración y
  conexiones externas.
- exportaciones: directorio destinado a los archivos generados.
Control de versiones
El desarrollo se gestionó mediante Git y GitHub, utilizando ramas de
trabajo, commits descriptivos y Pull Requests hacia la rama principal
main.
Propósito académico
Este proyecto forma parte de las actividades de Desarrollo de Software
de Ingeniería de Software de la Universidad de Cartagena. Su propósito
es aplicar arquitectura hexagonal, Domain-Driven Design, patrones de
diseño, pruebas automatizadas, persistencia relacional, consultas SQL,
integración con servicios externos, exportación de reportes y control de
versiones.