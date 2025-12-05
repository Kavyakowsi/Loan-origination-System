package com.example.los.controller;

import com.example.los.model.Applicant;
import com.example.los.repository.ApplicantRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applicants")
public class ApplicantController {

    private final ApplicantRepository repo;

    public ApplicantController(ApplicantRepository repo) { this.repo = repo; }

    @GetMapping
    public List<Applicant> list() { return repo.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Applicant> get(@PathVariable Long id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Applicant create(@RequestBody Applicant applicant) { return repo.save(applicant); }

    @PutMapping("/{id}")
    public ResponseEntity<Applicant> update(@PathVariable Long id, @RequestBody Applicant updated) {
        return repo.findById(id).map(existing -> {
            existing.setFirstName(updated.getFirstName());
            existing.setLastName(updated.getLastName());
            existing.setEmail(updated.getEmail());
            existing.setPhone(updated.getPhone());
            existing.setAnnualIncome(updated.getAnnualIncome());
            existing.setDateOfBirth(updated.getDateOfBirth());
            return ResponseEntity.ok(repo.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
