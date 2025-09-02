# ComplicatedJavaProject

Ein **mehrmoduliges** Java-17-Projekt mit Maven, bestehend aus:
- **core**: Gemeinsame Utilities, Graph-Algorithmen, einfache Crypto-Tools.
- **api**: Spring Boot REST-API mit H2-Datenbank & JPA (Demo-Entity `Task`).
- **cli**: Picocli-Kommandozeilen-Tool, das Core-Funktionen nutzt.
- **desktop**: JavaFX-Desktop-App (kleine Task-Liste), nutzt `core`.

## Voraussetzungen
- Java 17 (z. B. Temurin/OpenJDK)
- Maven 3.9+
- Optional: Docker (für API-Container)

## Build
```bash
mvn -version
mvn clean package
```

## Module starten
### API (Spring Boot)
```bash
cd api
mvn spring-boot:run
# Swagger UI: http://localhost:8080/swagger-ui/index.html
```

### CLI
```bash
cd cli
mvn -q -DskipTests package
java -jar target/cli-1.0.0-jar-with-dependencies.jar --help
```

### Desktop (JavaFX)
> Für JavaFX wird OpenJFX benötigt. Das Maven-Plugin lädt die Abhängigkeiten.
```bash
cd desktop
mvn javafx:run
```

## Docker (API)
```bash
cd api
mvn -DskipTests package
docker build -t complicated-java-api:latest .
docker run --rm -p 8080:8080 complicated-java-api:latest
```

## Test ausführen
```bash
mvn test
```
