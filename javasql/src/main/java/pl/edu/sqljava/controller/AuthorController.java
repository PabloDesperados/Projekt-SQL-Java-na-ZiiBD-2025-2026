package pl.edu.sqljava.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.edu.sqljava.models.Author;
import pl.edu.sqljava.repository.AuthorRepository;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {
    private final AuthorRepository repo;

    public AuthorController(AuthorRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Author> all() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Author> get(@PathVariable int id) {
        Author a = repo.findById(id);
        return a == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(a);
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Author a) {
        repo.insert(a);
        return ResponseEntity.created(URI.create("/api/authors/" + a.getId())).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable int id) {
        boolean ok = repo.deleteById(id);
        return ok ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
