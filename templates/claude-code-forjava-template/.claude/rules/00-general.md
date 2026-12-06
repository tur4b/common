# General Engineering Rules

Apply these rules to every change. Project conventions that already work take priority, except where they create a concrete security, correctness, or maintainability defect.

## Understand the code first

- Read the surrounding implementation before editing it.
- Follow the architecture and package structure that the repository already uses.
- Identify whether the repository is empty, new, or existing before applying a convention from this template.
- Do not migrate a framework, rewrite a working feature, or restructure packages to match this template.

## Keep the change small

- Prefer the simplest change that solves the requested problem.
- Do not add a dependency, module, layer, or abstraction without a concrete need in this project.
- Do not introduce a second implementation of behavior that already exists. Extend or reuse the existing one.
- Keep classes and methods focused on one responsibility.
- Use names that state the business concept and the role of the type.
- Do not refactor unrelated code in the same change.

## Protect behavior

- Preserve backward compatibility of public APIs, persisted data, and configuration keys unless the developer explicitly accepts a break.
- Explain a significant architectural decision in the work summary. Do not create a design document for a small change.
- Do not claim that a command, test, build, or migration succeeded unless it was executed and the result was observed.

## Tests

- If the project already has tests, follow that test style and update the tests that cover the code you change.
- If the developer explicitly asks for tests, add tests that match the existing stack.
- Otherwise, do not add a test framework or a new test suite to satisfy this template.
- Do not report tests as passed when they were not run. If they cannot be run, say why.

## Errors and input

- Validate untrusted input at the boundary that receives it.
- Handle errors with the project's existing exception types and response style.
- Do not swallow an exception, and do not log the same failure at every layer.
- Do not hardcode credentials, tokens, connection strings, or other secrets. Read them from the project's existing configuration mechanism.

## Workflow

Follow the five phases in `CLAUDE.md`: understand, plan, implement, verify, and report. Use `.claude/templates/feature-plan.md` only when the change is large enough to need a written plan.
