package com.securewatch.service;
import com.securewatch.model.Log;
import com.securewatch.repository.LogRepository;
import com.securewatch.repository.AlertRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
import com.securewatch.model.Alert;

@Service
public class DashboardService {

    @Autowired
    private LogRepository logRepository;

    @Autowired
    private AlertRepository alertRepository;

    public long getTotalRequests() {
        return logRepository.count();
    }

    public long getFailedLogins() {
        return logRepository.countByStatus("FAIL");
    }

    public long getActiveAlerts() {
        return alertRepository.count();
    }
    public List<Map<String, Object>> getTopAttackedIps() {

        List<Log> logs = logRepository.findAll();

        Map<String, Integer> ipCount = new HashMap<>();

        for (Log log : logs) {

            String ip = log.getIpAddress();

            if (ipCount.containsKey(ip)) {
                ipCount.put(ip, ipCount.get(ip) + 1);
            } else {
                ipCount.put(ip, 1);
            }
        }

        List<Map<String, Object>> result = new ArrayList<>();

        for (Map.Entry<String, Integer> entry : ipCount.entrySet()) {

            Map<String, Object> data = new HashMap<>();

            data.put("ip", entry.getKey());
            data.put("requests", entry.getValue());

            result.add(data);
        }

        return result;
    }
    public List<Map<String, Object>> getTopEndpoints() {

        List<Log> logs = logRepository.findAll();

        Map<String, Integer> endpointCount = new HashMap<>();

        for (Log log : logs) {

            String endpoint = log.getEndpoint();

            if (endpointCount.containsKey(endpoint)) {
                endpointCount.put(endpoint, endpointCount.get(endpoint) + 1);
            } else {
                endpointCount.put(endpoint, 1);
            }
        }

        List<Map<String, Object>> result = new ArrayList<>();

        for (Map.Entry<String, Integer> entry : endpointCount.entrySet()) {

            Map<String, Object> data = new HashMap<>();

            data.put("endpoint", entry.getKey());
            data.put("requests", entry.getValue());

            result.add(data);
        }

        return result;
    }
    public long getBlockedIps() {

        List<Alert> alerts = alertRepository.findAll();

        Set<String> ips = new HashSet<>();

        for (Alert alert : alerts) {
            ips.add(alert.getSourceIp());
        }

        return ips.size();
    }

    // REQUESTS OVER TIME
    public Map<String, Integer> getRequestsOverTime() {

        List<Log> logs = logRepository.findAll();

        Map<String, Integer> result = new TreeMap<>();

        for (Log log : logs) {

            if (log.getTimestamp() == null) continue;

            String hour = String.valueOf(log.getTimestamp().getHour());

            result.put(hour, result.getOrDefault(hour, 0) + 1);
        }

        return result;
    }

    // ALERTS OVER TIME
    public Map<String, Integer> getAlertsOverTime() {

        List<Alert> alerts = alertRepository.findAll();

        Map<String, Integer> result = new TreeMap<>();

        for (Alert alert : alerts) {

            if (alert.getTimestamp() == null) continue;

            String hour = String.valueOf(alert.getTimestamp().getHour());

            result.put(hour, result.getOrDefault(hour, 0) + 1);
        }

        return result;
    }

    // RECENT ALERTS
    public List<Alert> getRecentAlerts() {

        List<Alert> alerts = alertRepository.findAll();

        alerts.sort((a, b) -> b.getTimestamp().compareTo(a.getTimestamp()));

        if (alerts.size() > 10) {
            return alerts.subList(0, 10);
        }

        return alerts;
    }
}