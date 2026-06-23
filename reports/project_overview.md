# Project Overview

## Smart Incident Management & Escalation System

A backend platform for tracking IT incidents, monitoring SLA deadlines, and automating escalation notifications.

## Problem Statement
Manual incident tracking leads to missed SLAs and delayed escalations. This system automates incident logging, SLA tracking, and escalation notifications to reduce resolution time.

## Core Features
- Create, update, and track incidents with severity and status.
- Automatic SLA deadline calculation based on severity.
- Scheduled background job that checks for SLA breaches every 15 minutes and auto-escalates overdue incidents.
- Email notifications via Gmail SMTP for incident creation and escalation events.
- Audit logging for all major incident actions (creation, status changes, escalations).
- REST API for integration with frontend dashboards or automation tools like n8n.

## Architecture (Simple, Monolithic)
- **Controller layer**: REST endpoints (`IncidentController`)
- **Service layer**: Business logic (`IncidentService`, `EscalationService`, `NotificationService`, `AuditLogService`)
- **Repository layer**: Spring Data JPA (`IncidentRepository`)
- **Database**: MySQL with `users`, `incidents`, `escalations`, `audit_logs`, `notifications` tables
- **Automation**: n8n workflow triggers further escalation/notification chains via webhook

## How to Run
1. Create the database using `database/schema.sql` and load sample data with `database/sample_data.sql`.
2. Update `config/application.properties` with your MySQL and Gmail credentials.
3. Build and run: `mvn spring-boot:run`
4. Test endpoints using the sample requests in `sample_requests/`.

## Interview Talking Points
- Explain SLA-based auto-escalation logic and why severity drives deadline calculation.
- Explain the audit logging approach for operational transparency.
- Explain how Gmail API/SMTP and n8n are used for automated notifications outside the core app.
- Explain the scheduled job (`@Scheduled`) used for background SLA monitoring.
