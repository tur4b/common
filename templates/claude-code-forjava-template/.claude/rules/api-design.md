---
paths:
  - "**/*Controller.java"
  - "**/*Resource.java"
  - "**/*Api.java"
  - "**/*Dto.java"
  - "**/*Request.java"
  - "**/*Response.java"
  - "**/dto/**/*.java"
  - "**/api/**/*.java"
  - "**/web/**/*.java"
  - "**/rest/**/*.java"
  - "**/*ExceptionHandler.java"
---

# API Design Rules

Apply these rules to HTTP APIs that already exist, or when the developer asks for an HTTP API. Match the project's current URL style, status codes, and error format. Do not invent a REST API for a project that does not expose one.

## Contracts

- Use resource-oriented paths and HTTP methods consistent with the existing controllers.
- Accept and return request and response types. Do not bind a persistence entity directly to a request or response body.
- Do not add a mapper layer, assembler, or DTO-to-DTO conversion when a constructor or a single mapping method is enough. Follow the mapping style already in the module.
- Validate untrusted input with the validation mechanism the project uses, such as Bean Validation on the request type. Reject invalid input before business logic runs.
- Keep a published field, path, or status code compatible. Add optional fields rather than changing the meaning of an existing field.

## Responses

- Use the status code the existing API uses for the same outcome: 200 or 201 for success, 204 when there is no body, 400 for invalid input, 401 for missing authentication, 403 for a refused authorization, 404 for a missing resource, and 409 for a conflict. Do not introduce a new status-code scheme.
<!-- - Return one error shape. Extend the existing error type or `ProblemDetail` usage instead of adding a parallel format. -->
- Document a new or changed endpoint with the documentation tool the project already uses, such as OpenAPI annotations. Do not add a documentation library that is not on the classpath.
- Add pagination or filtering only when the operation can return an unbounded collection or the developer requested it. Reuse the project's page type and query parameters.

## Boundaries

- Do not expose persistence identifiers, internal statuses, or secrets that the existing public contract hides.
- Do not log full request or response bodies. Follow `.claude/skills/logging/SKILL.md` when adding logs.
