# Trading Demo

_Kleines Lernprojekt zum Einstieg in Java, Spring Boot, Docker, Postgres, Kafka und Swagger/OpenAPI._

- **Version:** `0.0.1-SNAPSHOT`
- **Generiert am:** `2025-11-13 22:20:38`

---

## 🚀 Architektur

- **Spring Boot 3.3 (Java 21)**
- **REST API** → `/api/trades`
- **Swagger/OpenAPI UI** → `/swagger-ui/index.html`
- **Postgres** als persistente Datenbank
- **Kafka** für Events
- **Tests**
    - JUnit 5 + Mockito (Unit Tests)
    - Testcontainers (Integrationstests mit echter Postgres)

---

## 🧰 Voraussetzungen

Folgende Tools sollten installiert sein:

- JDK 21
- Maven
- Docker + Docker Compose
- IntelliJ IDEA
- Optional: DBeaver, Bruno, pgAdmin

Docker sollte funktionieren:

```bash
docker ps
```

---

## 🐳 1. Infrastruktur starten (Postgres + Kafka)

```bash
cd ~/dev/docker-env/
docker compose up -d
```

Container prüfen:

```bash
docker ps
```

Nach Neustart:

```bash
docker compose up -d
```

---

## 🧑‍💻 2. Projekt in IntelliJ öffnen

1. IntelliJ starten
2. **File → Open…**
3. Projektordner auswählen
4. Maven wird automatisch geladen
5. Bei Bedarf → Maven Reload

---

## ▶ 3. Spring Boot Anwendung starten

### IntelliJ

- Datei: `TradingDemoApplication.java`
- Run ▶

### Terminal

```bash
mvn spring-boot:run
```

App läuft auf:

```
http://localhost:8080
```

---

## 🌐 4. API verwenden

### Trade anlegen

```bash
curl -X POST http://localhost:8080/api/trades   -H "Content-Type: application/json"   -d '{"isin":"DE0001234567","quantity":100.5,"price":99.95}'
```

### Alle Trades abrufen

```bash
curl http://localhost:8080/api/trades
```

### Nach ISIN

```bash
curl "http://localhost:8080/api/trades?isin=DE0001234567"
```

### Nach ID

```bash
curl http://localhost:8080/api/trades/1
```

---

## 📘 5. Swagger / OpenAPI Dokumentation

Springdoc-Version (wichtig wegen Spring-Boot-Kompatibilität):

```
springdoc-openapi-starter-webmvc-ui:2.6.0
```

### Swagger UI

```
http://localhost:8080/swagger-ui/index.html
```

### OpenAPI JSON

```
http://localhost:8080/v3/api-docs
```

---

## 🧪 6. Tests ausführen

### Terminal

```bash
mvn test
```

### IntelliJ

- Rechtsklick auf `src/test/java`
- **Run Tests**

Testcontainers benötigt Docker!

---

## 🐛 7. Häufige Fehler

### „Could not find a valid Docker environment“

- Docker läuft nicht
- Benutzer nicht in docker-Gruppe:
  ```bash
  sudo usermod -aG docker $USER
  newgrp docker
  ```

### Swagger-Fehler (NoClassDefFoundError)

Spring Boot 3.3.x benötigt **springdoc 2.6.0**  
→ Nicht 2.7.x oder 2.8.x verwenden!

---

## 📂 8. Projektstruktur

```text
src/main/java/...        → Application Code
src/main/resources        → Config (application.yml)
src/test/java/...         → Tests
docker-compose.yml        → Postgres + Kafka
docs/README.template.md   → Vorlage für README
README.md                 → generiert
```

---

## 🧪 9. Nützliche Tools

- Bruno → API testen
- DBeaver / pgAdmin → Postgres ansehen
- LazyDocker / Portainer → Docker verwalten  