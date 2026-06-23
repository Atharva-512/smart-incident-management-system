package com.incidentmgmt.service;

import com.incidentmgmt.model.Incident;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class NotificationService {

    private static final Logger logger = LoggerFactory.getLogger(NotificationService.class);

    private final JavaMailSender mailSender;

    @Value("${spring.mail.username:noreply@incidentmgmt.com}")
    private String fromAddress;

    public NotificationService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendIncidentCreatedNotification(Incident incident, String recipientEmail) {
        String subject = "New Incident Reported: " + incident.getTitle();
        String body = String.format(
                "A new incident has been reported.%n%nTitle: %s%nSeverity: %s%nStatus: %s%nSLA Deadline: %s",
                incident.getTitle(), incident.getSeverity(), incident.getStatus(), incident.getSlaDeadline());
        sendEmail(recipientEmail, subject, body);
    }

    public void sendEscalationNotification(Incident incident, String recipientEmail, String reason) {
        String subject = "Incident Escalated: " + incident.getTitle();
        String body = String.format(
                "Incident has been escalated.%n%nTitle: %s%nSeverity: %s%nReason: %s",
                incident.getTitle(), incident.getSeverity(), reason);
        sendEmail(recipientEmail, subject, body);
    }

    private void sendEmail(String to, String subject, String body) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromAddress);
            message.setTo(to);
            message.setSubject(subject);
            message.setText(body);
            mailSender.send(message);
            logger.info("Notification sent to {} | subject={}", to, subject);
        } catch (Exception e) {
            logger.error("Failed to send notification to {}: {}", to, e.getMessage());
        }
    }
}
