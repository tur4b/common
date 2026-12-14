---
paths:
  - "**/*.java"
---

# Java Rules

Use only language and library features available in the JDK configured by this project's build. Do not adopt a newer Java API, including records, pattern matching, or `String.isBlank()`, until the build file shows that the JDK supports it.

## Design

- Give a type one clear responsibility. Depend on abstractions where the project already does, and on concrete types where that is the local style.
- Encapsulate state. Expose behavior rather than letting callers mutate internal collections.
- Prefer immutable objects for values that do not change. When a value must change, keep that mutation inside the owning type.
- Use a record for a transparent data carrier when the project's JDK supports records and the type has no independent lifecycle. Do not convert an existing class to a record without a reason.
- Do not add a design pattern, framework, or generic base type for a single use case.

## Types and collections

- Use the narrowest collection type that expresses the contract. Return empty collections instead of null.
- Do not use raw types. Keep generic bounds as tight as the caller needs.
- Use `Optional` as a return type when absence is a normal result and the surrounding code already uses `Optional`. Do not use `Optional` for fields, parameters, or collections of values.
- Do not return null from new code when an empty collection or a clear exception matches the project style.

## Exceptions

- Throw a specific exception that matches the project's existing hierarchy.
- Preserve the cause when wrapping an exception.
- Use checked exceptions only where the project already uses them for recoverable failures.
- Do not use exceptions for ordinary control flow.

## Streams, concurrency, and resources

- Use a stream for a transformation. Use a loop when the body has side effects or is clearer as a loop.
- Do not share mutable state across threads. Use the concurrency utility the project already uses, or an immutable value.
- Close `AutoCloseable` resources with try-with-resources.
- Do not create objects, compile regular expressions, or concatenate strings in a hot loop when a reused builder, pattern, or collection is clearer and correct.

## Equality

- Implement `equals` and `hashCode` together, from immutable identity fields.
- Do not include secrets or credentials in `toString`.
