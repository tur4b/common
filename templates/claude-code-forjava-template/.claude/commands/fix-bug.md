---
description: Investigate one reported bug, fix the root cause with a small change, and verify it when the project can be executed.
disable-model-invocation: true
argument-hint: "[bug description]"
---

Fix one bug. Use `.claude/templates/bug-report.md` to record the investigation when the report is not already clear.

1. Restate the expected behavior, the actual behavior, and how to reproduce it. Read the code that owns that behavior.
2. Identify the root cause from the code and any logs or tests the developer provided. Do not guess a cause and move on.
3. Explain the proposed fix in a few sentences before editing.
4. Implement the smallest change that removes the cause. Do not refactor unrelated code and do not hide the symptom.
5. Follow the tests policy in `.claude/rules/00-general.md`. Update an existing test when the project has tests for this behavior. Add a test when the developer asks. Do not add a test framework otherwise.
6. Verify with the project's existing build, using `/verify` or the narrowest relevant test. If verification cannot run, say why.
7. Summarize the cause, the change, the files touched, and the verification result.
