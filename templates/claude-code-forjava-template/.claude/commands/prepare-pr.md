---
description: Review changes and draft a commit message and pull request description without committing, pushing, or opening the pull request.
disable-model-invocation: true
---

Prepare the current branch for a pull request. Do not commit, push, or create the pull request unless the developer explicitly asks for that step.

1. Read `.claude/skills/git/SKILL.md` and follow it.
2. Run `git status`. Record the current branch and detect the base branch. Do not assume `main`.
3. Read the diff from the base branch to the working tree.
4. Review the diff with `.claude/skills/code-review/SKILL.md` and write the review report.
5. Check the security items in `.claude/commands/security-review.md` against the same diff. Include any finding in the pull request's security section.
6. Run `.claude/commands/verify.md` when the project can be built. Record executed and skipped checks.
7. Draft a commit message with `.claude/skills/git/templates/commit-message.md` if there are uncommitted changes. Do not create the commit unless the developer asks.
8. Draft the pull request body with `.claude/templates/pull-request.md`. Remove optional sections that have nothing to say.
9. List remaining findings, skipped checks, and anything the developer must decide before publishing.

Stop after the drafts and the remaining-issues list.
