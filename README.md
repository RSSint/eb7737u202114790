# ElectroMove Charging API

## Overview

REST API for querying charging stations and reserving station energy for charging sessions. A reservation occupies the station's single connector; the API does not start a physical charge.

The application uses Java 27, Spring Boot 4.2.0, Spring Data JPA, Gradle, and MySQL. The persistence schema is `electromove_charging_os`.

## Endpoints

| Method | Path | Result |
| --- | --- | --- |
| `POST` | `/api/v1/charging-sessions` | Creates a pending session and reserves station energy (`201 Created`) |
| `GET` | `/api/v1/charging-stations` | Lists stations with current energy and calculated availability (`200 OK`) |

The session request uses flat energy fields:

```json
{
  "stationId": 1,
  "vehiclePlate": "ABC123",
  "requestedEnergyAmount": 12.5,
  "requestedEnergyUnit": "KWH",
  "requestedAt": "2026-12-07 10:30:00"
}
```

`requestedAt` uses `yyyy-MM-dd HH:mm:ss` in the `America/Lima` time zone. Supported energy units are `KWH` and `WH`; stations do not convert between units. Error responses distinguish invalid input (`400`), a missing station (`404`), an unavailable station or concurrent update (`409`), and a unit or energy limit failure (`422`).

## Configuration and startup

Install a JDK 27 and MySQL. The default JDBC URL creates the `electromove_charging_os` schema when it does not exist and connects to `localhost:3306` as `root` with an empty password. Override the connection with `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD` environment variables.

Start the API with:

```shell
./gradlew bootRun
```

On Windows, use `gradlew.bat bootRun`. On first startup, the application seeds the four stations from the case only when the station table is empty. Generated station IDs are returned by the GET endpoint.

OpenAPI documentation is available at `/v3/api-docs`; Swagger UI is available at `/swagger-ui.html`.

## Authorship

- GitHub account: [RSSint](https://github.com/RSSint)
- Repository: [RSSint/eb7737u202114790](https://github.com/RSSint/eb7737u202114790)

