# TaskMaster IA

Aplicacion web Java Spring Boot para gestion de tareas con Maven, MySQL,
Thymeleaf, HTML, CSS y Bootstrap.

## Estructura

- `entity`: modelo JPA `Task`
- `repository`: acceso a datos con Spring Data JPA
- `service`: reglas de negocio
- `controller`: controladores MVC
- `templates`: vistas Thymeleaf
- `static/css`: estilos propios

## Configuracion MySQL

La conexion esta en `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/taskmaster_ia?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=
```

Ajusta `spring.datasource.username` y `spring.datasource.password` con las
credenciales reales de tu MySQL local. La propiedad `createDatabaseIfNotExist`
permite crear la base `taskmaster_ia` si el usuario tiene permisos.

## Ejecucion

```bash
mvn spring-boot:run
```

Luego abre:

```text
http://localhost:8080/tasks
```

## Build

```bash
mvn -DskipTests package
```
