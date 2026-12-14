---
name: logging
description: Implements, adjusts, and reviews logging in Java and Spring Boot projects. Use when adding logs, changing log levels, introducing MDC or correlation ids, or reviewing logs for sensitive data. Uses the logging stack already in the project.
---

# Logging

Read [references/logging-guidelines.md](references/logging-guidelines.md) before adding or changing logs. The examples live in that file.

## Inspect first

1. Find the logging API and implementation already in use: SLF4J with Logback, Log4j2, or another backend. Use that API.
2. Read `logback-spring.xml`, `logback.xml`, `log4j2.xml`, or the configuration the build actually loads. Note profile-specific configuration.
3. Find how exceptions are logged today, and whether MDC, a trace id, or a correlation id is already set.
4. If OpenTelemetry or another tracer is already configured, keep its trace and span identifiers in the log context. Do not add OpenTelemetry, a JSON encoder, or a tracing library because this skill mentions them.

## Rules that always apply

- Log a fact once, at the layer that handles the failure or the business outcome. Do not log the same exception in a catch block and again in a global handler.
- Use parameterized messages (`logger.info("Saved order {}", orderId)`). Do not concatenate arguments into the message.
- Choose the level from the guidelines: TRACE, DEBUG, INFO, WARN, or ERROR.
- Do not log passwords, access tokens, refresh tokens, session ids, secrets, private keys, or personal data that the operation does not need for diagnosis.
- Do not log a request or response body by default. Log an identifier and an outcome.
- Do not log a stack trace at INFO or WARN for an expected business rejection. Log a stack trace once, at ERROR, for an unexpected failure.
- Keep operational logs and audit records separate when the project already has an audit trail. Do not turn the application log into the audit log.

## When changing configuration

- Change levels per package or profile. Do not set the root logger to DEBUG in a shared configuration.
- Preserve the log format the project already uses. Add a field, such as a correlation id, only when the project already has a place to put it or the developer asked for that field.
- After a configuration change, state which file changed and which profile it affects. Do not claim a log line appears unless you observed it.
