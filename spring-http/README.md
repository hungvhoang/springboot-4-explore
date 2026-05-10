# Spring Boot 4 HTTP Client + Resilience

Demo of the updated Spring Boot 4 HTTP Service client registration and the new
resilience annotations for retrying failed calls. It uses a typed client backed
by `RestClient` and applies `@Retryable` in the service layer.

## Focus areas
- HTTP client update: `@ImportHttpServices` with `spring.http.serviceclient.*`
- Resilience: `@EnableResilientMethods` + `@Retryable` for retries and timeout
- Thin controller + service pattern for clearer retry boundaries

## Requirements
- Java 21+
- Maven (or use the included `mvnw` wrapper)

## Configuration
The HTTP service client base URL is configured via Boot 4 properties:

```yaml
spring:
  http:
    serviceclient:
      test:
        base-url: https://httpbin.org
```

## Run
```bash
./mvnw spring-boot:run
```

## Endpoints
- `GET /` -> calls `https://httpbin.org/get`
- `GET /retry` -> calls `https://httpbin.org/status/500` with retries

## Key files
- `src/main/java/com/example/spring_http/configs/HttpClientConfig.java`
- `src/main/java/com/example/spring_http/configs/RetryConfig.java`
- `src/main/java/com/example/spring_http/clients/TestClient.java`
- `src/main/java/com/example/spring_http/services/TestService.java`
- `src/main/resources/application.yaml`

## How it works
1. `HttpClientConfig` imports a typed HTTP client with `@ImportHttpServices`
   and binds the `test` group to `spring.http.serviceclient.test.*` properties.
2. `RetryConfig` enables the resilience annotations via
   `@EnableResilientMethods`.
3. `TestService` applies `@Retryable(maxRetries = 3, delay = 500, timeout = 800)`
   to demonstrate retry + timeout behavior against httpbin endpoints.

## HTTP client update vs older approaches
Spring Boot 4 promotes the HTTP Service client API as a first-class, typed
client that is easier to configure and aligns with Boot property binding.

- `RestTemplate`: imperative, manual request building, now in maintenance
  mode. You had to wire it yourself and build URLs per call.
- `WebClient`: reactive-first and flexible, but more ceremony for simple
  sync calls, and method signatures are not interface-driven by default.
- `Feign client`: convenient interface-based client with good ecosystem support,
  but requires an extra dependency stack and separate configuration model.
- Spring Boot 4 HTTP Service client: interface-driven like `Feign`, but native to
  Spring. It integrates with `RestClient`, uses Boot properties for base URLs,
  and avoids extra third-party client layers.

In this project, `@ImportHttpServices` registers the `TestClient` interface and
binds its base URL from `spring.http.serviceclient.test.base-url`.

## Resilience in Spring Boot 4 vs earlier solutions
Spring Boot 4 adds first-class resilience annotations to reduce boilerplate and
align retry/timeouts with Spring's programming model.

- Before: many projects used `Resilience4j` or `Spring Retry` directly. They are
  still valid, but required explicit bean wiring, custom AOP setup, and often a
  separate configuration DSL.
- Now: `@EnableResilientMethods` + `@Retryable` provide a built-in, consistent
  annotation model that integrates with Boot's auto-configuration and defaults.
- Goal: simpler opt-in resilience for common use cases without external
  libraries, while still allowing advanced libraries when needed.