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

    @Bean
    CommandLineRunner initData(CandidatRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new Candidat("x1", "y1", "x1.y1@outlook.com"));
                repository.save(new Candidat("x2", "y2", "x2.y2@gmail.com"));
            }
        };
    }
}
