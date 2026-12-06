---
description: Review the current changes and write a code review report without modifying code.
disable-model-invocation: true
argument-hint: "[base-branch]"
---

Perform a code review. Do not modify files.

1. Read and follow `.claude/skills/code-review/SKILL.md`.
2. Use the base branch given as an argument when one is provided. Otherwise detect it.
3. Inspect `git status` and the diff against that base.
4. Apply `.claude/skills/code-review/references/review-checklist.md`. Mark an item failed only with evidence.
5. Write the report using `.claude/skills/code-review/templates/review-report.md`.
6. Stop after the report. Do not apply the findings unless the developer asks for a fix.
