# Jakarta Demo Modulith

Small Jakarta EE demo application with:

- Jakarta EE 10
- JAX-RS
- CDI
- JPA
- H2
- Flyway
- jMolecules
- ArchUnit
- Open Liberty
- Plain HTML, CSS, and JavaScript

## Architecture

The project is shaped like a small modulith with onion-style rings.

Top-level modules:

- `demo`
- `dashboard`
- `guestbook`
- `showcase`

Each business module is split into:

- `domain.model`
- `application`
- `infrastructure`

jMolecules is used to express:

- DDD building blocks like aggregate roots, repositories, and services
- onion rings through `package-info.java`

ArchUnit tests verify:

- onion layer boundaries
- cycle-free top-level modules

## Business Shape

`guestbook`

- stores guestbook entries
- supports create and delete

`showcase`

- stores module showcase cards
- supports progressing a card through a tiny workflow

`dashboard`

- aggregates counts and summary information for the frontend

`demo`

- restores the seeded demo state across modules

## Run locally

```bash
mvn package
mvn liberty:run
```

Open:

- app: `http://localhost:9080/`
- H2 console: `http://localhost:9080/h2-console`

If you are using an IDE and the editor shows missing imports even though Maven builds are green, reload the Maven project so the updated test dependencies and generated classpath are picked up.

## API

- `GET /api/dashboard`
- `GET /api/message` (legacy alias for compatibility)
- `GET /api/entries`
- `POST /api/entries`
- `DELETE /api/entries/{id}`
- `GET /api/showcase`
- `POST /api/showcase/{id}/advance`
- `POST /api/showcase/reset`
- `POST /api/demo/reset`

Validation and application errors are returned as JSON with HTTP status, message, path, and optional validation details.

The file-based H2 database keeps your demo data across restarts. Flyway owns the schema setup, Showcase reset is explicit via `POST /api/showcase/reset`, and `POST /api/demo/reset` restores the full demo seed state.

## Demo flow

Use this 2 minute walkthrough when presenting the project:

1. Open the landing page and explain the three modules: `dashboard`, `guestbook`, and `showcase`.
2. Create a guestbook entry to show request handling, validation, persistence, and live dashboard counters.
3. Advance a showcase card to show a second aggregate with simple workflow behavior.
4. Use `Reset demo` to restore the seeded guestbook and showcase state for the next run.
5. Open the H2 console to inspect persisted data directly.
6. Point to the architecture tests as the guard rails for the modulith structure.

## H2 Console

Use these values:

- JDBC URL: `jdbc:h2:file:./target/liberty/wlp/usr/servers/defaultServer/jakartademo-db-flyway-9080;AUTO_SERVER=TRUE`
- User Name: `sa`
- Password: leave empty

Notes:

- the H2 database is file-based, so the app and console can inspect the same data
- the `.m2/` folder in this project is only a local Maven cache used in sandboxed runs; regular local development can continue to use your normal `~/.m2`

## Tests

```bash
mvn test
mvn verify
```

The test suite contains:

- service behavior tests
- ArchUnit architecture checks
- HTTP integration test for the guestbook API, validation errors, and demo reset behavior

Key test files:

- [OnionArchitectureTest.java](src/test/java/com/example/jakartademo/architecture/OnionArchitectureTest.java)
- [GuestbookApplicationServiceTest.java](src/test/java/com/example/jakartademo/guestbook/application/GuestbookApplicationServiceTest.java)
- [ShowcaseApplicationServiceTest.java](src/test/java/com/example/jakartademo/showcase/application/ShowcaseApplicationServiceTest.java)
- [GuestbookApiIT.java](src/test/java/com/example/jakartademo/guestbook/infrastructure/web/GuestbookApiIT.java)
