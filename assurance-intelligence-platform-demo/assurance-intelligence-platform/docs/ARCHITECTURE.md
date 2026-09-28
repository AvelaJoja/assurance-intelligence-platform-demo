# Architecture

The platform follows:

Data -> Data Quality -> Analytics -> Risk -> Investigation -> Evidence -> Findings -> Reporting

## Core layers

- Presentation: Vaadin
- Application: Spring services
- Domain: assurance, risk, investigation and findings
- Persistence: JPA
- Database: H2 for demo, PostgreSQL for deployment
- Security: Spring Security + RBAC/permissions
- Observability: Actuator + Prometheus endpoint
- Deployment: Docker

## Production expansion

The demo intentionally keeps the runtime small. Production adapters should be added for:

- SAP/ERP
- finance
- procurement
- HR/payroll
- supplier/master data
- contracts
- operational data
- APIs
- CSV/Excel
- event streaming

For higher-scale deployments, Kafka, OpenSearch, object storage and dedicated ML services can be introduced behind interfaces.

## Explainability

Every alert contains:

- rule code
- category
- severity
- score
- title
- explanation
- timestamp
- organization
- review status

This is designed so a reviewer can understand why the system raised an exception instead of receiving an unexplained model output.
