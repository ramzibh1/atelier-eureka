package com.example.candidat;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableDiscoveryClient
public class CandidatApplication {

    public static void main(String[] args) {
        SpringApplication.run(CandidatApplication.class, args);
    }

    // Quelques données de départ (base H2 en mémoire : chaque instance a ses propres données)
    @Bean
    CommandLineRunner initData(CandidatRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new Candidat("Trabelsi", "Sarra", "sarra.trabelsi@example.com"));
                repository.save(new Candidat("Gharbi", "Karim", "karim.gharbi@example.com"));
            }
        };
    }
}
