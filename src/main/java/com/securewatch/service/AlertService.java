package com.securewatch.service;

import com.securewatch.model.Alert;
import com.securewatch.repository.AlertRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AlertService {

    @Autowired
    private AlertRepository alertRepository;

    public void createAlert(String type, String severity, String ip, String description) {

        Alert alert = new Alert();

        alert.setType(type);
        alert.setSeverity(severity);
        alert.setSourceIp(ip);
        alert.setDescription(description);
        alert.setTimestamp(LocalDateTime.now());

        alertRepository.save(alert);
    }

    public List<Alert> getAllAlerts() {
        return alertRepository.findAll();
    }

    public List<Alert> getAlertsBySeverity(String severity) {
        return alertRepository.findBySeverity(severity);
    }
}