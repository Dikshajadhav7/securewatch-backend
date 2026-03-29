package com.securewatch.service;

import com.securewatch.model.Log;
import com.securewatch.repository.BlockedIPRepository;
import com.securewatch.repository.LogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class LogService {
    @Autowired
    private DetectionService detectionService;
    @Autowired
    private BlockedIPRepository blockedIPRepository;
    @Autowired
    private LogRepository logRepository;
    @Autowired
    private com.securewatch.websocket.WebSocketService webSocketService;
    public Log saveLog(Log log) {
        System.out.println("Incoming log from IP: " + log.getIpAddress());

        if(blockedIPRepository.findByIpAddress(log.getIpAddress()).isPresent()) {
            throw new RuntimeException("IP BLOCKED: " + log.getIpAddress());
        }

        log.setTimestamp(LocalDateTime.now());

        Log savedLog = logRepository.save(log);

        System.out.println("Log saved with ID: " + savedLog.getId());

        detectionService.analyzeLog(savedLog);

        webSocketService.sendLog(savedLog);

        return savedLog;
    }

    public List<Log> getAllLogs() {
        return logRepository.findAll();
    }
}