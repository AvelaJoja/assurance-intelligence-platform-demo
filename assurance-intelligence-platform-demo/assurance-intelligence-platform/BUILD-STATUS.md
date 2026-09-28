# Build verification status

- Source generation: completed.
- Java runtime available in the execution environment: Java 21.
- Maven build: not executed because Maven is not installed in the execution environment.
- Docker build: not executed in the execution environment.

To verify locally on a development machine with Maven 3.9+:

```bash
mvn clean test
mvn spring-boot:run
```

Then open `http://localhost:8080` and use the demo credentials in `README.md`.
