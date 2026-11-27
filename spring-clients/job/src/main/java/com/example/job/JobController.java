package com.example.job;

import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    private static final Logger log = LoggerFactory.getLogger(JobController.class);

    private final JobRepository repository;
    private final String port;

    public JobController(JobRepository repository, @Value("${server.port}") String port) {
        this.repository = repository;
        this.port = port;
    }

    @GetMapping("/hello")
    public Map<String, String> hello() {
        return Map.of("service", "JOB", "message", "Hello from Job", "port", port);
    }

    @GetMapping
    public List<Job> findAll() {
        log.info("GET /api/jobs : liste demandée");
        log.debug("Lecture de toutes les offres en base (DEBUG)");
        return repository.findAll();
    }

    @PostMapping
    public Job create(@RequestBody Job job) {
        log.info("POST /api/jobs : création de l'offre {}", job.getTitre());
        return repository.save(job);
    }
}
