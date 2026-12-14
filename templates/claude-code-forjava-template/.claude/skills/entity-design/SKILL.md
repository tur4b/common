---
name: entity-design
description: Designs domain and persistence entities for a Java or Spring Boot codebase. Use when adding an entity, aggregate, value object, JPA mapping, or table design. Inspects the existing model and persistence technology before proposing a design.
---

# Entity Design

Design a new entity so it fits the model that is already in the repository. Do not introduce JPA, a new identifier strategy, auditing, soft delete, or optimistic locking because this skill includes them.

## Inspect first

1. Find the persistence technology: JPA/Hibernate, JDBC, jOOQ, MyBatis, MongoDB, or another store. If there is no persistence stack, design the domain type only and say that mapping is undecided.
2. Read neighboring entities, repositories, and migrations. Record package names, identifier type, naming of tables and columns, and whether the project uses records, Lombok, or hand-written accessors.
3. Read the Java and Spring Boot versions from the build file. Do not use APIs the configured JDK does not support.
4. If the project uses JPA, read [references/jpa-guidelines.md](references/jpa-guidelines.md) and use [templates/jpa-entity.java.template](templates/jpa-entity.java.template) only as an illustration. Copy the style of the existing entities when they conflict with the template.
5. Read [references/entity-guidelines.md](references/entity-guidelines.md) for the design rules.

## Design

1. Copy [templates/entity-design.md](templates/entity-design.md) and fill it in before writing code for a non-trivial entity.
2. Define the business responsibility, identity, invariants, and relationships. Stop at the aggregate or entity boundary the use case needs.
3. Add a value object only when a concept has its own validation or is shared. Do not wrap a single string by default.
4. Map to the database only after the domain fields are clear. Follow the project's existing mapping style.
5. State equality from a stable business key or from a persistent identifier, using the rule in the guidelines. Do not use Lombok `@Data` on a JPA entity.
6. Add an index, a foreign key, or a lock only when the access path or concurrency scenario requires it.

## Do not add by default

Auditing, soft delete, `@Version`, cascade delete, bidirectional associations, and eager collections. Add one of these only when the use case or the existing model requires it.

## Output

- The completed entity-design specification when the entity is new or non-trivial.
- Code that matches existing packages and naming.
- A short note of identity strategy, relationship fetch, and any index or migration the design needs.
- For a legacy model, an incremental change. Do not rewrite neighboring entities to match the new type.
