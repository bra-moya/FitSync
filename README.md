# FitSync — Sistema de Gestion de Gimnasio

Proyecto academico para el curso de Desarrollo Web. Aplicacion web para gestionar los
procesos de un gimnasio: inventario de productos, membresias, inscripciones de clientes,
pagos y entrenadores.

## Tecnologias

- Java + Spring Boot
- Maven
- Thymeleaf + Bootstrap 5
- Spring Data JPA / Hibernate
- Spring Security (autenticacion y roles)
- MySQL
- Bean Validation (Jakarta Validation)
- Internacionalizacion (Spring MessageSource)

## Requisitos previos

- JDK 17 o superior
- Maven
- MySQL corriendo localmente (puerto 3306)

## Instalacion

1. Cloná este repositorio.
2. Creá la base de datos en MySQL:
   ```sql
   CREATE DATABASE gestion_gimnasio;
   ```
   No es obligatorio correr el script `gestion_gimnasio.sql` manualmente: al arrancar la
   aplicacion, Hibernate crea todas las tablas automaticamente (`ddl-auto=update`) y
   `DataInitializer` siembra los datos base (roles, usuario admin, planes de membresia,
   entrenadores). El script `.sql` se incluye como evidencia y respaldo del modelo de datos.
3. Configurá tus credenciales de MySQL como variables de entorno (no se guardan en el
   repositorio por seguridad):
   ```bash
   export DB_USERNAME=root
   export DB_PASSWORD=tu_password
   ```
   En Windows (PowerShell): `$env:DB_USERNAME="root"`, `$env:DB_PASSWORD="tu_password"`.
   Si no se define `DB_PASSWORD`, se usa una contraseña vacia por defecto.
4. Ejecutá la aplicacion:
   ```bash
   mvn spring-boot:run
   ```
5. Abrí `http://localhost:8080/login` en el navegador.

## Usuarios de prueba

| Rol    | Correo             | Contraseña |
|--------|---------------------|------------|
| Admin  | admin@fitsync.com   | admin123   |

Los usuarios con rol **Cliente** se crean desde el modulo **Usuarios** (solo accesible
por un Admin).

## Modulos del sistema

| Modulo | Descripcion | Acceso |
|---|---|---|
| Productos | Inventario del gimnasio (suplementos, accesorios, etc.), CRUD completo | Admin y Cliente |
| Categorias | Categorias de productos, CRUD completo | Admin y Cliente |
| Entrenadores | Catalogo de entrenadores del gimnasio, CRUD completo | Admin y Cliente |
| Usuarios | Alta y baja de usuarios del sistema (Admin/Cliente) | Solo Admin |
| Membresias | Catalogo de planes de membresia (mensual, trimestral, anual), CRUD completo | Solo Admin |
| Inscripciones | Inscribe a un cliente a un plan; genera automaticamente el pago inicial | Solo Admin |
| Pagos | Historial de pagos, total de ingresos, registro de renovaciones | Solo Admin |
| Mi membresia | El Cliente ve unicamente su propio historial de membresias | Solo Cliente (autenticado) |

## Roles y seguridad

- **ADMIN**: acceso total al sistema, incluyendo gestion de usuarios, membresias,
  inscripciones y pagos.
- **CLIENTE**: acceso al inventario (solo lectura util) y a su propia membresia en
  `/mi-membresia`. No puede ver ni modificar datos de otros usuarios.

La restriccion de acceso esta implementada en `SecurityConfig` (a nivel de rutas) y en el
navbar (`fragments/navbar.html`, con `sec:authorize`), que solo muestra los enlaces a los
que el usuario autenticado tiene permiso de entrar.

## Modulo transaccional

La tabla `pagos` registra cada transaccion real del sistema: el pago inicial al inscribir
a un cliente (`InscripcionServiceImpl.inscribirCliente`) y cada renovacion de membresia
(`PagoServiceImpl.registrarPagoRenovacion`), que ademas extiende la fecha de vencimiento
de la inscripcion correspondiente.

## Internacionalizacion

La aplicacion soporta Español (por defecto) e Ingles. El idioma se cambia con los enlaces
**ES / EN** en la barra de navegacion (o agregando `?lang=es` / `?lang=en` a cualquier URL)
y se mantiene entre paginas mediante una cookie. Los textos estan en:
- `src/main/resources/messages.properties` / `messages_es.properties` (Español)
- `src/main/resources/messages_en.properties` (Ingles)

## Estructura del proyecto

```
src/main/java/com/gimnasio/gestion_gimnasio/
├── config/       SecurityConfig, WebConfig (i18n), DataInitializer
├── controller/   Controladores MVC de cada modulo
├── model/        Entidades JPA
├── repository/   Repositorios Spring Data JPA
└── service/      Logica de negocio (interfaz + implementacion)

src/main/resources/
├── templates/    Vistas Thymeleaf, organizadas por modulo
├── application.properties
├── messages*.properties
```
