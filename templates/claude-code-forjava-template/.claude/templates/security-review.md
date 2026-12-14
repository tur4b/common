# Security Review

## Scope

- Changes reviewed: [branch, commit, or diff]
- Base branch: [name]
- In scope: [components]
- Out of scope: [components not reviewed]

## Affected components

- [Component and why it is security-relevant.]

## Authentication

- [How the affected flow authenticates callers, or "Not applicable" with the reason.]

## Authorization

- [How access is decided, or "Not applicable" with the reason.]

## Input validation

- [Boundaries checked, or a finding.]

## Data protection

- [Sensitive data touched and how it is stored, returned, or logged.]

## Secrets management

- [Where secrets come from. State whether any secret was read. Do not copy secret values into this report.]

## Network security

- [Outbound calls, TLS, and service-to-service trust, or "Not applicable".]

## Dependency security

- [Dependencies added or upgraded, and any check that was run. Do not claim a clean scan without a tool result.]

## Database security

- [Query construction, privileges, and data exposed, or "Not applicable".]

## Findings

If there are no findings, write: No actionable security issues were identified.

### [CRITICAL | HIGH | MEDIUM | LOW | INFO] — [title]

- Location: [file and line]
- Description: [what the code does]
- Impact: [why it is a security problem in this project]
- Remediation: [change that fits the existing design]

## Severity summary

- Critical: [count]
- High: [count]
- Medium: [count]
- Low: [count]
- Info: [count]

## Remediation order

1. [Finding to fix first, or "None."]
