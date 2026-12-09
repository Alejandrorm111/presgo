# Documentación técnica — Presgo (Backend)

## 1. Qué he ha hecho hasta ahora

El backend de Presgo es una API REST construida con Spring Boot que gestiona
obras de reforma/construcción: su alta, consulta, edición y baja, junto con
el estado en el que se encuentran.

Además del API de obras, ya existe modelado en base de datos el resto del
dominio de la aplicación (empresas, estancias de una obra, conceptos de
precio, presupuestos, capítulos y partidas), preparado para que las
siguientes funcionalidades se apoyen en él sin tener que rediseñar la base
de datos.

La información se guarda de forma permanente en una base de datos
PostgreSQL, y al arrancar la aplicación por primera vez se cargan
automáticamente unos datos de ejemplo (una empresa y dos obras) para poder
probar el API sin necesidad de introducir nada a mano.

### 1.1 Resumen por funcionalidad

| Funcionalidad | Descripción | Estado | Detalle técnico |
|---|---|---|---|
| Obras (CRUD completo) | Alta, consulta, edición y baja de obras, con sus 4 datos básicos y su estado. | Operativo | `GET/POST/PUT/DELETE /api/obras` |
| Estados de obra | Ciclo de vida: borrador, en medición, en ejecución. | Operativo | Enum `EstadoObra` |
| Modelo de datos completo | Empresa, Obra, Estancia, ConceptoPrecio, Presupuesto, Capítulo y Partida. | Modelado (sin endpoints propios) | Entidades JPA |
| Datos de ejemplo | Carga automática de una empresa y dos obras de prueba si la base está vacía. | Operativo | Seeder al arrancar |
| Persistencia | Los datos se guardan de forma permanente en una base de datos relacional. | Operativo | PostgreSQL |
| Interfaz de usuario (frontend) | Pantallas con las que interactuará el usuario final. | Pendiente | — |
| Precios de materiales y mano de obra | Conexión con una fuente externa de precios. | Pendiente | — |

### 1.2 Tecnologías utilizadas

- Java 17 y Spring Boot como framework principal del backend.
- Spring Data JPA / Hibernate para el acceso a la base de datos.
- Bean Validation para validar los datos de entrada del API.
- PostgreSQL como motor de base de datos.
- Jackson (con el módulo de Hibernate) para la conversión de los datos a JSON.
- Maven como gestor de dependencias y construcción del proyecto.

## 2. Diagrama entidad-relación

El siguiente diagrama muestra las entidades del modelo de datos y cómo se
relacionan entre sí. Las líneas continuas representan relaciones
obligatorias (1 a N) y las líneas discontinuas, relaciones opcionales.

![Diagrama entidad-relación de Presgo](er-diagram.png)

**Notas sobre el modelo:**

- Una **Empresa** puede tener varias **Obras**.
- Una **Obra** puede tener varias **Estancias** (habitaciones o espacios
  medidos) y varios **Presupuestos** (versiones del presupuesto de la obra).
- Un **Presupuesto** se organiza en **Capítulos**, y cada Capítulo contiene
  **Partidas** (líneas de presupuesto con cantidad, precio y total).
- Una **Partida** puede asociarse opcionalmente a una **Estancia** concreta
  y a un **ConceptoPrecio** del catálogo (precio de material o mano de
  obra), o bien llevar un precio manual.

## 3. Configuración de la base de datos en pgAdmin

Estos son los pasos para dejar preparada la base de datos PostgreSQL que
necesita la aplicación, usando la interfaz gráfica de pgAdmin.

### 3.1 Crear la base de datos

1. Abrir pgAdmin y conectar con el servidor PostgreSQL local.
2. Clic derecho sobre **Databases** dentro del servidor → **Create** →
   **Database...**
3. En el campo *Database* escribir: `presgo`
4. Guardar. No hace falta crear tablas a mano: la aplicación las crea
   solas la primera vez que arranca (`ddl-auto: update`).

### 3.2 Datos de conexión que debe usar la aplicación

Estos valores tienen que coincidir con el fichero de configuración de la
aplicación (`src/main/resources/application.yml`):

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5434/presgo
    driver-class-name: org.postgresql.Driver
    username: postgres
    password: postgres
```

Si tu servidor PostgreSQL usa otro puerto, usuario o contraseña, hay que
ajustar esas líneas en `application.yml`. El puerto por defecto de
PostgreSQL es `5432`; en este proyecto se ha usado el `5434` porque es el
puerto en el que escucha la instalación local.

