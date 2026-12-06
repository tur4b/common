# Entity Design: [EntityName]

## Business purpose

[What business concept this entity represents, and why it exists.]

## Responsibilities

- [Rule or behavior this type owns.]

## Identity strategy

- Kind: [generated / natural / composite / client-supplied]
- Java type: [type already used in this project]
- Assigned by: [database / application / caller]
- Why this strategy matches the existing model:

## Attributes

| Name | Type | Required | Constraints | Notes |
| --- | --- | --- | --- | --- |
| [name] | [type] | [yes/no] | [length, range, uniqueness, format] | [business meaning] |

## Relationships

| Related type | Cardinality | Navigable from | Owner | Fetch | Cascade | Why it exists |
| --- | --- | --- | --- | --- | --- | --- |
| [type] | [many-to-one / one-to-many / none] | [this type / other / id only] | [side] | [lazy / eager / not mapped] | [none / persist / remove] | [reason] |

Use "id only" when a foreign key is enough and the related entity should not be loaded.

## Lifecycle

- States: [none / list]
- Created when: [event]
- Changed when: [event]
- Removed when: [event]
- Soft delete or audit: [not used / existing project mechanism / required because ...]

## Validation rules

- [Invariant, and where it is enforced.]

## Persistence

- Store: [JPA table / JDBC / document collection / not persisted]
- Table or collection name: [name, following existing naming]
- Migration: [none / new migration in the existing tool]
- Transaction boundary: [service method that owns the unit of work]

## Indexes and constraints

| Name | Columns | Unique | Serves which access path |
| --- | --- | --- | --- |
| [name] | [columns] | [yes/no] | [query or invariant] |

## Security

- Sensitive attributes: [none / list]
- Who may create or change this entity: [existing authorization rule]
- Data that must not appear in logs or API responses: [list]

## Design decisions

- [Decision, and why a simpler alternative was not enough.]

## Out of scope

- [Behavior deliberately not included.]
