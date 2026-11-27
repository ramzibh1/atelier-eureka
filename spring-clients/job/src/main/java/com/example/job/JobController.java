package com.example.job;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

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
        return repository.findAll();
    }

    @PostMapping
    public Job create(@RequestBody Job job) {
        return repository.save(job);
    }
}
