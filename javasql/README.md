javasql — migrated Spring Boot app

This folder (`javasql`) contains a small Spring Boot application created by migrating key classes from the original project and wiring an H2 in-memory database for development.

Quick start (Windows PowerShell)

1. Build and run (H2 in-memory):

```powershell
cd javasql
.\gradlew.bat clean build --no-daemon --refresh-dependencies
.\gradlew.bat bootRun
```

2. Access endpoints

- GET all readers: http://localhost:8080/api/readers
- POST a reader: POST http://localhost:8080/api/readers with JSON body {"id":1,"imie":"Jan","nazwisko":"Kowalski","email":"jan@example.com"}

3. H2 console

- http://localhost:8080/h2-console
- JDBC URL: jdbc:h2:mem:javasqldb
- User: sa
- Password: (empty)

Using Oracle in production

- The app defaults to H2 for development. To run against Oracle:
  - The app defaults to H2 for development. To run against Oracle:
   1. Place the Oracle JDBC driver (ojdbc.jar) into `javasql/libs/ojdbc.jar`.
     - Do NOT commit `ojdbc.jar` to source control (it's proprietary).
   2. In `javasql/build.gradle` uncomment the runtime dependency line if you want Gradle to include the jar at runtime:
     ```groovy
     runtimeOnly files('libs/ojdbc.jar')
     ```
   3. The `oracle` profile in `src/main/resources/application.yml` has defaults set (the values you gave). For safety it's better to provide credentials via environment variables; the app supports these variables:
     - `ORACLE_URL` (default: `jdbc:oracle:thin:@155.158.112.45:1521:oltpstud`)
     - `ORACLE_USER` (default: `ziibd28`)
     - `ORACLE_PASSWORD` (default: `haslo2025`)
   4. Set environment variables in PowerShell (recommended) and run with the oracle profile:
     ```powershell
     # set env vars for this session
     $env:ORACLE_URL = 'jdbc:oracle:thin:@155.158.112.45:1521:oltpstud'
     $env:ORACLE_USER = 'ziibd28'
     $env:ORACLE_PASSWORD = 'haslo2025'

     # start the app with the oracle profile
     cd javasql
     .\gradlew.bat bootRun --no-daemon --args='--spring.profiles.active=oracle'
     ```
   5. Alternatively run the produced jar with the driver on the classpath:
     ```powershell
     cd javasql\build\libs
     java -cp "libs/ojdbc.jar;javasql-0.0.1-SNAPSHOT.jar" -Dspring.profiles.active=oracle com.sqljava.javasql.JavasqlApplication
     ```

Notes and what I changed

- Kept original package names `pl.edu.sqljava` for migrated domain code to minimize changes.
- Added `ReaderRepository`, `AuthorRepository`, `BookRepository`, `LoanRepository` implemented with `JdbcTemplate`.
- Added `DatabaseInitializer` which runs `db/init.sql` on startup (works with H2 schema provided).
- Added `OracleConnection` wrapper that exposes a static `getConnection()` for compatibility with any raw-JDBC code; the project uses `JdbcTemplate` repositories instead.

Next actions you may want:

- Convert remaining raw DAO classes from the original project to use `JdbcTemplate` or wire them to the `OracleConnection` component.
- Add REST controllers for Authors/Books/Loans if you need endpoints for those entities.
- Add integration tests.

If you want I can now:
- Add controllers for Authors, Books, Loans, and sample data endpoints, or
- Convert any remaining raw JDBC DAOs from the main project into `JdbcTemplate`-based repositories, or
- Add a small integration test suite.

Tell me which of the above you'd like next and I will implement it and verify the build/run.
