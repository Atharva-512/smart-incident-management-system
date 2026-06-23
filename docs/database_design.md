# Database Design

## Tables

### users
| Column | Type | Notes |
|---|---|---|
| user_id | BIGINT | Primary key |
| name | VARCHAR(100) | |
| email | VARCHAR(150) | Unique |
| role | VARCHAR(50) | ADMIN, MANAGER, AGENT |
| department | VARCHAR(100) | |
| created_at | TIMESTAMP | |

### incidents
| Column | Type | Notes |
|---|---|---|
| incident_id | BIGINT | Primary key |
| title | VARCHAR(255) | |
| description | TEXT | |
| severity | VARCHAR(20) | LOW, MEDIUM, HIGH, CRITICAL |
| status | VARCHAR(30) | OPEN, IN_PROGRESS, ESCALATED, RESOLVED, CLOSED |
| reported_by | BIGINT | FK -> users.user_id |
| assigned_to | BIGINT | FK -> users.user_id |
| sla_deadline | TIMESTAMP | Auto-calculated based on severity |
| created_at | TIMESTAMP | |
| updated_at | TIMESTAMP | |

### escalations
| Column | Type | Notes |
|---|---|---|
| escalation_id | BIGINT | Primary key |
| incident_id | BIGINT | FK -> incidents.incident_id |
| escalated_to | BIGINT | FK -> users.user_id |
| escalation_level | INT | |
| reason | VARCHAR(255) | |
| escalated_at | TIMESTAMP | |

### audit_logs
| Column | Type | Notes |
|---|---|---|
| log_id | BIGINT | Primary key |
| incident_id | BIGINT | FK -> incidents.incident_id |
| action | VARCHAR(100) | e.g. INCIDENT_CREATED, STATUS_UPDATED, ESCALATED |
| performed_by | BIGINT | FK -> users.user_id (nullable for system actions) |
| details | TEXT | |
| created_at | TIMESTAMP | |

### notifications
| Column | Type | Notes |
|---|---|---|
| notification_id | BIGINT | Primary key |
| incident_id | BIGINT | FK -> incidents.incident_id |
| recipient_email | VARCHAR(150) | |
| subject | VARCHAR(255) | |
| status | VARCHAR(30) | PENDING, SENT, FAILED |
| sent_at | TIMESTAMP | |

## Relationships
- One `user` can report or be assigned many `incidents`.
- One `incident` can have many `escalations` and `audit_logs`.
- One `incident` can trigger many `notifications`.

## SLA Logic
SLA deadlines are calculated automatically based on severity at incident creation time:
- CRITICAL: 2 hours
- HIGH: 4 hours
- MEDIUM: 8 hours
- LOW: 24 hours

A scheduled job checks every 15 minutes for incidents past their SLA deadline and auto-escalates them.
