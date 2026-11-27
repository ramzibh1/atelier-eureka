package com.example.job;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableDiscoveryClient
public class JobApplication {

    public static void main(String[] args) {
        SpringApplication.run(JobApplication.class, args);
    }

    @Bean
    CommandLineRunner initData(JobRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new Job("Développeur Java", "TechSoft", "Tunis"));
                repository.save(new Job("Ingénieur DevOps", "CloudNet", "Sfax"));
            }
        };
    }
}
