---
name: git
description: Runs safe Git workflows for Java and Spring Boot repositories, including branch creation, commit messages, and pull request text. Use when the user asks to branch, commit, push, or open a pull request. Does not commit, push, or open a pull request unless the user explicitly asks.
---

# Git

Follow this skill for branches, commits, and pull requests. Read the matching reference before acting.

- Branching: [references/branching.md](references/branching.md)
- Commits: [references/commits.md](references/commits.md)
- Pull requests: [references/pull-requests.md](references/pull-requests.md)
- Permission limits: [references/permissions.md](references/permissions.md)
- Commit message worksheet: [templates/commit-message.md](templates/commit-message.md)
- Pull request worksheet: [templates/pull-request.md](templates/pull-request.md)

The shared pull request template at `.claude/templates/pull-request.md` must stay identical to `templates/pull-request.md`.

## Authority

- Inspect status and the diff at any time.
- Create a task branch when the developer asks for the work on a branch, using the repository's naming convention.
- Create a commit only when the developer explicitly asks.
- Push only when the developer explicitly asks. Pushing a feature branch still requires approval. `.claude/settings.json` asks for ordinary pushes and denies pushes to `main` and `master`, force pushes, and other destructive commands.
- Open or merge a pull request only when the developer explicitly asks.
- Do not amend, rebase, reset, clean, or force-push unless the developer explicitly asks for that exact operation and the permissions reference allows the attempt. Deny rules may block the command even then.

## Before any commit

1. Run `git status`.
2. Review the file list.
3. Inspect the full diff.
4. Confirm there are no secrets, local configuration, or unrelated files.
5. Confirm the diff belongs to the requested task.
6. Run the verification that the project already configures, when the change can be verified.
7. Fill in the commit template. Do not invent an issue number.
8. Commit only if the developer asked for the commit.

Do not stage files you did not change for this task.

## Default branch

Detect the default branch from `git symbolic-ref refs/remotes/origin/HEAD`, the hosting platform, or the branch the developer names. Do not assume `main` or `master`. Do not commit or push onto that branch.
