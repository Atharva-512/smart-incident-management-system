# Smart Incident Management & Escalation System

A real-time incident management platform for incident tracking, SLA monitoring, and automated escalation workflows.

## Tech Stack
Java, Spring Boot, MySQL, n8n, Gmail API

## Features
- Incident creation, tracking, and status management
- Severity-based SLA deadline calculation
- Scheduled background job for automatic SLA breach detection and escalation
- Email notifications via Gmail SMTP
- Audit logging for incident actions
- REST API ready for integration with n8n automation workflows

## Project Structure
```
backend/         - Spring Boot source (controller, service, repository, model) — see src/main/java
database/        - schema.sql and sample_data.sql
config/          - application.properties
docs/            - API and database documentation
sample_requests/ - example JSON request payloads
reports/         - project overview
screenshots/     - UI/workflow previews
```

Note: Java source files are located under `src/main/java/com/incidentmgmt/` following standard Maven structure (controller, service, repository, model packages).

## Setup
1. Create the MySQL database:
   ```bash
   mysql -u root -p < database/schema.sql
   mysql -u root -p < database/sample_data.sql
   ```
2. Configure `config/application.properties` with your DB and Gmail credentials, then copy it to `src/main/resources/application.properties`.
3. Run the app:
   ```bash
   mvn spring-boot:run
   ```
4. API available at `http://localhost:8080/api/incidents`

## API Endpoints
| Method | Endpoint | Description |
|---|---|---|
| POST | /api/incidents | Create a new incident |
| GET | /api/incidents | List all incidents |
| GET | /api/incidents/{id} | Get incident by ID |
| GET | /api/incidents/status/{status} | Filter by status |
| GET | /api/incidents/severity/{severity} | Filter by severity |
| PUT | /api/incidents/{id} | Update an incident |
| POST | /api/incidents/{id}/escalate | Manually escalate |
| DELETE | /api/incidents/{id} | Delete an incident |

Full details in `docs/api_documentation.md`.

## Database
See `docs/database_design.md` for schema and relationships.

## Automation
SLA breaches are detected via a scheduled job (`EscalationService.checkSlaBreaches`) running every 15 minutes. Escalations trigger Gmail notifications and can additionally call an n8n webhook for further workflow automation (e.g. Slack alerts, ticket creation).
