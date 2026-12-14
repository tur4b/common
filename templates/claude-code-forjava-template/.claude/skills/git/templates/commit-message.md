# Commit message

```text
<type>(<scope>): <short summary>

<why this change was necessary and which problem it addresses>

<how the solution was implemented>

<footer, only when an issue id is known>
```

## Rules

- Type: `feat`, `fix`, `docs`, `style`, `refactor`, `test`, `chore`, or `perf`.
- Scope: the module or component, such as `users`, `orders`, `payment`, or `authentication`.
- Subject: what changed, about 50–72 characters, imperative mood.
- Body: why the change was required and how it was done. Omit the body only for a trivial change.
- Footer: an issue reference such as `closes #1234` only when that issue is real. Do not invent an issue number.

## Examples

```text
feat(orders): accept a duplicate payment callback once

Why: the provider retried the callback and the order was charged twice.
How: store the provider event id and reject a repeat inside the existing order transaction.
```

```text
fix(authentication): reject an expired refresh token

Why: an expired token was still exchanged for an access token.
How: compare the token expiry with the clock already used by the authentication service before issuing a new access token.
```

```text
docs(api): describe the order status values
```
