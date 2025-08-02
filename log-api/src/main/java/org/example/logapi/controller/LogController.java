package org.example.logapi.controller;

import org.example.logapi.model.LogEntry;
import org.example.logapi.repository.LogRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/logs")
public class LogController {
    private final LogRepository repo;

    public LogController(LogRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<LogEntry> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public void createLog(@RequestBody LogEntry log) {
        repo.save(log);
    }
}
