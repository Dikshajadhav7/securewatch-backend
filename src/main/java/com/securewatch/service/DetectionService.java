package com.securewatch.service;

import com.securewatch.model.BlockedIP;
import com.securewatch.model.Log;
import com.securewatch.model.Settings;
import com.securewatch.repository.BlockedIPRepository;
import com.securewatch.repository.LogRepository;
import com.securewatch.repository.SettingsRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DetectionService {

    @Autowired
    private LogRepository logRepository;

    @Autowired
    private AlertService alertService;

    @Autowired
    private SettingsRepository settingsRepository;

    @Autowired
    private BlockedIPRepository blockedIPRepository;


    public void analyzeLog(Log log) {

        Settings settings = getSettings();

        if (settings == null) return;

        // ---------------- BRUTE FORCE DETECTION ----------------

        if (settings.isBruteForceDetection()) {

            List<Log> failedLogs =
                    logRepository.findByIpAddressAndStatus(log.getIpAddress(), "FAIL");

            if (failedLogs.size() > settings.getMaxLoginAttempts()) {

                alertService.createAlert(
                        "Brute Force",
                        "HIGH",
                        log.getIpAddress(),
                        "Multiple failed login attempts detected"
                );

                // BLOCK IP
                if (blockedIPRepository.findByIpAddress(log.getIpAddress()).isEmpty()) {

                    BlockedIP blockedIP = new BlockedIP();

                    blockedIP.setIpAddress(log.getIpAddress());
                    blockedIP.setReason("Brute Force Attack");
                    blockedIP.setBlockedAt(LocalDateTime.now());

                    blockedIPRepository.save(blockedIP);
                }
            }
        }

        // ---------------- UNAUTHORIZED ACCESS DETECTION ----------------

        if (settings.isUnauthorizedAccessDetection()) {

            if (log.getEndpoint().contains("/admin") && "DENIED".equals(log.getStatus())) {

                alertService.createAlert(
                        "Unauthorized Access",
                        "HIGH",
                        log.getIpAddress(),
                        "Restricted endpoint access attempt"
                );
            }
        }

        // ---------------- RATE LIMIT DETECTION ----------------

        if (settings.isRateLimiting()) {

            List<Log> logs = logRepository.findByIpAddress(log.getIpAddress());

            if (logs.size() > settings.getRequestRateLimit()) {

                alertService.createAlert(
                        "Rate Limit Exceeded",
                        "MEDIUM",
                        log.getIpAddress(),
                        "Too many requests from IP"
                );
            }
        }
    }


    private Settings getSettings() {

        List<Settings> settings = settingsRepository.findAll();

        if (settings.isEmpty()) {
            return null;
        }

        return settings.get(0);
    }
}