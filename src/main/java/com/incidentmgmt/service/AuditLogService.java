package com.incidentmgmt.service;

import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class AuditLogService {

    private static final Logger logger = LoggerFactory.getLogger(AuditLogService.class);

    public void logAction(Long incidentId, String action, Long performedBy, String details) {
        // In production this would persist to the audit_logs table via a repository.
        logger.info("AUDIT | incidentId={} | action={} | performedBy={} | details={}",
                incidentId, action, performedBy, details);
    }

    public void logIncidentCreated(Long incidentId, Long createdBy) {
        logAction(incidentId, "INCIDENT_CREATED", createdBy, "New incident created");
    }

    public void logStatusChange(Long incidentId, Long updatedBy, String oldStatus, String newStatus) {
        logAction(incidentId, "STATUS_UPDATED", updatedBy,
                String.format("Status changed from %s to %s", oldStatus, newStatus));
    }

    public void logEscalation(Long incidentId, String reason) {
        logAction(incidentId, "ESCALATED", null, reason);
    }
}
