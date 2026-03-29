package com.securewatch.controller;

import com.securewatch.service.SimulationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/simulation")
public class SimulationController {

    @Autowired
    private SimulationService simulationService;

    // BRUTE FORCE ATTACK
    @PostMapping("/brute-force")
    public String simulateBruteForce() {

        simulationService.bruteForceAttack();

        return "Brute Force Simulation Started";
    }

    // HIGH TRAFFIC ATTACK
    @PostMapping("/high-traffic")
    public String simulateHighTraffic() {

        simulationService.highTrafficAttack();

        return "High Traffic Simulation Started";
    }

    // UNAUTHORIZED ACCESS
    @PostMapping("/unauthorized-access")
    public String simulateUnauthorizedAccess() {

        simulationService.unauthorizedAccessAttack();

        return "Unauthorized Access Simulation Started";
    }
}