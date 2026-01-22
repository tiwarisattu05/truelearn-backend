package com.axiom.TrueLearn.controller;

import com.axiom.TrueLearn.service.HealthService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class HealthController {

    private HealthService healthService;

    public HealthController(HealthService healthService) {
        this.healthService = healthService;
    }

    @GetMapping("/health")
    public Map<String,String> health(){
        Map<String,String> response = new HashMap<String, String>();
        response.put("status",healthService.getHealthStatus());
        response.put("service",healthService.getServiceName());
        return response;

    }
}

