---
paths:
  - "**/*Entity.java"
  - "**/*Repository.java"
  - "**/entity/**/*.java"
  - "**/entities/**/*.java"
  - "**/domain/**/*.java"
  - "**/repository/**/*.java"
  - "**/persistence/**/*.java"
  - "**/*.sql"
  - "**/db/migration/**"
  - "**/db/changelog/**"
---

# Persistence Rules

Identify the persistence technology before changing data access. The project may use JPA, JDBC, jOOQ, MyBatis, a NoSQL driver, or no database. Follow that choice. Do not add JPA, a migration tool, or a database because this rule exists.

Use the `entity-design` skill when designing a new persistent entity.

## Transactions and queries

- Keep the transaction boundary at the application service that defines the unit of work, unless the project places it elsewhere.
- Do not call the database inside a loop when one query or batch can load the same data.
- For JPA, set fetch according to the use case. Do not map a collection as `EAGER` to hide an N+1 query. Load the association in the query that needs it.
- Select only the columns and rows the use case needs. Do not scan a full table to answer a selective request.
- Add an index for a new access path that the database will execute often. Record why the index exists. Do not add indexes speculatively.

## Schema changes

- Change schema through the migration mechanism the project already uses, such as Flyway, Liquibase, or a reviewed SQL script.
- Never apply a migration, and never run a destructive schema or data change, against a production database.
- Do not edit a migration that has already been applied in a shared environment. Add a new migration.
- Prefer a backward-compatible schema step when the application and database are deployed separately.

## Safety

- Pass query parameters through the API of the driver or ORM. Do not concatenate untrusted input into SQL, JPQL, or a native query.
- Use optimistic locking (`@Version` or the store's equivalent) when concurrent updates of the same row are a real conflict. Use pessimistic locking only for a conflict that optimistic locking cannot handle. Do not add either by default.
- Close or return connections through the pool and the framework. Do not open a connection by hand when a template, repository, or client already manages it.
