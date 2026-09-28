# Security Baseline

## Demo

- Spring Security
- RBAC
- Fine-grained permission catalogue
- Organization field on business entities
- Audit event model
- BCrypt demo passwords

## Production hardening

Before production:

- SSO / enterprise identity integration
- MFA
- privileged access management
- secrets vault
- encryption at rest
- TLS everywhere
- network segmentation
- immutable/WORM audit storage where required
- vulnerability scanning
- SAST/DAST
- penetration testing
- backup and restore testing
- disaster recovery
- RPO/RTO confirmation
- security monitoring
- least privilege
- segregation of duties
- customer-approved deployment topology

Never use the demo password or H2 file database in production.

## Demo identity boundary

The bundled identity store is intentionally in-memory and exists only to make the demonstration self-contained. Production deployment must replace it with the customer's approved SSO/identity provider, MFA policy, lifecycle management and privileged-access controls.

## Tenant/company isolation

All business records carry an organization/company relationship in the domain model. Production service methods must enforce the authenticated organization context on every read/write path; UI restrictions are not a security boundary. Cross-company access must be denied at the application/service and database layers.

## Immutable audit direction

Audit events are append-oriented. Production hardening should make event records immutable through database privileges, append-only storage or an equivalent tamper-evident mechanism, with synchronized time and protected retention.
