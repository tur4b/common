# Logging Guidelines

Use the framework the project already depends on. Prefer SLF4J as the API when the project uses it.

## Levels

| Level | Use for | Do not use for |
| --- | --- | --- |
| TRACE | Very detailed diagnostic steps that are too noisy for normal debugging | Anything enabled in a shared environment by default |
| DEBUG | Diagnostic detail a developer needs while investigating one flow, such as a branch taken or an external call started | Successful requests in production, payloads, secrets |
| INFO | A business or lifecycle outcome an operator needs: application started, job finished, order accepted | Method entry and exit, expected validation failures |
| WARN | A recoverable problem that needs attention: a retry, a fallback, a deprecated path still in use | An expected "not found" result, a stack trace for a bug you are about to rethrow as ERROR |
| ERROR | An unexpected failure that aborted the operation | A business rule rejection such as "insufficient funds" when the project treats that as a normal result |

## Messages

```java
private static final Logger log = LoggerFactory.getLogger(OrderService.class);

public void accept(OrderId orderId) {
    log.info("Accepting order {}", orderId);
    log.debug("Loaded pricing context for order {}", orderId);
}

public void onPaymentFailure(OrderId orderId, PaymentException exception) {
    log.error("Payment failed for order {}", orderId, exception);
}
```

- Put the exception last in the SLF4J call so the stack trace is recorded. Do not put `exception.getMessage()` in the message and drop the exception.
- Include a stable business identifier. Do not include the full object when `toString` may contain personal data or lazy associations.

## What not to log

Do not log:

- Passwords, API keys, access tokens, refresh tokens, session identifiers, or private keys.
- Authorization headers, cookies, or connection strings.
- Full card numbers, national identifiers, or other personal data unless an approved audit record requires a masked value.
- Request and response bodies of authenticated or third-party calls.

Log an id and a result instead:

```java
log.info("Upstream order lookup finished for order {} with status {}", orderId, statusCode);
```

## One failure, one error log

```java
try {
    paymentClient.charge(order);
} catch (PaymentException exception) {
    throw new OrderProcessingException("Unable to charge order " + orderId, exception);
}
```

Log the failure in the handler that converts it to an API response or a job result, not in every intermediate catch. If this catch block both handles the failure and does not rethrow it, log it here and do not log it again.

## Structured fields

When the existing encoder already writes structured logs, include the fields it supports:

- Timestamp, level, and logger name.
- Service or application name, and environment, when the configuration already sets them.
- Trace id and span id when the tracer or MDC already provides them.
- A correlation or request id when a filter already puts it in MDC.
- The business id relevant to the event.

Do not switch the project to JSON logging unless the developer asks for that format or the deployment already requires it.

## Correlation and tracing

If a servlet filter, WebFlux filter, or messaging interceptor already copies a request id into MDC, use that key. Do not invent a second header.

```java
log.info("Processed request {}", MDC.get("requestId"));
```

When OpenTelemetry is on the classpath and the logging configuration already injects `traceId` and `spanId`, leave that configuration in place and propagate the same context on outbound calls. Do not add the OpenTelemetry dependency as part of a logging change.

## Spring Boot configuration

- SLF4J is the API. Logback is the usual Spring Boot backend until the build replaces it.
- Prefer `logback-spring.xml` when the project uses Spring profiles inside logging configuration. Use the file that already exists.
- Set noisier levels in the local profile, not in the base file that production loads.

```xml
<springProfile name="local">
    <logger name="com.example.orders" level="DEBUG"/>
</springProfile>
```

- A property such as `logging.level.com.example.orders=INFO` is appropriate when the project configures logging through `application.yml`. Follow the file the project already uses.

## MDC

Put a value in MDC at the boundary and remove it when the request finishes, including on failure:

```java
MDC.put("requestId", requestId);
try {
    chain.doFilter(request, response);
} finally {
    MDC.remove("requestId");
}
```

Use the project's existing filter if one is present. Do not add a second filter that writes a different key.

## HTTP clients

For `RestClient`, `RestTemplate`, or `WebClient`, log the operation name, target host or logical service, and the status code. Do not attach an interceptor that prints headers or bodies unless the developer is actively debugging and the project already has a safe interceptor. Disable that detail before the change is finished.

## Audit events

If the project writes audit events to a separate store or logger name, record who did what to which resource there. Do not duplicate the audit payload in the operational error log.
