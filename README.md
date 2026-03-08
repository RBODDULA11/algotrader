# algo-trader

Spring Boot 3.x application that integrates with Zerodha Kite Connect API to fetch OHLC (Open, High, Low, Close) market quotes.

## Requirements

- Java 17+
- Maven 3.8+
- Zerodha Kite Connect API key and access token

## Configuration

Set the following properties in `src/main/resources/application.properties` (or via environment variables / external config):

- `zerodha.api.key`
- `zerodha.access.token`
- `zerodha.base.url` (defaults to `https://api.kite.trade`)

## Running the application

```bash
mvn spring-boot:run
```

The REST endpoint will be available at:

- `GET http://localhost:8080/api/v1/quotes?instrument=NSE:RELIANCE`

