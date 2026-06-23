package com.incidentmgmt.service;

import com.incidentmgmt.model.Incident;
import com.incidentmgmt.repository.IncidentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class IncidentService {

    private final IncidentRepository incidentRepository;
    private final NotificationService notificationService;
    private final AuditLogService auditLogService;
    private final EscalationService escalationService;

    public IncidentService(IncidentRepository incidentRepository,
                            NotificationService notificationService,
                            AuditLogService auditLogService,
                            EscalationService escalationService) {
        this.incidentRepository = incidentRepository;
        this.notificationService = notificationService;
        this.auditLogService = auditLogService;
        this.escalationService = escalationService;
    }

    public Incident createIncident(Incident incident, String reporterEmail) {
        if (incident.getSlaDeadline() == null) {
            incident.setSlaDeadline(calculateSlaDeadline(incident.getSeverity()));
        }
        Incident saved = incidentRepository.save(incident);

        auditLogService.logIncidentCreated(saved.getIncidentId(), saved.getReportedBy());
        notificationService.sendIncidentCreatedNotification(saved, reporterEmail);

        return saved;
    }

    public List<Incident> getAllIncidents() {
        return incidentRepository.findAll();
    }

    public Optional<Incident> getIncidentById(Long id) {
        return incidentRepository.findById(id);
    }

    public List<Incident> getIncidentsByStatus(String status) {
        return incidentRepository.findByStatus(status);
    }

    public List<Incident> getIncidentsBySeverity(String severity) {
        return incidentRepository.findBySeverity(severity);
    }

    public Incident updateIncident(Long id, Incident updates, Long updatedBy) {
        Incident existing = incidentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Incident not found: " + id));

        String oldStatus = existing.getStatus();

        if (updates.getTitle() != null) existing.setTitle(updates.getTitle());
        if (updates.getDescription() != null) existing.setDescription(updates.getDescription());
        if (updates.getSeverity() != null) existing.setSeverity(updates.getSeverity());
        if (updates.getStatus() != null) existing.setStatus(updates.getStatus());
        if (updates.getAssignedTo() != null) existing.setAssignedTo(updates.getAssignedTo());

        Incident saved = incidentRepository.save(existing);

        if (!oldStatus.equals(saved.getStatus())) {
            auditLogService.logStatusChange(saved.getIncidentId(), updatedBy, oldStatus, saved.getStatus());
        }

        return saved;
    }

    public void deleteIncident(Long id) {
        incidentRepository.deleteById(id);
    }

    public void manuallyEscalate(Long id, String reason) {
        Incident incident = incidentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Incident not found: " + id));
        escalationService.escalateIncident(incident, reason);
    }

    private LocalDateTime calculateSlaDeadline(String severity) {
        LocalDateTime now = LocalDateTime.now();
        if (severity == null) return now.plusHours(8);
        return switch (severity.toUpperCase()) {
            case "CRITICAL" -> now.plusHours(2);
            case "HIGH" -> now.plusHours(4);
            case "MEDIUM" -> now.plusHours(8);
            default -> now.plusHours(24);
        };
    }
}
