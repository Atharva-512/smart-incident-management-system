# API Documentation

Base URL: `http://localhost:8080/api/incidents`

## Create Incident
`POST /api/incidents`

Request Body:
```json
{
  "title": "Production server down",
  "description": "Main application server not responding",
  "severity": "CRITICAL",
  "reportedBy": 1,
  "assignedTo": 2
}
```
Response: `201 Created` with the created incident object.

## Get All Incidents
`GET /api/incidents`
Returns a list of all incidents.

## Get Incident by ID
`GET /api/incidents/{id}`
Returns a single incident or `404` if not found.

## Get Incidents by Status
`GET /api/incidents/status/{status}`
Example: `/api/incidents/status/OPEN`

## Get Incidents by Severity
`GET /api/incidents/severity/{severity}`
Example: `/api/incidents/severity/CRITICAL`

## Update Incident
`PUT /api/incidents/{id}?updatedBy=1`

Request Body:
```json
{
  "status": "IN_PROGRESS",
  "assignedTo": 3
}
```
Response: `200 OK` with the updated incident.

## Escalate Incident
`POST /api/incidents/{id}/escalate?reason=SLA breach risk`
Manually triggers escalation: updates status, logs audit entry, and sends a notification email.

## Delete Incident
`DELETE /api/incidents/{id}`
Response: `204 No Content`

## Status Codes
| Code | Meaning |
|---|---|
| 200 | Success |
| 201 | Created |
| 204 | No Content |
| 404 | Resource not found |
| 400 | Validation error |
