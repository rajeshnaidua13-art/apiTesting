## Rest Assured End-to-End Framework

This project is a production-grade Rest Assured + TestNG API automation framework featuring:

- Configuration management (env-based properties)
- POM-style service clients and request/response models
- Reusable request/response specs and logging
- Test data from JSON/CSV/Excel and dynamic factory
- JSON schema validation
- Authentication and CRUD examples (using `reqres.in`, `dummyjson.com`, and `gorest.co.in`)
- Allure reporting
- CI-ready via Maven and GitHub Actions

### Project Structure

```
src
 ├─ main
 │   ├─ java/com/example/api
 │   │   ├─ config/ConfigManager.java
 │   │   ├─ data/DataFactory.java
 │   │   ├─ models/user/{CreateUserRequest, UpdateUserRequest, User}.java
 │   │   ├─ routes/Routes.java
 │   │   ├─ services/UserService.java
 │   │   ├─ specs/{RequestSpecFactory, ResponseSpecFactory}.java
 │   │   └─ utils/{JsonDataReader, CsvDataReader, ExcelDataReader, DbClient}.java
 │   └─ resources/config-{dev,qa}.properties
 └─ test
     ├─ java/com/example/api/tests/{UserApiTests, AuthTests}.java
     └─ resources/
         ├─ schemas/user-list-schema.json
         ├─ testdata/{users.json, users.csv}
         ├─ testng.xml
         └─ allure.properties
```

### Prerequisites

- Java 17+
- Maven 3.9+

### Configuration

- Default environment is `dev`. Override via:
  - Maven: `-Denv=qa`
  - Env var: set `env=qa`

`src/main/resources/config-<env>.properties`:

- `base.url`: API base URL
- `timeout.seconds`: response time SLA in seconds
- `auth.token`: optional bearer token (if your API needs it)
- `db.*`: example DB connection for validation (defaults to in-memory H2)

### How to Run Tests

Run all tests with default `dev` env:

```bash
mvn clean test -Dsurefire.suiteXmlFiles=src/test/resources/testng.xml
```

Run DummyJSON auth tests (use dummy env):

```bash
mvn clean test -Denv=dummy -Dsurefire.suiteXmlFiles=src/test/resources/testng.xml
```

Run GoRest API create user tests:

```bash
mvn clean test -Denv=gorest -Dsurefire.suiteXmlFiles=src/test/resources/testng.xml
```

Run against `qa` env:

```bash
mvn clean test -Denv=qa -Dsurefire.suiteXmlFiles=src/test/resources/testng.xml
```

Run a single class:

```bash
mvn -Dtest=com.example.api.tests.UserApiTests test -Denv=dev
```

### Allure Report

Generate and open report:

```bash
mvn allure:serve
```

Or generate static report:

```bash
mvn allure:report
# output: target/site/allure-maven-plugin/index.html
```

### Test Data

- CSV: `src/test/resources/testdata/users.csv`, `src/test/resources/testdata/gorest-users.csv`
- JSON: `src/test/resources/testdata/users.json`, `src/test/resources/testdata/gorest-users.json`
- Excel: Use `ExcelDataReader.readSheet("testdata/your.xlsx", "Sheet1")`
- Dummy auth JSON: `src/test/resources/testdata/dummy-auth.json`

### Database Validation (Optional)

Example usage inside a test:

```java
try (DbClient db = new DbClient()) {
    var rows = db.query("SELECT 1 AS ok");
}
```

Update DB connection in `config-<env>.properties` for your environment.

### CI Tips

- Add this to your pipeline: `mvn -B -Denv=qa clean test`
- Publish `target/allure-results` with your CI artifacts and post-process with Allure if needed.

### Notes

- Endpoints use `https://reqres.in` for demo purposes. Replace `Routes` and models/services to target your real APIs.


