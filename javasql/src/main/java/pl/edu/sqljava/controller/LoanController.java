package pl.edu.sqljava.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.edu.sqljava.models.Loan;
import pl.edu.sqljava.repository.LoanRepository;
import pl.edu.sqljava.repository.BookRepository;
import pl.edu.sqljava.repository.ReaderRepository;

import java.net.URI;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/loans")
public class LoanController {
    private final LoanRepository repo;
    private final ReaderRepository readerRepo;
    private final BookRepository bookRepo;

    public LoanController(LoanRepository repo, ReaderRepository readerRepo, BookRepository bookRepo) {
        this.repo = repo;
        this.readerRepo = readerRepo;
        this.bookRepo = bookRepo;
    }

    @GetMapping
    public List<Loan> all() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Loan> get(@PathVariable int id) {
        Loan l = repo.findById(id);
        return l == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(l);
    }

    // Loan a book: expects JSON with id, idCzytelnika, idKsiazki, optional dataWypozyczenia
    @PostMapping
    public ResponseEntity<?> create(@RequestBody Loan l) {
        // basic validation: reader and book must exist
        if (readerRepo.findById(l.getIdCzytelnika()) == null) {
            return ResponseEntity.badRequest().body("Reader not found");
        }
        if (bookRepo.findById(l.getIdKsiazki()) == null) {
            return ResponseEntity.badRequest().body("Book not found");
        }
        if (l.getDataWypozyczenia() == null) {
            l.setDataWypozyczenia(Date.valueOf(LocalDate.now()));
        }
        repo.insert(l);
        return ResponseEntity.created(URI.create("/api/loans/" + l.getId())).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable int id) {
        boolean ok = repo.deleteById(id);
        return ok ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
