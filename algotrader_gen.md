# Project Specification: algo-trader

## Overview
A Spring Boot application using Maven that integrates with the Zerodha Kite Connect API to fetch OHLC (Open, High, Low, Close) market quotes.

## Tech Stack
- **Language:** Java 17+
- **Framework:** Spring Boot 3.x
- **Build Tool:** Maven
- **Dependencies:** 
  - `spring-boot-starter-web`
  - `lombok` (optional, for cleaner code)
  - `rest-template` or `webflux` (for API calls)

## Project Structure
- **Artifact ID:** `algo-trader`
- **Group ID:** `com.algotrader`
- **Package:** `com.algotrader.quotes`

## Features & Implementation Details

### 1. External API Integration
- **Endpoint:** `https://kite.trade`
- **Method:** GET
- **Headers Required:**
  - `X-Kite-Version: 3`
  - `Authorization: token [api_key]:[access_token]`

### 2. REST Controller
Create a controller `QuoteController` with the following endpoint:
- **Path:** `/api/v1/quotes`
- **Method:** GET
- **Query Parameter:** `instrument` (e.g., `NSE:RELIANCE` or `256265`)

### 3. Configuration
Define the following in `application.properties` or `application.yml`:
- `zerodha.api.key`
- `zerodha.access.token`
- `zerodha.base.url=https://api.kite.trade`

## Implementation Steps
1. Initialize the Spring Boot project with Maven.
2. Create a `QuoteService` to handle the HTTP logic using `RestTemplate`.
3. Implement the `QuoteController` to map the incoming request to the service.
4. Create DTO classes to map the Zerodha JSON response (specifically the `data` and `ohlc` objects).
5. Add basic error handling for invalid instruments or authentication failures.