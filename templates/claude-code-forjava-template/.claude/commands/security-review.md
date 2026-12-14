---
description: Review the current changes for security issues and write a security report without modifying code.
disable-model-invocation: true
---

Perform a security review. Do not modify files unless the developer explicitly asks for a fix.

1. Read `.claude/rules/security.md` and the security section of `.claude/skills/code-review/references/review-checklist.md`.
2. Inspect `git status` and the diff. Read the surrounding authentication, authorization, validation, persistence, and configuration code that the diff affects.
3. Review only what the change and its surrounding code support. Do not report a hypothetical issue as a confirmed finding.
4. Cover these areas when they apply:
   - Authentication and authorization
   - Access control
   - Input validation
   - Injection
   - Sensitive data exposure
   - Secret management
   - Dependency security
   - API security
   - Database access
   - Logging security
   - Configuration security
5. Write the report with `.claude/templates/security-review.md`.
6. Give each finding a severity of CRITICAL, HIGH, MEDIUM, LOW, or INFO, a location, and a remediation that fits this project.
7. If there are no findings, write that no actionable security issues were identified.
