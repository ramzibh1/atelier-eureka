package com.example.candidat;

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
@RequestMapping("/api/candidats")
public class CandidatController {

    private static final Logger log = LoggerFactory.getLogger(CandidatController.class);

    private final CandidatRepository repository;
    private final String port;

    public CandidatController(CandidatRepository repository, @Value("${server.port}") String port) {
        this.repository = repository;
        this.port = port;
    }

    // Permet de voir quelle instance répond (8081 ou 8091)
    @GetMapping("/hello")
    public Map<String, String> hello() {
        return Map.of("service", "CANDIDAT", "message", "Hello from Candidat", "port", port);
    }

    @GetMapping
    public List<Candidat> findAll() {
        log.info("GET /api/candidats : liste demandée");
        // Ce message n'apparaît que si le niveau du logger passe à DEBUG (via /actuator/loggers)
        log.debug("Lecture de tous les candidats en base (DEBUG)");
        return repository.findAll();
    }

    @PostMapping
    public Candidat create(@RequestBody Candidat candidat) {
        log.info("POST /api/candidats : création de {} {}", candidat.getPrenom(), candidat.getNom());
        return repository.save(candidat);
    }
}
