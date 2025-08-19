# shop-hex-ddd-baseline-3.5.4-java21-opt3
Architecture hexagonale (Option 3): **domain** / **application-core** / **application-web** / **infrastructure**

```text
            +----------------------+
            |   application-web    |  ← REST (controllers, DTO, validation, Swagger)
            +-----------+----------+
                        |
                        v
            +-----------+----------+
            |  application-core    |  ← Use cases/services (pur)
            +-----------+----------+
                        |
                   (Ports)
                        |
            +-----------+----------+
            |    domain           |  ← Entités, VOs, Ports
            +-----------+----------+
                        |
                        v
            +-----------+----------+
            |  infrastructure     |  ← JPA adapters, H2, config, boot app
            +----------------------+
```

## Build & Run
```bash
mvn -q -DskipTests clean install
mvn -q -pl infrastructure -am spring-boot:run
# Swagger: http://localhost:8080/swagger-ui.html
```

## Tests
```bash
mvn -q test
```
