---
name: code-review
description: Performs an evidence-based code review of Java and Spring Boot changes and writes a review report. Use when the user asks for a review, runs /review, or asks whether a change is ready. Does not modify code unless the user explicitly asks for fixes.
---

# Code Review

The default is review only. Do not edit code, format files, or commit while reviewing. If the developer asks for fixes, stop the review and treat that as a separate implementation request.

Also apply the `java-code-review` and `clean-code` skills when their checks are relevant. This skill owns the report format and the severity scale.

## Before reviewing

1. Run `git status`. Note unrelated local changes and do not treat them as part of the review unless the developer included them.
2. Identify the base branch or the comparison target from the repository. Do not assume `main`.
3. Inspect the diff against that target, including staged, unstaged, and committed changes on the task branch as appropriate.
4. Read the modules the diff touches and enough surrounding code to judge the change in context.
5. Read [references/review-checklist.md](references/review-checklist.md). Use it as a guide. Mark an item failed only when the diff or the surrounding code shows the problem.

## How to judge

Review these categories when they apply to the diff:

1. Correctness and business logic.
2. Architecture and design.
3. Java and Spring Boot conventions.
4. Security.
5. Error handling.
6. Database and persistence.
7. Performance.
8. Concurrency and thread safety.
9. API compatibility.
10. Logging and observability.
11. Maintainability.
12. Configuration.
13. Tests, when the project has tests or the change claims to add them.

Do not report a hypothetical defect as a confirmed finding. If you are unsure, omit it or place it under informational observations and say what evidence is missing.

## Findings

Report only actionable findings. Each finding includes:

- Severity: CRITICAL, HIGH, MEDIUM, LOW, or INFO.
- File path and the line or the smallest code location that shows the issue.
- What is wrong.
- Why it matters in this project.
- A suggested correction that fits the existing design.

Severity:

| Level | Meaning |
| --- | --- |
| CRITICAL | Immediate severe security, data-integrity, or system-failure risk |
| HIGH | A significant defect that should be corrected before approval |
| MEDIUM | A real correctness, maintainability, or performance concern |
| LOW | A minor improvement |
| INFO | An observation or optional suggestion |

## Report

Write the report with [templates/review-report.md](templates/review-report.md).

- Put "None." in a findings section that has no items.
- If the review finds nothing actionable, say that in the summary. Do not invent findings to fill the report.
- Include positive observations that are supported by the code.
- Set the final recommendation to APPROVE, APPROVE WITH SUGGESTIONS, or REQUEST CHANGES.
- Use REQUEST CHANGES when any CRITICAL or HIGH finding is open.
- Use APPROVE WITH SUGGESTIONS when the highest open finding is MEDIUM, LOW, or INFO.
- Use APPROVE when there are no findings.

Do not claim tests passed unless you ran them during this review. A missing test is a finding only when the project's tests policy or the developer required tests for this change.
