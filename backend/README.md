# Presgo · Backend

API de presupuestación para obras de reforma. Proyecto base de Spring Boot
con el modelo de datos inicial (SCRUM-18) y el primer endpoint
funcional 

## Requisitos

- Java 17+
- Maven 3.9+ (o usar el wrapper si lo añades: `mvn -N io.takari:maven:wrapper`)
- PostgreSQL en marcha, con una base de datos llamada `presgo` ya creada
  (se gestiona fácilmente con pgAdmin: clic derecho en "Databases" → Create
  → Database). Las tablas las crea solas Hibernate al arrancar
  (`ddl-auto: update`), no hace falta escribir SQL a mano.

## Arrancar en local

```bash
mvn spring-boot:run
```

La conexión a PostgreSQL se configura en
`src/main/resources/application.yml` (host, puerto, usuario y contraseña).
Por defecto apunta a `localhost:5434/presgo` con el usuario `postgres`
— ajusta el puerto y la contraseña a los de tu instalación si son distintos.

La API queda en `http://localhost:8080`. Al arrancar, un `CommandLineRunner`
de demo (`DatosDemoConfig`) crea una empresa y dos obras de ejemplo (solo la
primera vez, mientras la tabla esté vacía) para que se pueda probar enseguida.

Los tests (`mvn test`) usan su propia configuración en
`src/test/resources/application.yml` con H2 en memoria, así que no
dependen de tener PostgreSQL arrancado.

## Endpoints disponibles

| Método | Ruta              | Descripción              |
|--------|-------------------|---------------------------|
| GET    | `/api/obras`      | Lista todas las obras     |
| GET    | `/api/obras/{id}` | Obtiene una obra          |
| POST   | `/api/obras`      | Crea una obra             |
| PUT    | `/api/obras/{id}` | Actualiza una obra        |
| DELETE | `/api/obras/{id}` | Elimina una obra          |

Ejemplo de creación:

```bash
curl -X POST http://localhost:8080/api/obras \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Local de la Plaza","cliente":"Ana Gil","direccion":"Pl. Mayor 3","ciudad":"Madrid"}'
```

## Documentación

Descripción más detallada, diagrama entidad-relación y guía de
configuración de la base de datos en pgAdmin:
[`docs/documentacion.md`](docs/documentacion.md).

## Modelo de datos 

Entidades JPA en `src/main/java/com/presgo/backend/model`:

- **Empresa** — datos del estudio (nombre, CIF, logo...).
- **Obra** — un proyecto de reforma, pertenece a una Empresa.
- **Estancia** — una estancia de una Obra, con sus medidas de campo.
- **ConceptoPrecio** — un concepto del catálogo de precios (código,
  descripción, unidad, precio unitario), con origen `CATALOGO_API` o
  `MANUAL` para no pisar ediciones manuales en la ingesta automática.
- **Presupuesto** — una versión de presupuesto de una Obra.
- **Capitulo** — agrupación de partidas dentro de un Presupuesto
  (Demoliciones, Acabados, Instalaciones, Trabajos auxiliares...).
- **Partida** — una línea de presupuesto, opcionalmente enlazada a un
  ConceptoPrecio del catálogo y a la Estancia que la mide.


