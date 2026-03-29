package com.securewatch.controller;

import com.securewatch.model.Log;
import com.securewatch.service.LogService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/logs")
public class LogController {

    @Autowired
    private LogService logService;

    @GetMapping
    public List<Log> getLogs() {
        return logService.getAllLogs();
    }
    @PostMapping("/ingest")
    public Log ingestLog(@RequestBody Log log) {

        System.out.println("API HIT: ingest log");

        return logService.saveLog(log);
    }
}