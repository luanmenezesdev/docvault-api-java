package com.docvault.api.health;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.docvault.api.config.AppProperties;

@RestController
public class HealthController {

    private final AppProperties appProperties;

    @Value("${spring.application.name}")
    private String serviceName;

    public HealthController(AppProperties appProperties) {
        this.appProperties = appProperties;
    }

    @GetMapping("/health")
    public HealthResponse health() {
        return new HealthResponse(
                "ok",
                serviceName,
                appProperties.environment()
        );
    }
}
