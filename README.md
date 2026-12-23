# ZL Suites — Apartment Management

Aplicación web para gestionar alojamientos turísticos. Permite consultar la disponibilidad de un apartamento, registrar una reserva, añadir servicios y calcular el importe de la estancia.

[Probar la demo](https://zl-suites.cristiangarciarodriguez.com/) · [Ficha del proyecto](https://cristiangarciarodriguez.com/proyectos/zl-suites/) · [Portfolio](https://cristiangarciarodriguez.com) · [Vídeo de defensa](https://youtu.be/-Uzhs7Q9a88)

![Panel de gestión de ZL Suites con accesos a apartamentos, reservas, clientes y servicios](documents/img/index.png)

## Contexto académico

Desarrollé ZL Suites como proyecto final de primer curso del ciclo de Desarrollo de Aplicaciones Multiplataforma (DAM) en Academia STEM Granada, durante el curso 2025–2026. Cursé las clases con el grupo de Desarrollo de Aplicaciones Web (DAW).

El reto consistía en coordinar la disponibilidad de los apartamentos y de un recurso compartido, el garaje. Una reserva puede tener un apartamento libre y, aun así, no disponer de plaza para esas fechas.

**Este repositorio contiene el proyecto académico para ejecución local.** La demo del portfolio es una adaptación posterior que aísla los datos de cada visita, permite restablecerlos desde el portfolio y limita la duración de las sesiones. El proyecto original comparte una base de datos en memoria entre quienes acceden a la misma instancia. Utiliza únicamente datos ficticios.

## Funcionalidades y reglas de negocio

- **Apartamentos.** Alta, consulta, edición y eliminación. El número debe ser único. La capacidad y el precio por noche deben ser positivos.
- **Clientes.** Búsqueda desde la interfaz, gestión de datos de contacto y consulta de reservas asociadas. El correo y el teléfono no pueden repetirse.
- **Reservas.** Selección de cliente, apartamento, fechas, huéspedes y servicios. La entrada no puede ser anterior a hoy, la salida debe ser posterior y los huéspedes no pueden superar la capacidad.
- **Disponibilidad.** Se rechazan reservas solapadas del mismo apartamento. Una estancia puede comenzar el día en que termina otra. Al editar, la reserva actual se excluye de la comprobación.
- **Servicios extra.** Gestión de servicios y precios. Para el servicio de garaje, el sistema cuenta las reservas con plaza que se solapan con la estancia solicitada y aplica un límite de dos plazas.

El servidor calcula el total al crear o actualizar una reserva.

```text
Total = número de noches × (precio por noche del apartamento + suma de precios de los servicios)
```

Por ejemplo, una estancia de tres noches en un apartamento de 80 € con un servicio de 5 € por noche cuesta 255 €.

## Ejecución local

Requisitos probados con JDK 25, Maven 3.9.13 y Git. La primera compilación requiere acceso a Maven Central si las dependencias aún no están en la caché local.

```bash
git clone https://github.com/cristiangarciarodriguez/zl-suites.git
cd zl-suites
mvn test
mvn spring-boot:run -Dspring-boot.run.arguments=--server.address=127.0.0.1
```

Abre [http://localhost:8080/](http://localhost:8080/) en el mismo equipo. El frontend utiliza ese origen para llamar a la API. El puerto 8080 debe estar libre. Detén el proceso con `Ctrl+C`.

Spring Boot sirve las páginas y la API. Al arrancar, los inicializadores cargan clientes, apartamentos, servicios y reservas de ejemplo en H2. Los cambios se pierden al detener el proceso. La [consola H2](http://localhost:8080/h2-console/) utiliza la configuración de [application.properties](src/main/resources/application.properties).

La configuración académica incluye consola de base de datos y trazas SQL para desarrollo. Mantén esta instancia en local. Para probar el proyecto en Internet utiliza la demo enlazada al inicio.

## Arquitectura

| Capa | Responsabilidad |
| --- | --- |
| [Interfaz](src/main/resources/static) | HTML, CSS y módulos JavaScript para las páginas, los componentes y las peticiones HTTP con Fetch. |
| [Controladores](src/main/java/com/zl/zlsuitesapi/controller) | Reciben las peticiones REST y construyen las respuestas HTTP con Spring MVC. |
| [Servicios](src/main/java/com/zl/zlsuitesapi/service) | Las interfaces y sus implementaciones reúnen las reglas de negocio, la disponibilidad y los cálculos. |
| [Repositorios](src/main/java/com/zl/zlsuitesapi/repository) | Spring Data JPA proporciona las operaciones de persistencia y las consultas por cliente y apartamento. |
| [Modelo](src/main/java/com/zl/zlsuitesapi/model) | Hibernate relaciona las entidades JPA con las tablas de H2. |

El proyecto utiliza Spring Boot 4.0.6 y Java 25. Maven gestiona la compilación, Datafaker genera nombres de ejemplo y springdoc OpenAPI proporciona la documentación interactiva. Las versiones declaradas se pueden consultar en [pom.xml](pom.xml).

### Relaciones JPA

- Un `Cliente` puede tener varias reservas. Cada `Reserva` se asocia a un cliente mediante `cliente_id`.
- Un `Apartamento` puede tener varias reservas en fechas compatibles. Cada reserva referencia un apartamento mediante `apartamento_id`.
- Una `Reserva` puede incluir varios objetos `ServicioExtra`. La relación muchos a muchos utiliza la tabla intermedia `extra_reserva`.

[Consultar el diagrama UML](documents/uml/UML_ZL_SUITES.png) · [Explorar el código Java](src/main/java/com/zl/zlsuitesapi) · [Índice de JavaDoc](docs/apidocs/index.html)

## API REST

Todas las rutas de la tabla parten de `/api/v1`. Con la aplicación en marcha, [Swagger UI](http://localhost:8080/swagger-ui/index.html) permite probar las 25 operaciones. La [especificación OpenAPI](http://localhost:8080/v3/api-docs) está disponible en JSON.

| Ruta | Métodos |
| --- | --- |
| `/clientes` | GET, POST |
| `/clientes/{id}` | GET, PUT, DELETE |
| `/clientes/{id}/reservas` | GET |
| `/apartamentos` | GET, POST |
| `/apartamentos/{id}` | GET, PUT, DELETE |
| `/apartamentos/numero/{numero}` | GET |
| `/apartamentos/{id}/reservas` | GET |
| `/reservas` | GET, POST |
| `/reservas/{id}` | GET, PUT, DELETE |
| `/reservas/cliente/{clienteId}` | GET |
| `/reservas/apartamento/{numApartamento}` | GET |
| `/servicios` | GET, POST |
| `/servicios/{id}` | GET, PUT, DELETE |

Para consultar los apartamentos desde otra terminal, ejecuta el siguiente comando.

```bash
curl http://localhost:8080/api/v1/apartamentos
```

## Pruebas

La [suite de pruebas](src/test/java/com/zl/zlsuitesapi) utiliza JUnit Jupiter y `@SpringBootTest`. Incluye una comprobación de carga del contexto y 35 pruebas de integración de servicios con H2. Entre los casos cubiertos están las fechas solapadas, el cálculo de noches y del precio sin extras y la actualización de clientes.

| Área | Pruebas |
| --- | ---: |
| Reservas | 12 |
| Apartamentos | 9 |
| Clientes | 8 |
| Servicios extra | 6 |
| Contexto de Spring | 1 |

Ejecuta `mvn test` para comprobar los 36 casos o `mvn package` para generar el JAR en `target/` después de las pruebas.

## Capturas y defensa

Las capturas corresponden a la entrega académica. Los datos de ejemplo visibles son ficticios.

![Listado de apartamentos con capacidad y precio por noche](documents/img/apartamentos.png)

[Detalle de apartamento](documents/img/apartamentoDetalle.png) · [Reservas](documents/img/reservas.png) · [Detalle de reserva](documents/img/reservaDetalle.png) · [Servicios extra](documents/img/servicios.png) · [Clientes](documents/img/clientes.png) · [Detalle de cliente](documents/img/clienteDetalle.png)

### Vídeo de defensa

[Ver la presentación completa](https://youtu.be/-Uzhs7Q9a88)

<details>
<summary>Ir a un capítulo de la defensa</summary>

- [00:00 · Introducción y README](https://youtu.be/-Uzhs7Q9a88)
- [01:00 · Diagrama UML](https://youtu.be/-Uzhs7Q9a88?t=60)
- [01:21 · Capas del backend](https://youtu.be/-Uzhs7Q9a88?t=81)
- [04:51 · Frontend](https://youtu.be/-Uzhs7Q9a88?t=291)
- [07:01 · Pruebas](https://youtu.be/-Uzhs7Q9a88?t=421)
- [07:42 · Postman · clientes](https://youtu.be/-Uzhs7Q9a88?t=463)
- [08:33 · Postman · apartamentos](https://youtu.be/-Uzhs7Q9a88?t=513)
- [10:37 · Postman · servicios](https://youtu.be/-Uzhs7Q9a88?t=634)
- [12:00 · Validaciones de clientes y apartamentos](https://youtu.be/-Uzhs7Q9a88?t=720)
- [12:50 · Postman · reservas](https://youtu.be/-Uzhs7Q9a88?t=770)
- [16:55 · Interfaz y validaciones de formularios](https://youtu.be/-Uzhs7Q9a88?t=1015)
- [18:04 · Apartamentos](https://youtu.be/-Uzhs7Q9a88?t=1084)
- [19:02 · Clientes](https://youtu.be/-Uzhs7Q9a88?t=1142)
- [20:30 · Servicios extra](https://youtu.be/-Uzhs7Q9a88?t=1230)
- [21:09 · Reservas](https://youtu.be/-Uzhs7Q9a88?t=1269)

</details>

## Autor

[Cristian García Rodríguez](https://cristiangarciarodriguez.com) · [GitHub](https://github.com/cristiangarciarodriguez)
