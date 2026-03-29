package com.securewatch.service;

import com.securewatch.model.Settings;
import com.securewatch.repository.SettingsRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SettingsService {

    @Autowired
    private SettingsRepository settingsRepository;

    public Settings getSettings() {

        List<Settings> settings = settingsRepository.findAll();

        if(settings.isEmpty()) {

            Settings defaultSettings = new Settings();

            defaultSettings.setMaxLoginAttempts(5);
            defaultSettings.setRequestRateLimit(100);

            defaultSettings.setBruteForceDetection(true);
            defaultSettings.setRateLimiting(true);
            defaultSettings.setUnauthorizedAccessDetection(true);
            defaultSettings.setGeoAnomalyDetection(false);

            return settingsRepository.save(defaultSettings);
        }

        return settings.get(0);
    }

    public Settings updateSettings(Settings newSettings) {

        Settings settings = getSettings();

        settings.setMaxLoginAttempts(newSettings.getMaxLoginAttempts());
        settings.setRequestRateLimit(newSettings.getRequestRateLimit());

        settings.setBruteForceDetection(newSettings.isBruteForceDetection());
        settings.setRateLimiting(newSettings.isRateLimiting());
        settings.setUnauthorizedAccessDetection(newSettings.isUnauthorizedAccessDetection());
        settings.setGeoAnomalyDetection(newSettings.isGeoAnomalyDetection());

        return settingsRepository.save(settings);
    }
}