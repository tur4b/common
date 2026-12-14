# Security Rules

Apply these rules to every change. Do not add Spring Security, OAuth, or another security library unless the project already uses it or the developer explicitly requests it. When a security mechanism exists, extend it instead of bypassing it.

## Secrets

- Do not read, print, copy, or commit secrets from `.env`, credential files, private keys, keystores, or production configuration unless the developer explicitly authorizes that access and the task requires it.
- Do not put a real credential in source, tests, sample configuration, logs, or generated files. Use a placeholder such as `${DATABASE_PASSWORD}` or a documented fake value.
- `.claude/settings.json` denies reads of common secret files. That deny list is not a complete inventory of every secret location. See `.claude/skills/git/references/permissions.md`.

## Access control and input

- Enforce authentication and authorization with the project's existing mechanism. Apply the check on the server for every operation that needs it, not only in a user interface.
- Grant the least privilege that the operation requires, including database accounts and cloud credentials.
- Validate untrusted input before using it in a query, file path, command, or outbound request.
- Use parameterized queries. Do not build SQL, JPQL, or shell commands by concatenating untrusted input.

## Data and errors

- Do not return stack traces, SQL, internal host names, or credentials in an API error body.
- Do not log passwords, access tokens, refresh tokens, session identifiers, private keys, or unnecessary personal data. Follow the logging skill.
- Do not disable TLS verification, CSRF protection, or security headers that the project already enables.

## Dependencies and configuration

- Add a dependency only when the change needs it. Prefer the version managed by the existing build.
- When the project has a dependency-check or image-scan step, run it as part of verification. Do not claim dependencies are free of vulnerabilities without that evidence.
- Keep security-sensitive settings in external configuration. Do not weaken a production profile to make a local run succeed.
