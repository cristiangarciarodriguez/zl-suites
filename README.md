# ZL Suites

## Descripción del proyecto

ZL Suites es una aplicación para gestionar apartamentos turísticos.

La idea del proyecto es simular una pequeña plataforma de reservas, donde se puedan administrar clientes, apartamentos, reservas y servicios extra desde una API REST y también desde una interfaz web.

Con la aplicación se puede:

- Registrar y modificar clientes.
- Crear y gestionar apartamentos.
- Crear, editar y eliminar reservas.
- Añadir servicios extra a una reserva.
- Calcular automáticamente el precio total de una reserva.
- Comprobar si un apartamento está disponible en unas fechas concretas.
- Validar datos importantes antes de guardarlos.

El proyecto está organizado siguiendo una estructura por capas:

- Controller
- Service
- Repository
- Model

El backend está desarrollado con Java y Spring Boot.  

El frontend está hecho con HTML, CSS y JavaScript, consumiendo los datos de la API REST.

También se han añadido tests unitarios con JUnit 5 para comprobar el funcionamiento de los servicios principales.

Este proyecto ha sido realizado como proyecto final de 1º DAW.

---

# Tecnologías utilizadas

## Backend

- Java 25
- Spring Boot
- Spring Data JPA
- Hibernate
- Maven
- H2 Database
- JUnit 5

## Frontend

- HTML5
- CSS
- JavaScript

## Herramientas

- VS Code
- Git & GitHub
- Postman
- Draw.io

---

# Funcionalidades principales

## Gestión de clientes

- Crear clientes
- Editar clientes
- Eliminar clientes
- Consultar reservas de un cliente

## Gestión de apartamentos

- Crear apartamentos
- Editar apartamentos
- Eliminar apartamentos
- Consultar reservas de un apartamento

## Gestión de reservas

- Crear reservas
- Validar disponibilidad
- Calcular precio total automáticamente
- Asociar servicios extra
- Editar reservas
- Eliminar reservas

## Gestión de servicios extra

- Crear servicios
- Editar servicios
- Eliminar servicios

---

# Estructura del proyecto

```text
src
├── main
│   ├── java
│   │   └── com
│   │       └── zl
│   │           └── zlsuitesapi
│   │               ├── config
│   │               ├── controller
│   │               ├── model
│   │               ├── repository
│   │               ├── service
│   │               │   └── impl
│   │               ├── util
│   │               └── ZlSuitesApiApplication.java
│   │
│   └── resources
│       ├── application.properties
│       ├── static
│       │   ├── css
│       │   ├── js
│       │   │   ├── api
│       │   │   ├── components
│       │   │   ├── pages
│       │   │   └── utils
│       │   ├── apartamentoDetalle.html
│       │   ├── apartamentos.html
│       │   ├── clienteDetalle.html
│       │   ├── clientes.html
│       │   ├── reservaDetalle.html
│       │   ├── reservas.html
│       │   ├── servicios.html
│       │   └── index.html
│       │
│       └── templates
│
└── test
    └── java
        └── com
            └── zl
                └── zlsuitesapi
                    └── service
                        └── impl
```

---

# Requisitos del sistema

Para ejecutar el proyecto es necesario tener instalado:

- Java 25 o superior
- Maven
- Git

---

# Instalación y ejecución

## 1. Clonar el repositorio

```bash
git clone https://github.com/STEMgranada-1DAW-2526/3t-proyecto-final-garciarodriguezcristian.git
```

## 2. Entrar en la carpeta del proyecto

```bash
cd 3t-proyecto-final-garciarodriguezcristian
```

## 3. Ejecutar la aplicación

```bash
mvn spring-boot:run
```

La aplicación arrancará en:

```text
http://localhost:8080
```

---

# Acceso al frontend

Abrir en el navegador:

```text
http://localhost:8080/index.html
```

---

# Consola H2

Acceso:

```text
http://localhost:8080/h2-console
```

## Configuración H2

### JDBC URL

```text
jdbc:h2:mem:zlsuitesdb
```

### Usuario

```text
sa
```

### Contraseña

```text
(Dejar vacía)
```

---

# Rutas principales de la API

## Clientes

```text
GET    /clientes
GET    /clientes/{id}
POST   /clientes
PUT    /clientes/{id}
DELETE /clientes/{id}
```

## Apartamentos

```text
GET    /apartamentos
GET    /apartamentos/{id}
GET    /apartamentos/numero/{numero}
POST   /apartamentos
PUT    /apartamentos/{id}
DELETE /apartamentos/{id}
```

## Reservas

```text
GET    /reservas
GET    /reservas/{id}
POST   /reservas
PUT    /reservas/{id}
DELETE /reservas/{id}
```

## Servicios extra

```text
GET    /servicios
GET    /servicios/{id}
POST   /servicios
PUT    /servicios/{id}
DELETE /servicios/{id}
```
---

# Documentación de la API (Swagger)

El proyecto incluye documentación interactiva de la API REST utilizando Swagger/OpenAPI.

Una vez iniciada la aplicación, se puede acceder desde el navegador en:

```text
http://localhost:8080/swagger-ui/index.html
```

Desde Swagger es posible:

- Consultar todos los endpoints disponibles.
- Ver los parámetros y respuestas de cada ruta.
- Probar peticiones directamente desde el navegador.
- Comprobar los códigos de estado HTTP.

# Documentación JavaDoc

La documentación JavaDoc generada del proyecto se encuentra en:

```text
docs/apidocs/index.html
```

---

# Tests unitarios

El proyecto incluye tests unitarios realizados con JUnit 5 para todos los servicios de la aplicación:

- ClienteServiceImplTest
- ApartamentoServiceImplTest
- ReservaServiceImplTest
- ServicioExtraServiceImplTest

## Ejecutar tests

```bash
mvn test
```
---

# Capturas del proyecto

## Frontend

### Página principal

![Página principal](documents/img/index.png)

---

### Gestión de clientes

![Clientes](documents/img/clientes.png)
![Cliente detalle](documents/img/clienteDetalle.png)

---

### Gestión de apartamentos

![Apartamentos](documents/img/apartamentos.png)
![Apartamento detalle](documents/img/apartamentoDetalle.png)

---

### Gestión de reservas

![Reservas](documents/img/reservas.png)
![Reserva detalle](documents/img/reservaDetalle.png)

---

### Gestión de servicios extra

![Servicios](documents/img/servicios.png)

---

# Tests unitarios ejecutados correctamente

![Tests](documents/img/tests.png)

---

# Diagrama UML

El proyecto incluye un diagrama UML con:

- entidades
- relaciones
- multiplicidades
- métodos principales

![UML](documents/uml/UML_ZL_SUITES.png)

---
## Vídeo de presentación

Vídeo de defensa del proyecto:

[Ver vídeo en YouTube](https://youtu.be/-Uzhs7Q9a88)

## Marcas de tiempo

- [00:00 Introducción y README](https://youtu.be/-Uzhs7Q9a88)
- [01:00 UML](https://youtu.be/-Uzhs7Q9a88?t=60)
- [01:21 Backend (CAPAS) ](https://youtu.be/-Uzhs7Q9a88?t=81)
- [04:51 Frontend (STATIC)](https://youtu.be/-Uzhs7Q9a88?t=291)
- [07:01 TEST](https://youtu.be/-Uzhs7Q9a88?t=421)
- [07:42 Postman (API CLIENTES)](https://youtu.be/-Uzhs7Q9a88?t=463)
- [08:33 Postman (API APARTAMENTOS)](https://youtu.be/-Uzhs7Q9a88?t=513)
- [10:37 Postman (API SERVICIOS)](https://youtu.be/-Uzhs7Q9a88?t=634)
- [12:00 Postman (Validaciones cliente y apartamento API)](https://youtu.be/-Uzhs7Q9a88?t=720)
- [12:50 Postman (API RESERVAS)](https://youtu.be/-Uzhs7Q9a88?t=770)
- [16:55 Interfaz web (INTRO ESTRUCTRA COMÚN Y VALIDACIONES FORMULARIOS)](https://youtu.be/-Uzhs7Q9a88?t=1015)
- [18:04 Interfaz web (APARTAMENTOS )](https://youtu.be/-Uzhs7Q9a88?t=1084)
- [19:02 Interfaz web (CLIENTES)](https://youtu.be/-Uzhs7Q9a88?t=1142)
- [20:30 Interfaz web (SERVICIOS EXTRA)](https://youtu.be/-Uzhs7Q9a88?t=1230)
- [21:09 Interfaz web (RESERVAS)](https://youtu.be/-Uzhs7Q9a88?t=1269)

# Autor

Cristian García Rodríguez

Proyecto final — 1º DAW

Curso 2025/2026