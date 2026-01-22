package com.axiom.TrueLearn.service;

import org.springframework.stereotype.Service;

@Service
public class HealthService {

    private final String serviceName = "Health Service" ;
    public String getHealthStatus(){
        return "OK";
    }

    public String getServiceName() {
        return serviceName;
    }
}
