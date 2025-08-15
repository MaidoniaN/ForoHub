# **ForoHub API REST**

Este proyecto es una API REST construida con **Spring Boot 3** que simula un foro en línea. Permite a los usuarios interactuar con tópicos a través de operaciones de registro, consulta, actualización y eliminación, con un sistema de autenticación y seguridad robusto.

### **🚀 Tecnologías Utilizadas**

* **Java 17**: El lenguaje de programación principal.  
* **Spring Boot 3.2.0**: Framework para el desarrollo de aplicaciones.  
* **Spring Security**: Para la autenticación y autorización basada en JWT.  
* **JWT (JSON Web Tokens)**: Estándar para la transmisión segura de información entre partes.  
* **Maven**: Herramienta de gestión de dependencias.  
* **MySQL**: Base de datos relacional para el almacenamiento de datos.  
* **Flyway**: Para el control de versiones de la base de la datos (migraciones).  
* **Lombok**: Para reducir el código repetitivo (getters, setters, etc.).

### **💡 Funcionalidades Principales**

* **Gestión de Tópicos**: La API permite a los usuarios **generar**, **listar**, **actualizar** y **eliminar** tópicos en el foro. Estas operaciones conforman un sistema completo de CRUD (Crear, Leer, Actualizar, Borrar).  
* **Seguridad y Autenticación**: La aplicación está protegida con **Spring Security**, lo que garantiza que solo los usuarios autenticados puedan acceder a los recursos protegidos.  
* **Generación de Token JWT**: Para la autenticación, la API utiliza **JSON Web Tokens (JWT)**. Al iniciar sesión, se genera un token que debe ser utilizado en las peticiones futuras para validar la identidad del usuario y autorizar su acceso.

### **💻 ¿Cómo Ejecutar el Proyecto?**

1. **Clona el Repositorio:**  
   git clone https://downgit.github.io/  
   cd forohub

2. **Configura la Base de Datos:**  
   * Asegúrate de tener un servidor **MySQL** en ejecución.  
   * Edita el archivo src/main/resources/application.properties con tus credenciales de MySQL.  
3. Ejecuta las Migraciones de Flyway:  
   Las migraciones se ejecutarán automáticamente al iniciar la aplicación. Asegúrate de que las credenciales de la base de datos sean correctas.  
4. Ejecuta la Aplicación:  
   Puedes ejecutar la aplicación directamente desde tu IDE (IntelliJ, Eclipse) o usando el siguiente comando en la terminal:  
   ./mvnw spring-boot:run

### **🔐 Endpoints de la API**

* POST /auth/login: Autenticación de usuario y generación de token JWT.  
* POST /topicos: Crear un nuevo tópico (requiere token JWT).  
* GET /topicos: Listar tópicos (requiere token JWT).  
* GET /topicos/{id}: Obtener un tópico por ID (requiere token JWT).  
* PUT /topicos/{id}: Actualizar un tópico (solo si eres el autor y requiere token JWT).  
* DELETE /topicos/{id}: Eliminar un tópico (solo si eres el autor y requiere token JWT).

### **🛠️ Flujo de Autenticación con JWT**

1. **Login**: Envía una petición POST a /auth/login con el username y password. Si las credenciales son válidas, la API retornará un token JWT.  
2. **Acceso**: Para acceder a los endpoints protegidos, debes incluir el token en la cabecera de la solicitud HTTP.  
   Header: Authorization  
   Valor: Bearer \<tu\_token\_jwt\>

### **📄 Migraciones de Base de Datos (Flyway)**

Las migraciones de la base de datos se encuentran en src/main/resources/db/migration. Flyway se encargará de aplicar los scripts SQL al inicio de la aplicación.

### **📊 Estructura de la Base de Datos**

El esquema de la base de datos está diseñado para gestionar usuarios, cursos y tópicos, con las siguientes tablas:

* **usuarios**: Almacena la información de los usuarios que pueden acceder al foro.  
  * id (BIGINT, PK): Identificador único del usuario.  
  * nombre (VARCHAR): Nombre completo del usuario.  
  * email (VARCHAR): Dirección de correo electrónico.  
  * username (VARCHAR, UNIQUE): Nombre de usuario utilizado para el login.  
  * password (VARCHAR): Contraseña encriptada del usuario.  
  * role (VARCHAR): Rol del usuario (ej. USER, ADMIN).  
* **cursos**: Contiene la lista de cursos disponibles en el foro.  
  * id (BIGINT, PK): Identificador único del curso.  
  * nombre (VARCHAR): Nombre del curso.  
  * categoria (VARCHAR): Categoría a la que pertenece el curso.  
* **topicos**: Almacena los tópicos creados por los usuarios.  
  * id (BIGINT, PK): Identificador único del tópico.  
  * titulo (VARCHAR): Título del tópico.  
  * mensaje (TEXT): Contenido del mensaje del tópico.  
  * fecha\_creacion (DATETIME): Fecha y hora de creación del tópico.  
  * status (VARCHAR): Estado del tópico (ej. ABIERTO, CERRADO).  
  * autor\_id (BIGINT, FK): Referencia al usuario que creó el tópico.  
  * curso\_id (BIGINT, FK): Referencia al curso al que pertenece el tópico.