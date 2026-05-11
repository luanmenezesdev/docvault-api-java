package com.docvault.api.health;

public record HealthResponse(
        String status,
        String service,
        String environment
) {
}