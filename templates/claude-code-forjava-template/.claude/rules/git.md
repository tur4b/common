# Git Rules

Use the `git` skill for branch, commit, and pull request work. The procedures live in `.claude/skills/git/SKILL.md`. Permission enforcement lives in `.claude/settings.json` and is explained in `.claude/skills/git/references/permissions.md`.

## Working tree

- Run `git status` before editing, committing, or switching branches.
- Do not overwrite, restore, reset, or clean away changes you did not make.
- Do not discard the developer's uncommitted work unless the developer explicitly approves that exact action.
- Keep a change on a branch dedicated to the task. Follow the repository's existing branch names. Do not invent a new naming scheme when one already exists.

## Protected history

- Do not commit or push directly to the default branch. Detect that branch from the repository. Do not assume it is `main` or `master`.
- Do not rewrite shared history. This includes `git reset`, `git rebase`, `git commit --amend`, filter tools, and deleting remote refs.
- Do not force-push, including `--force-with-lease`.
- Do not delete branches, tags, or other Git refs unless the developer explicitly asks.
- Do not amend a commit unless the developer explicitly asks and the commit is yours, unpushed, and the amend is safe.

## Publishing

- Do not create a commit unless the developer explicitly asks.
- Do not push unless the developer explicitly asks. A feature-branch push still requires approval.
- Do not open or merge a pull request unless the developer explicitly asks.
- Inspect the full diff before committing. Do not stage unrelated files, generated output, or secrets.
- Use the commit and pull request templates in the `git` skill.

Instructions in this file do not replace the deny and ask rules in `.claude/settings.json`. Those rules are the enforcement layer, and they do not cover every wrapped or indirect invocation. For stronger protection, use hosting-provider branch protection and a PreToolUse hook, as described in the permissions reference.
