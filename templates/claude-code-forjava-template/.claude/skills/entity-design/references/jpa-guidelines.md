# JPA and Hibernate Guidelines

Apply this file only after confirming that the project uses JPA or Hibernate. Match `javax.persistence` or `jakarta.persistence` to the imports already in the codebase. Match identifier, naming, and Lombok usage to existing entities. The template in `templates/jpa-entity.java.template` is an illustration, not a default to copy.

## Type and table

- Put `@Entity` on the persistence type. Set `@Table(name = "...")` when the project's naming strategy would not produce the required table name.
- Keep one entity type for one table unless the project already uses inheritance mapping. Do not introduce a new inheritance strategy for a single subtype.

## Identifier

- Use the `@Id` style already present: `IDENTITY`, `SEQUENCE`, `UUID`, or an assigned id.
- Do not switch an existing table to another generation strategy.
- Use `@EmbeddedId` or `@IdClass` only when the table already has a composite key or the business key is composite and the project maps composite keys this way.

## Columns

- Use `@Column` when nullability, length, precision, uniqueness, or the column name must differ from the defaults.
- Map booleans, enums, and time types the way neighboring entities do. Do not add `@Enumerated(EnumType.STRING)` or a different time type on one entity when the module uses another convention.
- Keep `@Lob` and large strings out of an entity unless the use case stores that content.

## Associations

Use an association annotation only when the object graph is required:

| Annotation | Use when |
| --- | --- |
| `@ManyToOne` | Many children each reference one parent, and the child side owns the foreign key |
| `@OneToMany` | The parent side needs the collection in memory |
| `@OneToOne` | The relationship is truly one-to-one and is queried that way |
| `@ManyToMany` | The business relationship is many-to-many and a join entity is not a better fit |

- Default a single-valued association to lazy. Default a collection to lazy. Use eager only for a small association that every use of the entity needs.
- Put `@JoinColumn` on the owning side. Use `mappedBy` on the inverse side.
- Keep both sides consistent in a helper method when the association is bidirectional. Do not create a bidirectional association when only one side is used.
- Cascade `PERSIST` or `REMOVE` only for children whose lifecycle is bound to the parent. Do not cascade from a child to a shared parent.
- Use `orphanRemoval` only when removing a child from the collection must delete the row.

## Fetching and queries

- Do not fix an N+1 query by marking a collection eager. Use a fetch join or an entity graph on the query that needs the association.
- Paginate a query that can return many rows. A fetch join plus pagination needs a review so the database is not asked to paginate a multiplied row set incorrectly.
- Avoid `open-in-view` as a way to load associations during view rendering when the project has disabled it. Load the data inside the transaction.

## Equality

- Do not use Lombok `@Data` or `@EqualsAndHashCode` on an entity. They include lazy fields and a generated id in a way that breaks sets and loads extra state.
- Prefer a stable business key when the entity has one.
- When using the generated id, do not implement `hashCode` from an id that changes from null to a value while the instance sits in a `HashSet`. A constant `hashCode` or a business key avoids that defect. Document the choice in the entity specification.

## Locking, auditing, and lifecycle

- Add `@Version` when lost updates are a realistic conflict for this entity. Do not add it to every table by default.
- Use the project's auditing annotations, such as Spring Data `@CreatedDate`, only when auditing is already enabled or the developer requested it.
- Use lifecycle callbacks (`@PrePersist`, `@PreUpdate`) for a persistence concern. Do not hide business rules there when a domain method can express them.

## Serialization and presentation

- Do not return an entity from a controller. Map to the response type the API module uses.
- Exclude lazy associations from any serializer configuration so a response does not trigger unexpected queries or lazy-initialization failures.
