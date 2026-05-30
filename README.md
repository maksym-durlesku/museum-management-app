## Programming 5 – Museums Application

### Student information

- **Name**: Maksym Durlesku
- **KdG email**: maksym.durlesku@student.kdg.be
- **Student ID**: 0172822-65
- **Academic year**: 2025-2026
- **Group**: ACS201

### Domain entities

| Entity | Description |
|--------|-------------|
| **ApplicationUser** | Registered user (name, email, hashed password, role `ADMIN` or `USER`). Used for login and museum ownership. |
| **Museum** | Museum (name, location, established date, visitor capacity, rating, images, public flag, type). |
| **Exhibit** | Exhibit (title, description, creation date, number of items, estimated value, images, on-display flag, category). |
| **ExhibitMuseum** | Join table linking exhibits and museums (many-to-many). |
| **Curator** | Curator assigned to a museum (name, specialization, hire date, experience, salary, profile image, certification). |

#### Relationships

- **ApplicationUser** → **Museum**: one-to-many (`owner`). Each museum has one owner; a user can own many museums. New museums created via the API are linked to the logged-in user.
- **Museum** ↔ **Exhibit**: many-to-many through **ExhibitMuseum**. An exhibit can appear in several museums; a museum can list several exhibits.
- **Museum** → **Curator**: one-to-many. A curator belongs to at most one museum; a museum can have many curators.

`ExhibitMuseum` is the only association entity between exhibits and museums; `ApplicationUser` is not linked to exhibits or curators directly.

### Prerequisites

- **Java** 21 (or a compatible JDK installed and on your `PATH`)
- **Gradle wrapper** (already included in the project)
- **Docker** and **Docker Compose** to run the PostgreSQL database
- **Node.js/npm** (optional on the host): the Gradle Node plugin can download Node for `npm install`; you still run `npm run build` yourself when frontend sources change (see [Week 11](#week-11))

### Build and run instructions (CLI only)

All commands below are executed from the **project root** (the directory containing `build.gradle` and `package.json`). No IDE is required.

#### 1. Start the PostgreSQL database

```bash
docker compose up -d
```

This starts a PostgreSQL container using the configuration in `docker-compose.yml` (database `boardgames`, user `spring`, password `spring` exposed on port `5050`).

#### 2. Build the frontend (webpack)

Required on first clone and after any change under `src/main/js/` or `src/main/scss/`:

```bash
npm install
npm run build
```

Generated assets are written to `src/main/resources/static/js/` and `css/` (gitignored).

#### 3. Build the backend

On macOS/Linux:

```bash
./gradlew clean build
```

On Windows (PowerShell or cmd):

```bash
gradlew clean build
```

#### 4. Run the application

On macOS/Linux:

```bash
./gradlew bootRun
```

On Windows:

```bash
gradlew bootRun
```

By default, the application starts on port `8080`.\
Once started, you can open it in a browser at:

- `http://localhost:8080/` – home page
- `http://localhost:8080/museums` – museums overview
- `http://localhost:8080/exhibits` – exhibits overview

Default seeded admin login: `max@gmail.com` / `12345` (see [Week 4](#week-4)).

#### 5. Stopping the application and database

- Stop the Spring Boot application with `Ctrl + C` in the terminal where `bootRun` is running.
- Stop and remove the PostgreSQL container:

```bash
docker compose down
```

#### 6. Run all tests (single command)

Integration, authorization, and unit tests all run together via Gradle. Test classes use `@ActiveProfiles("test")`, so the **`test`** Spring profile is applied automatically—you normally do **not** need to pass a profile flag.

**Prerequisite:** start the dedicated test PostgreSQL instance (see [Week 6](#week-6), [Week 8](#week-8), or [Week 9](#week-9) for details):

```bash
docker compose -f docker-compose.test.yml up -d
```

On macOS/Linux:

```bash
./gradlew test
```

On Windows:

```bash
gradlew test
```

To enable the `test` profile explicitly from the command line (optional; equivalent when test classes use `@ActiveProfiles("test")`):

On macOS/Linux:

```bash
./gradlew test -Dspring.profiles.active=test
```

On Windows:

```bash
gradlew test -Dspring.profiles.active=test
```

Stop the test database when finished:

```bash
docker compose -f docker-compose.test.yml down
```

---

## Week 2

### Fetching exhibits of one museum – OK (200)

**Request**

```
GET http://localhost:8080/api/museums/1/exhibits
Accept: application/json
```

**Response**

```
HTTP/1.1 200 OK
Content-Type: application/json

[
  { "id": 1, "title": "Mona Lisa", "category": "PAINTING" },
  { "id": 2, "title": "Impressionist Masters", "category": "PAINTING" }
]
```

### Fetching exhibits of one museum – Not Found (404)

**Request**

```
GET http://localhost:8080/api/museums/9999/exhibits
Accept: application/json
```

**Response**

```
HTTP/1.1 404 Not Found
Content-Type: application/json

{ "message": "Museum #9999 not found" }
```

### Deleting one museum – No Content (204)

**Request**

```
DELETE http://localhost:8080/api/museums/35
Accept: application/json
```

**Response**

```
HTTP/1.1 204 No Content
```

### Deleting one museum – Not Found (404)

**Request**

```
DELETE http://localhost:8080/api/museums/9999
Accept: application/json
```

**Response**

```
HTTP/1.1 404 Not Found
Content-Type: application/json

{ "message": "Museum #9999 not found" }
```

---

## Week 3

### Creating a museum – Created (201)

**Request**

```http
POST http://localhost:8080/api/museums
Accept: application/json
Content-Type: application/json

{
  "name": "New Museum",
  "location": "Kyiv, Ukraine",
  "visitorCapacity": 1500,
  "rating": 4.2,
  "type": "ART",
  "isPublic": true,
  "imageFileName": "museum.jpg"
}
```

**Response**

```http
HTTP/1.1 201 Created
Content-Type: application/json

{
  "id": 35,
  "name": "New Museum",
  "location": "Kyiv, Ukraine",
  "visitorCapacity": 1500,
  "rating": 4.2,
  "type": "ART",
  "isPublic": true,
  "imageFileName": "museum.jpg"
}
```

### Creating a museum – Bad Request (400)

**Request**

```http
POST http://localhost:8080/api/museums
Accept: application/json
Content-Type: application/json

{
  "name": "",
  "location": "abc",
  "visitorCapacity": 0,
  "rating": 7.5,
  "type": "ART",
  "isPublic": true,
  "imageFileName": null
}
```

**Response**

```http
HTTP/1.1 400 Bad Request
Content-Type: application/json

{
  "errors": [
    "name must not be blank",
    "location size must be between 5 and 300",
    "visitorCapacity must be greater than or equal to 1",
    "rating must be less than or equal to 5.0"
  ]
}
```

### Updating a museum – OK (200)

**Request**

```http
PATCH http://localhost:8080/api/museums/1
Accept: application/json
Content-Type: application/json

{
  "name": "Updated Museum",
  "location": "Vienna, Austria",
  "visitorCapacity": 2000,
  "rating": 4.5,
  "type": "OTHER",
  "isPublic": false,
  "imageFileName": "updated.jpg"
}
```

**Response**

```http
HTTP/1.1 200 OK
Content-Type: application/json

{
  "id": 1,
  "name": "Updated Museum",
  "location": "Vienna, Austria",
  "visitorCapacity": 2000,
  "rating": 4.5,
  "type": "OTHER",
  "isPublic": false,
  "imageFileName": "updated.jpg"
}
```

### Updating a museum – Not Found (404)

**Request**

```http
PATCH http://localhost:8080/api/museums/9999
Accept: application/json
Content-Type: application/json

{
  "name": "Ghost Museum",
  "location": "Nowhere",
  "visitorCapacity": 100,
  "rating": 3.0,
  "type": "ART",
  "isPublic": true,
  "imageFileName": "ghost.jpg"
}
```

**Response**

```http
HTTP/1.1 404 Not Found
Content-Type: application/json

{ "message": "Museum #9999 not found" }
```

### Updating a museum – Bad Request (400)

**Request**

```http
PATCH http://localhost:8080/api/museums/1
Accept: application/json
Content-Type: application/json

{
  "name": "",
  "location": "abc",
  "visitorCapacity": 0,
  "rating": 9.0,
  "type": "ART",
  "isPublic": true,
  "imageFileName": null
}
```

**Response**

```http
HTTP/1.1 400 Bad Request
Content-Type: application/json

{
  "errors": [
    "name size must be between 2 and 200",
    "location size must be between 5 and 300",
    "visitorCapacity must be greater than or equal to 1",
    "rating must be less than or equal to 5.0"
  ]
}
```

---

## Week 4

### Seeded users (for Spring Security)

The following users are created automatically via `data.sql`:

- **User 1** – login: `max@gmail.com`, password: `12345`
- **User 2** – login: `anna@gmail.com`, password: `123321`
- **User 3** – login: `john@gmail.com`, password: `1234554321`

All of them can be used to log in through the custom login page at `/login`.

### Example pages

- **Public page (no authentication required)**:
  - Home page – [`http://localhost:8080/`](http://localhost:8080/)
  - Museums overview – [`http://localhost:8080/museums`](http://localhost:8080/museums)

- **Page that requires authentication**:
  - Add museum form – [`http://localhost:8080/museums/add`](http://localhost:8080/museums/add)
  - Add exhibit form – [`http://localhost:8080/exhibits/add`](http://localhost:8080/exhibits/add)

---

## Week 5

### Seeded users

The following users are inserted in the seeding step (`data.sql`):

- **Maksym Durlesku**
  - Login: `max@gmail.com`
  - Password: `12345`
  - Role: `ADMIN`
- **Anna Smith**
  - Login: `anna@gmail.com`
  - Password: `123321`
  - Role: `USER`
- **John Brown**
  - Login: `john@gmail.com`
  - Password: `1234554321`
  - Role: `USER`

### Roles and access overview

This application uses 3 user categories: unauthenticated users, `USER`, and `ADMIN`.

- **Unauthenticated users**
  - Can open public pages like `/`, `/information`, `/museums/**`, `/exhibits/**`, and `GET /api/museums/{id}/exhibits`.
  - Cannot access protected actions (create/update/delete museums, add forms, logout); protected requests are redirected to `/login` (or return `403` for API calls).

- **USER**
  - Can log in and create new museums. Newly created museums are automatically linked to the logged-in user as owner.
  - Can update/delete only museums they own.
  - Can open authenticated UI actions such as Add Museum (`/museums/add`) and Add Exhibit (`/exhibits/add`).

- **ADMIN**
  - Can do everything a `USER` can.
  - Can update/delete any museum, including museums owned by other users.

### Information hidden from unauthenticated users

For guests, the UI hides authenticated actions in the navigation bar:

- Add Exhibit link: `/exhibits/add`
- Add Museums link: `/museums/add`
- Logout button

When not authenticated, only Login and Register links are shown:

- Login: `/login`
- Register: `/register`

### User relation to other entities and update rules

The persisted user entity is `ApplicationUser`.\
The selected complex-authorization entity is `Museum`:

- `ApplicationUser` (one) - `Museum` (many) via the museum `owner` relation.
- During museum creation, the logged-in user is set as the owner automatically.
- Museum information (list/details) is accessible to all users, including unauthenticated users (`/museums` and `/museums/{id}`).
- Update/delete permissions are checked by ownership + role:
  - owner of the museum -> allowed
  - `ADMIN` - allowed
  - other authenticated users - denied

Reference pages:

- Museums list: [`http://localhost:8080/museums`](http://localhost:8080/museums)
- Museum details: [`http://localhost:8080/museums/{id}`](http://localhost:8080/museums/1)

---

## Week 6

### Spring profiles and test data isolation

To keep tests isolated from production/development data, tests run with the `test` profile:

- Test classes use `@ActiveProfiles("test")`.
- Test profile properties are stored in `src/test/resources/application-test.properties`.
- In this profile, SQL seeding is disabled via `spring.sql.init.mode=never`, so `src/main/resources/sql/data.sql` does not interfere with test runs.
- The test profile points to a dedicated PostgreSQL database (`prog5`) on port `5435`, separate from the default app database.

### How to run tests from the command line

All commands below are executed from the project root.

#### 1. Start the test PostgreSQL database

```bash
docker compose -f docker-compose.test.yml up -d
```

This starts a dedicated PostgreSQL container for tests with:

- DB: `prog5`
- User: `springtest`
- Password: `springtest`
- Port: `5435`

#### 2. Run the tests

On macOS/Linux:

```bash
./gradlew test
```

On Windows:

```bash
gradlew test
```

#### 3. Stop the test database

```bash
docker compose -f docker-compose.test.yml down
```

---

## Week 8

### Running all tests (single command)

All integration and authorization tests run with the Spring profile **`test`**. Test classes use `@ActiveProfiles("test")`, so the profile is applied automatically when Gradle runs the test task—you do not need a separate profile flag for a normal run.

Use the same steps as in [Week 6](#week-6) (start the test database, then run tests from the project root):

#### 1. Start the test PostgreSQL database

```bash
docker compose -f docker-compose.test.yml up -d
```

#### 2. Run all tests

On macOS/Linux:

```bash
./gradlew test
```

On Windows:

```bash
gradlew test
```

To force the `test` profile explicitly from the command line (optional; equivalent when `@ActiveProfiles("test")` is present on test classes):

On macOS/Linux:

```bash
./gradlew test -Dspring.profiles.active=test
```

On Windows:

```bash
gradlew test -Dspring.profiles.active=test
```

#### 3. Stop the test database

```bash
docker compose -f docker-compose.test.yml down
```

### Code coverage (IntelliJ)


![Week 8 code coverage in IntelliJ](src/main/resources/static/images/tests/tests_week_8.png)

### Test classes by category

| Category | Class | Package | What is tested |
|----------|-------|---------|----------------|
| **MVC integration tests** | `MuseumControllerTest` | `com.example.prog5.controller` | `GET /museums`, `GET /museums/{id}` (model + path), `POST /museums/add` (authenticated vs anonymous) |
| **API integration tests** | `MuseumApiControllerTest` | `com.example.prog5.webapi` | `GET /api/museums/search`, `POST /api/museums`, `DELETE` / `PATCH /api/museums/{id}` (JSON, status codes, parameters) |
| **Role verification tests** | `MuseumServiceTest` | `com.example.prog5.service` | `deleteMuseum` and `update` via `@PreAuthorize`: owner, other user, `ADMIN`, anonymous |
| **Role verification tests** | `MuseumApiControllerTest` | `com.example.prog5.webapi` | Same authorization rules through REST: owner, other user (`403`), `ADMIN`, unauthenticated (`401`) |

Supporting test infrastructure (not counted as the three categories above):

- `TestHelper` — test data setup and cleanup (`@BeforeEach` / `@AfterEach`)
- `application-test.properties` — test database and `spring.sql.init.mode=never`
- Other tests: `ExhibitServiceTest`, `ExhibitRepositoryTest`, `Prog5ApplicationTests`

---

## Week 9

### Unit testing (mocking)

Unit tests isolate the class under test by mocking its dependencies. They complement the integration tests from [Week 8](#week-8) (MockMvc, real database, security).

| What | Class | Package | Notes |
|------|-------|---------|-------|
| **Web API unit tests** | `MuseumApiControllerUnitTest` | `com.example.prog5.webapi` | `POST add` (`/api/museums`): success, exhibit IDs, service failure. Dependencies mocked with `@MockitoBean` (`MuseumQueryService`, `MuseumCommandService`, `MuseumMapper`). |
| **Service unit tests** | `MuseumServiceUnitTest` | `com.example.prog5.service` | `getMuseumById`, `deleteMuseum`, `createMuseum`, `update`: happy path and error cases. JPA repositories mocked with `mock()` in `@BeforeEach` (same style as the course `IssueServiceUnitTest` example). |

### Running all tests

All tests (unit + integration) are executed with **one command** from the project root. Full CLI steps—including the test database and optional explicit profile—are documented in [Build and run instructions → Run all tests](#5-run-all-tests-single-command).

Quick reference:

1. `docker compose -f docker-compose.test.yml up -d`
2. `./gradlew test` (macOS/Linux) or `gradlew test` (Windows)
3. `docker compose -f docker-compose.test.yml down`

The **`test`** profile is configured in `src/test/resources/application-test.properties` (separate DB on port `5435`, `spring.sql.init.mode=never`).

### Test classes by category

| Category | Class(es) |
|----------|-----------|
| **Mocking tests** | `MuseumApiControllerUnitTest`, `MuseumServiceUnitTest` |
| **`verify` tests** | `MuseumApiControllerUnitTest`, `MuseumServiceUnitTest` |

Both classes use Mockito `verify(...)` with specific arguments (for example `eq(9)`, `ArgumentCaptor` on `save`). Controller tests assert calls to `MuseumCommandService` and `MuseumMapper`; service tests assert repository `delete`, `save`, and `deleteByMuseum_MuseumID`.

### Continuous integration (GitLab)

The CI pipeline (`.gitlab-ci.yml`) runs on every push with **build** and **test** stages, Gradle cache, a `postgres` service in the test job, and a JUnit report uploaded from `build/test-results/test/**/TEST-*.xml`.

**JUnit test report (recent successful pipeline):** [Pipeline #2549255308 — Tests](https://gitlab.com/kdg-ti/programming-5/projects-25-26/acs201/maksym.durlesku/spring-backend/-/pipelines/2549255308/test_report)

### Code coverage (IntelliJ)


![Week 9 code coverage in IntelliJ](src/main/resources/static/images/tests/tests_week_9.png)

## Week 11

### Build instructions (npm subproject)

The project includes an embedded frontend built with **npm** and **webpack**. The Gradle Node plugin can download Node and npm when needed; the frontend bundles are produced by webpack, not by the Java compiler.

- **Sources:** `src/main/js/` (JavaScript), `src/main/scss/` (SCSS)
- **Output:** `src/main/resources/static/js/` and `src/main/resources/static/css/` (gitignored; generated by webpack)
- **SCSS:** page bundles import shared styles from `src/main/scss/site.scss` (Bootstrap Sass variables, Bootstrap Icons, layout)
- **Tooling:** ESLint (`npm run lint`), dprint (`npm run format`) — configs at the project root

#### When to run `npm run build`

After **any change** to files under `src/main/js/` or `src/main/scss/`, run `npm run build` before starting or refreshing the app. Spring serves the generated files from `static/js` and `static/css`; without a rebuild, the browser will show old CSS/JS.

`processResources.dependsOn npm_run_build` is intentionally **not** enabled in `build.gradle` (the line is commented out), so `./gradlew bootRun` does **not** run webpack automatically.

#### Typical workflow

From the project root:

```bash
# First time (or after pulling dependency changes)
npm install

# After editing frontend sources
npm run build

# Then run the Spring Boot app
./gradlew bootRun
```

Optional quality checks:

```bash
npm run lint
npm run format
```

For a full backend build and tests, still run `./gradlew build` or `./gradlew test` as usual (see [Week 6](#week-6)); run `npm run build` separately whenever the frontend changed.

### Bootstrap icon

| | |
|---|---|
| **Icon** | `bi-check2-circle` (Bootstrap Icons) |
| **URL** | [http://localhost:8080/museums/1](http://localhost:8080/museums/1) — on the **Save changes** button in the museum edit section (replace `1` with any existing museum id) |
| **Source file** | `src/main/resources/templates/museum-details.html` |

Icons are loaded via `bootstrap-icons` in `src/main/scss/site.scss`.

### Custom client-side form validation

| | |
|---|---|
| **Form** | Add Museum (`#add-museum-form`) |
| **URL** | [http://localhost:8080/museums/add](http://localhost:8080/museums/add) (requires login, e.g. `max@gmail.com` / `12345`) |
| **Source files** | `src/main/js/add-museum.js`, `src/main/resources/templates/add-museum.html` |

Uses the [`validator`](https://www.npmjs.com/package/validator) npm package. Submit with empty or invalid fields to see client-side alerts before the request is sent.

### JavaScript dependencies

Declared in `package.json`.

#### `axios` (HTTP client)

| | |
|---|---|
| **Source files** | `src/main/js/add-museum.js`, `src/main/js/museum.js`, `src/main/js/museums.js` |
| **URL & user action** | [http://localhost:8080/museums/add](http://localhost:8080/museums/add) — log in, fill the form, submit → creates a museum via `POST /api/museums`. |
| | [http://localhost:8080/museums/1](http://localhost:8080/museums/1) — click **Load exhibits** → `GET /api/museums/{id}/exhibits`; as owner/admin, edit and click **Save changes** → `PATCH /api/museums/{id}`. |
| | [http://localhost:8080/museums](http://localhost:8080/museums) — log in as owner or `ADMIN`, click **Remove** on a deletable museum → `DELETE /api/museums/{id}`. |

#### `dayjs` (date formatting)

| | |
|---|---|
| **Source file** | `src/main/js/museum.js` |
| **URL & user action** | [http://localhost:8080/museums/1](http://localhost:8080/museums/1) — click **Load exhibits**; creation dates are formatted (e.g. `17 May 2024`). |

#### `validator` (client-side validation)

| | |
|---|---|
| **Source file** | `src/main/js/add-museum.js` |
| **URL & user action** | [http://localhost:8080/museums/add](http://localhost:8080/museums/add) — submit with invalid or empty fields to trigger validation alerts. |

#### Other frontend packages

| Package | Role | Source |
|---------|------|--------|
| `bootstrap` | UI (JS + Sass) | `src/main/js/site.js`, `src/main/scss/site.scss` |
| `bootstrap-icons` | Icon font | `src/main/scss/site.scss`, `museum-details.html` |

#### Shared ES module

| | |
|---|---|
| **Module** | `src/main/js/lib/csrf.js` |
| **Used by** | `add-museum.js`, `museum.js`, `museums.js` |

---

## Week 12

### Asynchronous CSV import

- Admin-only page at [`/museums/import`](http://localhost:8080/museums/import) (MVC form upload, `ROLE_ADMIN`).
- `POST` starts import and returns the page immediately with a message that processing is in progress (no waiting for all DB inserts).
- CSV parsing and saving run in `@Async` on `MuseumServiceSpringDataImpl#importMuseum`.
- Sample file: `src/main/resources/test-museum.csv` (semicolon-separated museums, header row skipped).

### Caching (museum search)

- Search by name on [`/museums`](http://localhost:8080/museums) via `GET /api/museums/search?text=...` (`@Cacheable("museumSearch")` on `searchMuseums`).
- The same search term does not query the database twice while the cache entry is valid.
- Cache is cleared on create, update, delete, and CSV import (`@CacheEvict` on `museumSearch`).

`@EnableAsync`, `@EnableCaching`, and `spring-boot-starter-cache` are configured in the application.
