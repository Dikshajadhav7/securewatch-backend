package com.securewatch.controller;

import com.securewatch.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.securewatch.model.Alert;
import com.securewatch.service.DashboardService;
import java.util.HashMap;
import java.util.Map;
import java.util.*;
@RestController
@RequestMapping("/dashboard")
public class DashboardController
{

    @Autowired
    private DashboardService dashboardService;

    @GetMapping
    public Map<String, Object> getDashboardStats() {

        Map<String, Object> stats = new HashMap<>();

        stats.put("totalRequests", dashboardService.getTotalRequests());
        stats.put("failedLogins", dashboardService.getFailedLogins());
        stats.put("activeAlerts", dashboardService.getActiveAlerts());

        return stats;
    }
    @GetMapping("/top-ips")
    public List<Map<String, Object>> getTopIps() {
        return dashboardService.getTopAttackedIps();
    }

    @GetMapping("/top-endpoints")
    public List<Map<String, Object>> getTopEndpoints() {
        return dashboardService.getTopEndpoints();
    }
    @GetMapping("/blocked-ips")
    public long getBlockedIps() {
        return dashboardService.getBlockedIps();
    }

    // REQUESTS OVER TIME
    @GetMapping("/requests-over-time")
    public Map<String, Integer> getRequestsOverTime() {
        return dashboardService.getRequestsOverTime();
    }

    // ALERTS OVER TIME
    @GetMapping("/alerts-over-time")
    public Map<String, Integer> getAlertsOverTime() {
        return dashboardService.getAlertsOverTime();
    }

    // RECENT ALERTS
    @GetMapping("/recent-alerts")
    public List<Alert> getRecentAlerts() {
        return dashboardService.getRecentAlerts();
    }
}