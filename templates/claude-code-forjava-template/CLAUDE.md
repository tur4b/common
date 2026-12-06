# Java and Spring Boot Engineering Guide

This file is the entry point for Claude Code. It applies to new applications and to existing codebases. The stack is not fixed: discover it from the repository before changing code.

Do not add Kafka, RabbitMQ, Redis, MongoDB, WebFlux, gRPC, Spring Security, Spring AI, Kubernetes, AWS, or any other technology because it is mentioned in this configuration. Use a technology only when the project already uses it or the developer explicitly requires it.

## Before changing code

1. Inspect the repository and decide whether it is empty, new, or existing.
2. Read the build file (`pom.xml`, `build.gradle`, or `build.gradle.kts`). Record the Java version, Spring Boot version, and whether the build is Maven or Gradle. Do not assume a current version.
3. Identify dependencies, integrations, package layout, naming, tests, logging, and exception handling.
4. Identify the default branch and the branch-naming convention actually used in the repository.
5. Keep an existing convention when it is reasonable. Prefer it over this template unless the convention causes a concrete security, correctness, or maintainability problem.
6. Run `git status` before editing. Do not overwrite unrelated uncommitted work.

For an existing project, do not migrate frameworks, restructure packages, or replace a working design unless the developer asks for that change. Preserve backward compatibility and change behavior in small steps. Do not overwrite existing configuration or documentation until you have read it.

## Rules

Follow the rules in `.claude/rules/`:

- `00-general.md` — engineering baseline, loaded every session
- `java.md` — Java sources
- `spring-boot.md` — Spring Boot application and configuration
- `api-design.md` — HTTP API code
- `persistence.md` — persistence and database code
- `security.md` — security baseline, loaded every session
- `git.md` — Git safety, loaded every session

Path-scoped rules load when a matching file is read or edited. Apply a rule only to technology the project actually uses.

## Skills

Use the skill for the task. Procedures and examples live in the skill files, not in this file.

| Skill | Use when |
| --- | --- |
| `entity-design` | Designing a domain or persistence entity |
| `logging` | Adding, changing, or reviewing logging |
| `code-review` | Reviewing a change without modifying it |
| `git` | Creating a branch, commit, or pull request |
| `java-code-review` | A Java-focused review of null safety, exceptions, concurrency, and performance |
| `clean-code` | A readability or refactoring request |

## Build and verification

Discover the build from the repository. Prefer a committed wrapper (`mvnw`, `mvnw.cmd`, `gradlew`, `gradlew.bat`) over a globally installed tool.

Run only checks the project already configures: compile, test, formatting, static analysis, and package. Do not add plugins or dependencies to make a check pass. Do not report a check as passed unless it was executed. If a check cannot run, say why.

Use `/verify` for a verification pass and `/test` when working with the existing test suite.

## Development workflow

1. **Understand.** Read the affected code and the patterns around it. Note constraints. Check Git status.
2. **Plan.** For a multi-file or architectural change, name the components, API and database impact, and security or performance impact. Use `.claude/templates/feature-plan.md` when a written plan helps. Skip the plan for a small, local change.
3. **Implement.** Match the existing style. Keep the diff limited to the task. Reuse existing code. Do not refactor unrelated code. Follow the tests policy in `.claude/rules/00-general.md`.
4. **Verify.** Run the applicable checks. Never invent a test, build, or command result.
5. **Report.** State what changed, why, the decisions that matter, the files touched, the verification performed, and any remaining limitation.

Do not commit, push, or open a pull request unless the developer explicitly asks.

## Security

- Do not read, print, or copy secrets from `.env`, credential files, private keys, or production configuration unless the developer explicitly authorizes that access and it is required for the task.
- Do not put real credentials in source, tests, logs, commits, or generated files.
- Validate untrusted input at the boundary that receives it.
- Return errors that are safe for clients. Keep internal details in server logs.
- `.claude/settings.json` denies a set of destructive Git commands and secret-file reads. Read `.claude/skills/git/references/permissions.md` before relying on that file. It is an enforcement layer, not absolute protection.

## Git safety

- Do not commit, push, or open a pull request unless the developer explicitly asks.
- Do not commit or push directly to the repository default branch. Detect that branch. Do not assume it is `main` or `master`.
- Do not rewrite shared history, force-push, or discard uncommitted work.
- Do not amend a commit unless the developer explicitly asks and the amend is safe.
- Use the `git` skill for branch, commit, and pull request work.

## Commands

- `/review` — code review, no edits
- `/security-review` — security review; no edits unless the developer asks
- `/test` — use the project's existing tests
- `/verify` — compile and run the checks the project already configures
- `/fix-bug` — investigate and fix one reported bug
- `/prepare-pr` — review the change and draft a pull request without publishing it
