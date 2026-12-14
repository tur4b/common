# Git Permission Safeguards

`.claude/settings.json` is a Claude Code permissions file. Deny rules are evaluated before ask rules, and ask rules before allow rules. A matching deny rule blocks the command even if an allow rule also matches. This file does not grant a broad `Bash(git *)` or `PowerShell(git *)` allow rule.

The same command patterns are registered for the `Bash` tool and the `PowerShell` tool. On Windows, `git.exe` is listed as well, because a rule for `git` does not match `git.exe`.

## Denied commands

These patterns are denied:

- `git reset` and `git rebase`, including `git pull --rebase`.
- `git clean`.
- `git branch -D`, `git branch -d`, and `git branch --delete`.
- `git push` to `main` or `master`, including the refspecs `refs/heads/main`, `refs/heads/master`, `HEAD:main`, `HEAD:master`, `HEAD:refs/heads/main`, and `HEAD:refs/heads/master`, with or without an explicit remote.
- Pushes whose destination ref ends in `:main`, `:master`, `:refs/heads/main`, or `:refs/heads/master`.
- Force pushes (`--force`, `--force-with-lease`, `-f`, `-uf`, `-fu`), mirror pushes, and `--delete` pushes.
- Destructive checkout and switch forms: path checkout (`--`), `--force` / `-f`, `--ours`, `--theirs`, and `git switch --discard-changes`.
- `git restore`.
- `git update-ref -d` and `git update-ref --delete`.
- `git commit --amend`.
- `git filter-branch` and `git filter-repo`.
- `git stash drop` and `git stash clear`.
- `git tag -d` and `git tag --delete`.

## Commands that require approval

These patterns use ask rules, including when a looser permission mode would otherwise run them:

- `git commit`, except `--amend`, which is denied.
- `git merge`, `git cherry-pick`, `git revert`, and `git pull`.
- `git push` that is not matched by a deny rule. A normal feature-branch push still prompts.

There is no allow rule for these commands. Approval is required each time.

## Secret files

Read rules deny `.env`, `.env.*`, `secrets/**`, `credentials.json`, and common key material (`.pem`, `.p12`, `.pfx`, `.jks`, `.keystore`, `id_rsa`). A Read deny also blocks Edit and Write on those paths in Claude Code. This is not a full list of every secret. Application YAML, property files, and CI variables can still contain secrets; do not print them.

## What the patterns do not cover

Claude Code matches the command text after it splits compound commands and strips a small set of wrappers. A deny rule is not a security boundary around Git itself. These forms are not covered by the patterns above:

- `git -C <dir> ...` and `git -c <key>=<value> ...`, because the option appears before the subcommand.
- A bare `git push` or `git push origin HEAD` whose upstream or `HEAD` is `main`, because the command text does not contain `main`.
- A refspec such as `+main`, `feature:refs/heads/main` written in a form that does not end with the denied suffixes, or a default branch that is not named `main` or `master`.
- `git.exe` invoked from the Bash tool, and `git` invoked through `cmd /c`, `bash -c`, or another interpreter.
- Combined short options that are not listed, such as a newly invented flag cluster.
- Destructive commands run by a GUI, a hook, or a script whose text does not start with `git`.

Do not claim this file makes destructive Git operations impossible.

## Stronger controls

When the repository needs enforcement outside Claude Code:

- Protect the default branch in the Git host: disallow direct pushes and force pushes, and require a pull request.
- Add a PreToolUse hook if the team needs to inspect the full command text, including forms the patterns miss. A hook cannot override a deny rule; it can reject additional commands.
- Keep production deploy credentials and database administration rights off the development account used by the agent.

Claude must still refuse to delete user changes, force-push, overwrite uncommitted work, change remote repository settings, merge into a protected branch, deploy to production, or run a destructive production database operation, even when a permission prompt appears.
