package com.securewatch.controller;

import com.securewatch.model.Settings;
import com.securewatch.service.SettingsService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/settings")
public class SettingsController {

    @Autowired
    private SettingsService settingsService;

    @GetMapping
    public Settings getSettings() {
        return settingsService.getSettings();
    }

    @PostMapping
    public Settings updateSettings(@RequestBody Settings settings) {
        return settingsService.updateSettings(settings);
    }
}