package com.prog.distribuida.authors.rest;

import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.health.HealthCheck;
import org.eclipse.microprofile.health.HealthCheckResponse;
import org.eclipse.microprofile.health.Liveness;

@Liveness
@ApplicationScoped
public class CustomLivenessCheck implements HealthCheck {
    @Override
    public HealthCheckResponse call() {
        boolean appStatus = true;

        if (appStatus) {
            return HealthCheckResponse.up("Servicio esencial activo");
        } else {
            return HealthCheckResponse.down("Servicio esencial inactivo");
        }
    }
}