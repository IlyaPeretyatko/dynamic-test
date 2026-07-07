# Dynamic Test

## Версии

- JDK 8 или новее
- Maven 3.9.11
- Docker/Docker Compose

## Запуск всего проекта

Все команды выполняются из корня проекта.

1. Запустить PostgreSQL:

```powershell
docker compose -f database/docker-compose.yaml up -d
```

2. Собрать и запустить приложение:

```powershell
mvn clean package
java -jar target/dynamic-0.0.1-SNAPSHOT.jar
```

3. Открыть приложение:

- веб-интерфейс: http://localhost:8080/
- Swagger UI: http://localhost:8080/swagger-ui/index.html
