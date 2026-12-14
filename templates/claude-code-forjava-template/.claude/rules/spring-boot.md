---
paths:
  - "**/*.java"
  - "**/application*.yml"
  - "**/application*.yaml"
  - "**/application*.properties"
  - "**/pom.xml"
  - "**/build.gradle"
  - "**/build.gradle.kts"
---

# Spring Boot Rules

Confirm that the project is a Spring Boot application before applying these rules. Match the existing Spring Boot version and the starters already on the classpath. Do not add a starter because a rule mentions the feature it provides.

## Dependency injection and configuration

- Inject required collaborators through a constructor. Use setter or field injection only where the existing class already does and changing it is unsafe.
- Bind grouped configuration with `@ConfigurationProperties` (or the project's existing binding style). Do not scatter `@Value` through business code when a property group already exists.
- Keep environment-specific values in the profile or external configuration the project already uses. Do not commit secrets into `application*.yml` or `application*.properties`.
- Register a bean with the stereotype or `@Bean` method the surrounding configuration uses. Do not create a second configuration style in the same module.

## Responsibilities

- Keep controllers or inbound adapters thin: translate the request, call an application service, and translate the result.
- Put a business use case in the application or domain service that already owns that use case. Do not put business decisions in a controller, repository, or configuration class.
- Use `@Transactional` on the application boundary that defines the unit of work. Do not annotate every private method. Self-invocation does not start a new Spring transaction.
- Match the existing transaction propagation and rollback rules. Do not open a transaction in a place the project deliberately keeps non-transactional.

## Exceptions and dependencies

- Handle exceptions through the project's existing `@ControllerAdvice`, `ProblemDetail`, or handler type. Extend that mechanism instead of adding a second error format.
- Add a dependency in the build file the project uses, with the version managed by the Spring Boot BOM or the existing dependency management. Do not pin a conflicting version without a reason.
- Do not introduce WebFlux, Spring Security, Spring Data, messaging, or a database driver unless that module is already in use or the developer requested it.
