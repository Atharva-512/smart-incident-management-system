package com.incidentmgmt.service;

import com.incidentmgmt.model.Incident;
import com.incidentmgmt.repository.IncidentRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EscalationService {

    private static final Logger logger = LoggerFactory.getLogger(EscalationService.class);

    private final IncidentRepository incidentRepository;
    private final NotificationService notificationService;
    private final AuditLogService auditLogService;

    private static final String MANAGER_EMAIL = "sneha@company.com";

    public EscalationService(IncidentRepository incidentRepository,
                              NotificationService notificationService,
                              AuditLogService auditLogService) {
        this.incidentRepository = incidentRepository;
        this.notificationService = notificationService;
        this.auditLogService = auditLogService;
    }

    /**
     * Scheduled job that runs every 15 minutes to check for SLA breaches
     * and automatically escalate incidents that are overdue.
     */
    @Scheduled(fixedRate = 900000)
    public void checkSlaBreaches() {
        List<Incident> overdueIncidents = incidentRepository
                .findByStatusNotAndSlaDeadlineBefore("RESOLVED", LocalDateTime.now());

        for (Incident incident : overdueIncidents) {
            escalateIncident(incident, "SLA deadline breached");
        }

        logger.info("SLA check completed. {} incidents escalated.", overdueIncidents.size());
    }

    public void escalateIncident(Incident incident, String reason) {
        incident.setStatus("ESCALATED");
        incidentRepository.save(incident);

        auditLogService.logEscalation(incident.getIncidentId(), reason);
        notificationService.sendEscalationNotification(incident, MANAGER_EMAIL, reason);

        logger.warn("Incident {} escalated. Reason: {}", incident.getIncidentId(), reason);
    }
}
