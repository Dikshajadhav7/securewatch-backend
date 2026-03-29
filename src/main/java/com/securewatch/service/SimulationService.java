package com.securewatch.service;

import com.securewatch.model.Log;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SimulationService {

    @Autowired
    private LogService logService;

    // BRUTE FORCE ATTACK
    public void bruteForceAttack() {

        for (int i = 0; i < 10; i++) {

            Log log = new Log();

            log.setUser("attacker");
            log.setIpAddress("192.168.1.200");
            log.setEndpoint("/api/login");
            log.setStatus("FAIL");

            logService.saveLog(log);
        }
    }

    // HIGH TRAFFIC
    public void highTrafficAttack() {

        for (int i = 0; i < 20; i++) {

            Log log = new Log();

            log.setUser("bot");
            log.setIpAddress("203.0.113.50");
            log.setEndpoint("/api/data/export");
            log.setStatus("SUCCESS");

            logService.saveLog(log);
        }
    }

    // UNAUTHORIZED ACCESS
    public void unauthorizedAccessAttack() {

        Log log = new Log();

        log.setUser("hacker");
        log.setIpAddress("45.33.32.156");
        log.setEndpoint("/api/admin/config");
        log.setStatus("DENIED");

        logService.saveLog(log);
    }
}