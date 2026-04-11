# EduManager
Proyecto módulo 6

# Autor 
Valeria Oliva

# Versión 
1.0

# Descripción
Aplicación realizada como parte del proyecto del módulo 6, del Bootcamp Fullstack Java.
EduManager es una aplicación web desarrollada con Spring Boot para la gestión de estudiantes y cursos dentro de un sistema educativo. 

El sistema permite administrar información de forma eficiente mediante una arquitectura en capas basada en el patrón MVC.

# Características
- Gestión de usuarios(crear, editar, eliminar y listar)
- Gestión de cursos
- API REST construida con Spring Boot
- Arquitectura en capas (Controller, Service, Repository)
- Uso de DTOs para transferencia de datos
- Filtrado de usuarios y cursos por criterios de búsqueda
- Integración con base de datos MySQL
- Sistema de autenticación e inicio de sesión
- Visualización de datos según roles de usuario

# Tecnologías utilizadas 

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- Maven
- Base de datos (MySQL)
- CSS3
- Bootstrap
- Thymeleaf

# Estructura del proyecto

El proyecto sigue una arquitectura por capas, siguiendo el patrón MVC:

En la carpeta java:
- **Config:** Configuración del sistema (seguridad)
- **Controllers:**  Gestionan las peticiones HTTP.
- **Services:** Contienen la lógica de negocio.
- **Repositories:** Acceso a la base de datos.
- **Entities:** Representan las entidades del sistema.
- **DTO:** Objetos de transferencia de datos entre capas.
- **Rest:** Controladores REST.

En la carpeta resources:
- **Static:** Contiene archivos estáticos (CSS, Javascript e imágenes).
- **Templates:** Contiene las vistas del sistema (Thymeleaf)

  # Funcionalidades

- Registro de usuarios y cursos
- Inicio de sesión
- Visualización de usuarios y cursos según rol.
- Gestión completa de usuarios y cursos.
- Eliminación de registros.

# Base de datos

El sistema utiliza MySQL como base de datos.
Tablas principales:
- users
- courses

# Instalación, ejecución y credencial de acceso.

Requisitos
- Java 17 o superior
- Maven 3+
- MySQL
- IDE Recomendado: VS Code

Opcion 1:
1. Extraer el archivo rar "EduManager"
2. Importar el proyecto en Visual studio code (Open-folder -> EduManager)
3. Configurar la base de datos (editar application.properties con sus credenciales de acceso)
4. Crear la base de datos en MySQL (Utilizar el archivo sql "Query_DB_edu_manager")
5. Dentro del archivo "Query_DB_edu_manager" se encuentra un INSERT INTO con la credencial de admin, 
se debe ejecutar obligatoriamente para poder verificar algunas funcionalidades; o en su defecto, copiar la
siguiente query: 
INSERT INTO users (email, first_name, last_name, password, role)
VALUES ('admin@mail.com', 'Administrador', 'Maestro', '$2a$10$X2dxjVJ1NvwpQRzi8YezAO8p1miSq0nQyhMrTezOrhlMpXy1O2S12', 'ADMIN'); 
 - La credencial de acceso es: Username (Email): admin@mail.com | Contraseña: admintest
6. Ejecutar el proyecto en el servidor
   
Opcion 2:
1. Clonar el repositorio
2. Importar el proyecto en Visual studio code o cualquier otro IDE
3. Configurar la base de datos (editar application.properties con sus credenciales de acceso)
4. Crear la base de datos en MySQL (Para mayor rapidez, utilizar el archivo sql "Query_DB_edu_manager")
5. Dentro del archivo "Query_DB_edu_manager" se encuentra un INSERT INTO con la credencial de admin, 
se debe ejecutar obligatoriamente para poder verificar algunas funcionalidades; o en su defecto, copiar la
siguiente query: 
INSERT INTO users (email, first_name, last_name, password, role)
VALUES ('admin@mail.com', 'Administrador', 'Maestro', '$2a$10$X2dxjVJ1NvwpQRzi8YezAO8p1miSq0nQyhMrTezOrhlMpXy1O2S12', 'ADMIN'); 
 - La credencial de acceso es: Username (Email): admin@mail.com | Contraseña: admintest
6. Ejecutar el proyecto en el servidor



# Futuras mejoras
- Creacion de "Mi perfil" con permiso de modificación de datos
- Barra de búsqueda con más criterios
- Mejoras en los formularios y validaciones

# Video demostrativo
Video de la aplicación web:
https://drive.google.com/file/d/1meYMJfwbgoy8QxeIOpbbdIZyKX_bSe4u/view?usp=sharing

Pruebas en Postman:
https://drive.google.com/file/d/1rFet8WqR6G1IpDiVowvdZWkE0G24XTp8/view?usp=sharing

# Comentarios finales
Proyecto desarrollado con fines acad+emicos como parte del Bootcamp Fullstack Java.

