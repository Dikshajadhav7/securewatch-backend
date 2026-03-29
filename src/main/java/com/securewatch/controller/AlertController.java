package com.securewatch.controller;

import com.securewatch.model.Alert;
import com.securewatch.service.AlertService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alerts")
public class AlertController {

    @Autowired
    private AlertService alertService;

    @GetMapping
    public List<Alert> getAllAlerts() {
        return alertService.getAllAlerts();
    }

    @GetMapping("/severity/{level}")
    public List<Alert> getAlertsBySeverity(@PathVariable String level) {
        return alertService.getAlertsBySeverity(level);
    }
}