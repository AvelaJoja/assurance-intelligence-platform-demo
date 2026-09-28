# Assurance Intelligence Platform

Enterprise Assurance Data Analytics demo platform designed around the E3536CXMWP requirement.

## What is included

- Premium enterprise UI using Java + Vaadin
- Owner, Platform Admin, Assurance Admin, Audit Manager, Auditor, Investigator, Management, Data Engineer, Security Admin and Read Only roles
- Fine-grained permissions
- Organization/company isolation model
- Immutable-style audit event model
- Transaction data ingestion
- Data quality checks
- Deterministic assurance rules
- Explainable risk alerts
- Risk scoring
- Investigation workflow
- Evidence capture
- Findings management
- Executive dashboard
- Reporting/export
- Demo data and one-click demo seed
- PostgreSQL production container
- H2 demo mode
- Dockerfile
- Unit tests
- Tender-alignment documentation

## Demo credentials

> This credential set is for local demonstration only. Replace the identity and password layer before any production deployment.

All demo users use:

Password: `Demo123!`

| User | Role |
|---|---|
| owner@demo.local | OWNER |
| admin@demo.local | PLATFORM_ADMIN |
| assurance@demo.local | ASSURANCE_ADMIN |
| manager@demo.local | AUDIT_MANAGER |
| auditor@demo.local | AUDITOR |
| investigator@demo.local | INVESTIGATOR |
| management@demo.local | MANAGEMENT |
| data@demo.local | DATA_ENGINEER |
| security@demo.local | SECURITY_ADMIN |
| readonly@demo.local | READ_ONLY |

## Run with Java

Requirements:

- Java 21
- Maven 3.9+

```bash
mvn spring-boot:run
```

Open:

http://localhost:8080

## Run with Docker

```bash
docker compose up --build
```

Open:

http://localhost:8080

PostgreSQL is exposed on port 5432.

## Demo flow

1. Sign in as `owner@demo.local`
2. Open Dashboard
3. Open Data & Integrations
4. Load the demo transaction dataset
5. Open Analytics
6. Run all assurance rules
7. Open Risk Intelligence
8. Open a HIGH/CRITICAL alert
9. Create an investigation
10. Add evidence
11. Create a finding
12. Open Reports
13. Export the assurance summary
14. Open Audit Trail

## Important product principle

AI/ML is treated as decision support, not an autonomous audit decision maker:

Data -> Rules/Statistics/ML -> Risk score -> Explanation -> Human investigation -> Evidence -> Finding -> Management action

The demo rules are deterministic so every alert is explainable. The architecture provides an extension point for statistical and ML models.

## Production direction

For a production deployment, connect the application to:

- Eskom-approved identity provider / SSO
- PostgreSQL HA
- object storage for evidence
- OpenSearch
- Kafka or equivalent event streaming
- Prometheus/Grafana
- approved secrets management
- backup/DR
- penetration testing
- approved network/security controls

Do not connect production data to this demo without completing the customer's security and deployment requirements.
