package dev.sample.api.task;

import dev.sample.core.CryptoUtils;
import dev.sample.core.Graph;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.*;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final TaskRepository repo;

    public TaskController(TaskRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Task> list() {
        return repo.findAll();
    }

    @PostMapping
    public Task create(@RequestBody Task t) {
        return repo.save(t);
    }

    @GetMapping("/hash")
    public Map<String,String> hash(@RequestParam String input) {
        return Map.of("sha256", CryptoUtils.sha256(input));
    }

    @GetMapping("/path-demo")
    public List<String> pathDemo() {
        Graph g = new Graph();
        g.addEdge("A","B",1);
        g.addEdge("B","C",2);
        g.addEdge("A","C",10);
        return g.shortestPath("A","C");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        if (repo.existsById(id)) { repo.deleteById(id); return ResponseEntity.noContent().build(); }
        return ResponseEntity.notFound().build();
    }
}
