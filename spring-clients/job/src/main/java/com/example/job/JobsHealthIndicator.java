package com.example.job;

import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

/**
 * HealthIndicator personnalisé : vérifie que la table des offres est lisible.
 * Il apparaît sous le nom "jobs" dans /actuator/health
 * (le suffixe "HealthIndicator" du nom de la classe est retiré).
 */
@Component
public class JobsHealthIndicator implements HealthIndicator {

    private final JobRepository repository;

    public JobsHealthIndicator(JobRepository repository) {
        this.repository = repository;
    }

    @Override
    public Health health() {
        try {
            long count = repository.count();
            return Health.up().withDetail("offres", count).build();
        } catch (Exception e) {
            return Health.down().withDetail("error", e.getMessage()).build();
        }
    }
}
