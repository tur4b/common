# Commits

Commit only when the developer explicitly asks. A request to implement a feature is not a request to commit.

## Message convention

The message answers what changed, why it changed, and how it was done.

```text
<type>(<scope>): <short summary>

<body - optional>

<footer - optional>
```

The subject is what changed. The body is why the change was necessary and how it was implemented. Use [../templates/commit-message.md](../templates/commit-message.md) as the worksheet. The link above is the template next to this reference; open that file while writing the message.

### Types

| Type | Use for |
| --- | --- |
| feat | New behavior |
| fix | A defect fix |
| docs | Documentation only |
| style | Formatting that does not change behavior |
| refactor | A restructure that does not change behavior |
| test | Adding or updating tests |
| chore | Build or process changes |
| perf | A performance improvement |

### Scope

Use the module or component the change affects, such as `users`, `orders`, `payment`, or `authentication`. Match the names the repository already uses in commits when a history exists. Omit the scope only when no single module fits, and do that rarely.

### Subject

- Aim for 50–72 characters, including the type and scope.
- State what changed in the imperative mood.
- Do not put the rationale or a file list in the subject.

### Body

Explain why the change was necessary, which problem it addresses, and how the solution works. Omit the body only when the subject is enough for a trivial change.

### Footer

Add an issue reference only when the developer or the branch name supplies one, for example `closes #1234`. Never invent an issue number.

## Checks before committing

1. `git status` shows only the files that belong to the task.
2. The diff was read, not only the file list.
3. No secrets, `.env` files, keystores, or generated build output are staged.
4. The project's relevant verification was run, or the reason it was not run is stated.
5. The message matches the convention above.

Stage specific paths. Do not use a blanket add of the whole worktree when unrelated files are present.

## Amend

Do not amend unless the developer explicitly asks. An amend is safe only when all of these are true:

- The commit was created in this session.
- The commit has not been pushed.
- The amend only includes files that belong to that commit.

If a hook rejects the commit, fix the problem and create a new commit. Do not amend a rejected commit to force it through.
