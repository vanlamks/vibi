Run instructions (quick local run)

Backend (requires Java 17 and Maven):

1) From `Project/Backend` run:

```bash
mvn spring-boot:run
```

2) Open browser to: http://localhost:8080
- Frontend demo: http://localhost:8080/index.html
- H2 console: http://localhost:8080/h2-console (JDBC URL: `jdbc:h2:mem:vibi`)

Notes:
- The backend is configured to use H2 in-memory DB for quick testing. To use your SQL Server and stored procedures, update `src/main/resources/application.properties` with your SQL Server JDBC URL, driver and credentials, and remove the H2 schema initialization.
