# Entity Guidelines

Use these guidelines after the skill has identified the persistence technology and the existing model. Prefer the project's naming and packaging when they differ from an example here.

## Responsibility and boundaries

- An entity represents one business concept with a stable identity and rules that must stay true.
- Keep invariants inside the entity or the domain service that already owns them. Do not leave multi-field rules only in a controller.
- An aggregate, when the project uses DDD, is the consistency boundary. Reference another aggregate by identity. Do not connect every associated type as an object graph by default.
- If the project does not use DDD, do not introduce aggregate types, repositories-per-aggregate, or domain events for a single entity.

## Identity

- Choose the identity the business uses to recognize the thing: a generated key, a natural key, or a composite key already used by the project.
- Do not change the identifier strategy of an existing table.
- A generated identifier is assigned by the database or the application, not by callers of the public API, unless the existing API accepts client-supplied ids.

## Attributes and invariants

- Store a fact the business needs. Do not add a column for a speculative future requirement.
- Mark each attribute required or optional, and record the constraint: length, range, uniqueness, or format.
- Use a precise type. Money is a decimal with a known scale, not a binary floating-point type. Time is an instant or a local date matching the project's existing time types.
- Validate invariants in the constructor or factory the project uses, so an instance cannot be built in an invalid state.

## Relationships

- Model a relationship when the use case navigates it. A foreign-key identifier is enough when the caller does not need the related object.
- Prefer one direction of navigation. Add the reverse side only when a query or invariant needs it.
- Do not cascade persistence across an aggregate boundary.

## Value objects and immutability

- Use a value object when equality is by value and the concept has validation, such as an email or a money amount, and the JDK or project style supports that type.
- Keep value objects immutable.
- Entities that are persisted may expose controlled mutation methods. Do not leave setters public for every field when the project uses behavior methods.

## Lifecycle

- Name the states the business recognizes. Represent a state with the type the project already uses, such as an enum.
- Do not add a soft-delete flag, an archive table, or a history table unless the requirement or the existing schema includes it.

## Persistence and performance

- Separate the domain model from the API model. Do not serialize a persistence entity as an HTTP response.
- Map only fields that are stored. Do not make a derived value a column unless it is a deliberate, maintained cache.
- Index the columns used by the expected queries and uniqueness rules. Say which query the index serves.
- Avoid a mapping that loads a large collection by default.

## Equality and hashing

- Base equality on a stable business key when one exists.
- If equality uses a generated persistence id, objects without an id are not equal, and `hashCode` must not change once the object is in a hash-based collection. The JPA guidelines describe the practical options.
- Include `equals` and `hashCode` together. Exclude secrets and large lazy associations from both, and from `toString`.

## Security

- Do not put credentials or tokens on an entity that is logged or returned from an API.
- Restrict which roles can change sensitive attributes. Record that rule in the entity specification when the project has authorization.
