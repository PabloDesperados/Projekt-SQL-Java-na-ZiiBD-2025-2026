package main.java.pl.edu.sqljava.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.edu.sqljava.models.Reader;
import pl.edu.sqljava.repository.ReaderRepository;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/readers")
public class ReaderController {
    private final ReaderRepository repo;

    public ReaderController(ReaderRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Reader> all() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reader> get(@PathVariable int id) {
        Reader r = repo.findById(id);
        return r == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(r);
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Reader r) {
        repo.insert(r);
        return ResponseEntity.created(URI.create("/api/readers/" + r.getId())).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable int id) {
        boolean ok = repo.deleteById(id);
        return ok ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
