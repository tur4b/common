# Code Review Checklist

Record Pass, Fail, or Not applicable for each item you evaluate. A Fail needs a file and a location in the review report. Do not mark an item Fail because it might be a problem in general.

Skip items that do not apply to the diff. A documentation-only change does not fail the persistence checks.

## Correctness

- The change does what the request describes.
- Edge cases visible in the surrounding code are handled: empty input, missing records, duplicates, and boundary values.
- Branch conditions match the existing business rules.
- Error paths leave data consistent.

## Architecture

- The change follows the module and package boundaries already in the repository.
- A new abstraction replaces duplication that is already painful, or the developer asked for it.
- No unused framework, layer, or configuration was added.
- An existing pattern was reused instead of a parallel implementation.

## Java and Spring Boot

- Language features exist in the project's JDK.
- Dependencies are constructor-injected in the style of the module.
- Transaction boundaries match the existing service style.
- Configuration uses the existing property mechanism and does not hardcode secrets.
- Exceptions use the existing types and are not swallowed.

## Security

- Authorization checks use the existing security mechanism where the operation requires them.
- Untrusted input is validated before use.
- Queries are parameterized.
- Secrets, tokens, and personal data are not logged or returned in error bodies.
- A new endpoint does not widen access relative to the neighboring endpoints.

## Persistence

- The query matches an access path that can use an index, or the review notes why a scan is acceptable.
- JPA associations needed by the use case are loaded deliberately. There is no new N+1 loop.
- Schema changes go through the existing migration tool.
- No destructive data change is included without an explicit request.
- Locking is present only where a concurrent update can lose data.

## Performance and concurrency

- Work that can be one query or one batch is not done per item without a stated reason.
- Shared mutable state is confined or safely published.
- A new cache, pool, or thread pool matches a real constraint and is bounded.

## API compatibility

- Existing request fields, response fields, and status codes keep their meaning.
- Persistence entities are not exposed as the HTTP contract.
- Pagination or filtering matches the existing API when a collection can grow.

## Logging and configuration

- New logs use the existing logger and a level from the logging skill.
- Sensitive values are absent from log statements.
- New configuration has a safe default and is documented in the file the project already uses.
- Profile-specific behavior is explicit.

## Tests

- Applicable only when the project has tests or the developer requested tests.
- The tests cover the behavior that changed, in the project's existing test style.
- A test asserts the outcome rather than only that no exception was thrown.
- If tests were not run, the report says so.

## Maintainability

- Names match the surrounding code.
- The diff does not include unrelated formatting or refactoring.
- A non-obvious decision is visible in the code or in the change summary.
