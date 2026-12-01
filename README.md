# GearShare

![CI](https://github.com/DanielG-eng/gearshare/actions/workflows/ci.yml/badge.svg)

A REST backend for lending out outdoor equipment (tents, skis, climbing gear, kayaks) in a local outdoor club with about 80 members. It replaces the spreadsheet the club uses today, with an API that validates input and keeps the data consistent.

The project is built in sprints against a client brief, with each sprint reviewed like a real client/tech-lead handover. See the [roadmap](#roadmap).

## Tech stack

- Java 25, Spring Boot 4 (Spring Web MVC, Bean Validation)
- Maven (wrapper included, nothing to install apart from a JDK)
- JUnit 5
- GitHub Actions CI runs the tests on every push and pull request

## Run it

Requires JDK 25.

```bash
./mvnw spring-boot:run
```

On Windows: `mvnw.cmd spring-boot:run`. The API is then available at `http://localhost:8080`.

Run the tests:

```bash
./mvnw test
```

## API

| Method | Path             | Description                 | Success          | Errors                     |
|--------|------------------|-----------------------------|------------------|----------------------------|
| GET    | `/api/gear`      | List all gear               | `200 OK`         |                            |
| GET    | `/api/gear/{id}` | Get one item                | `200 OK`         | `404` if not found         |
| POST   | `/api/gear`      | Add an item                 | `201 Created`    | `400` on invalid input     |
| PUT    | `/api/gear/{id}` | Replace an item             | `200 OK`         | `400`, `404`               |
| DELETE | `/api/gear/{id}` | Remove an item              | `204 No Content` | `404` if not found         |

**Fields**

| Field       | Type    | Rules                                             |
|-------------|---------|---------------------------------------------------|
| `name`      | string  | required, not blank                               |
| `category`  | enum    | required: `TENT`, `SKIS`, `CLIMBING`, `KAYAK`, `OTHER` |
| `condition` | enum    | required: `GOOD`, `WORN`, `BROKEN`                |
| `available` | boolean | defaults to `false`                               |

### Example requests

Add an item:

```bash
curl -i -X POST http://localhost:8080/api/gear \
  -H "Content-Type: application/json" \
  -d '{"name": "2-person tent", "category": "TENT", "condition": "GOOD", "available": true}'
```

```http
HTTP/1.1 201 Created

{"id": 1, "name": "2-person tent", "category": "TENT", "condition": "GOOD", "available": true}
```

List all items:

```bash
curl http://localhost:8080/api/gear
```

Get one item (returns `404` if the id doesn't exist):

```bash
curl -i http://localhost:8080/api/gear/1
```

Update an item:

```bash
curl -i -X PUT http://localhost:8080/api/gear/1 \
  -H "Content-Type: application/json" \
  -d '{"name": "2-person tent", "category": "TENT", "condition": "WORN", "available": false}'
```

Delete an item:

```bash
curl -i -X DELETE http://localhost:8080/api/gear/1
```

Invalid input returns `400` with one message per field:

```bash
curl -i -X POST http://localhost:8080/api/gear \
  -H "Content-Type: application/json" \
  -d '{"name": "", "condition": "GOOD"}'
```

```http
HTTP/1.1 400 Bad Request

{"name": "Name is required", "category": "Category is required"}
```

All of these requests are also in [`requests.http`](requests.http), which you can run straight from IntelliJ IDEA.

## Project structure

```
src/main/java/com/fjordflow/gearshare/
├── controller/   REST endpoints, kept thin
├── service/      business logic (in-memory storage for now)
├── dto/          request and response records, so the model is never exposed directly
├── model/        GearItem, Category, Condition
└── exception/    global error handling (validation → 400)
```

## Roadmap

- [x] **Sprint 1: Project setup and first REST endpoints.** CRUD API, DTOs, service layer, validation, in-memory storage
- [ ] **Sprint 2: Database and persistence.** Spring Data JPA, entities and relationships, PostgreSQL, Flyway migrations
- [ ] **Sprint 3: Business rules and validation.** Lending rules, custom exceptions, consistent error responses
- [ ] **Sprint 4: Testing.** JUnit 5, Mockito, `@WebMvcTest`, `@DataJpaTest`, Testcontainers
- [ ] **Sprint 5: Security.** Spring Security, authentication, admin and member roles
- [ ] **Sprint 6: Production-readiness.** Config profiles, logging, Actuator, OpenAPI docs, Docker
- [ ] **Sprint 7: Extra.** Overdue-loan reminders, email, caching, or a simple frontend

Each sprint is developed on its own branch and merged into `main` through a pull request.
