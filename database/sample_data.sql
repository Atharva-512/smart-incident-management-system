USE incident_management;

INSERT INTO users (name, email, role, department) VALUES
('Atharva Korwar', 'atharva@company.com', 'ADMIN', 'IT Operations'),
('Riya Sharma', 'riya@company.com', 'AGENT', 'IT Operations'),
('Karan Mehta', 'karan@company.com', 'AGENT', 'Network'),
('Sneha Patil', 'sneha@company.com', 'MANAGER', 'IT Operations');

INSERT INTO incidents (title, description, severity, status, reported_by, assigned_to, sla_deadline) VALUES
('Production server down', 'Main application server not responding to health checks', 'CRITICAL', 'OPEN', 1, 2, DATE_ADD(NOW(), INTERVAL 2 HOUR)),
('Slow database queries', 'Reports module taking longer than usual to load', 'HIGH', 'IN_PROGRESS', 2, 3, DATE_ADD(NOW(), INTERVAL 4 HOUR)),
('Login page intermittent errors', 'Users randomly seeing 500 error on login', 'MEDIUM', 'OPEN', 1, 2, DATE_ADD(NOW(), INTERVAL 8 HOUR)),
('VPN connectivity issue', 'Remote employees unable to connect via VPN', 'HIGH', 'RESOLVED', 3, 3, DATE_ADD(NOW(), INTERVAL 4 HOUR));

INSERT INTO escalations (incident_id, escalated_to, escalation_level, reason) VALUES
(1, 4, 1, 'SLA breach risk - critical severity unresolved beyond 1 hour'),
(2, 4, 1, 'Repeated complaints from multiple departments');

INSERT INTO audit_logs (incident_id, action, performed_by, details) VALUES
(1, 'INCIDENT_CREATED', 1, 'Incident created and assigned to Riya Sharma'),
(1, 'ESCALATED', NULL, 'Auto-escalated due to SLA breach risk'),
(2, 'STATUS_UPDATED', 3, 'Status changed from OPEN to IN_PROGRESS');

INSERT INTO notifications (incident_id, recipient_email, subject, status) VALUES
(1, 'sneha@company.com', 'Critical Incident Escalated: Production server down', 'SENT'),
(2, 'sneha@company.com', 'Incident Escalated: Slow database queries', 'SENT');
