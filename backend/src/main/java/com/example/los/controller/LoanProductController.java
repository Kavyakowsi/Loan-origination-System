package com.example.los.controller;

import com.example.los.model.LoanProduct;
import com.example.los.repository.LoanProductRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class LoanProductController {
    private final LoanProductRepository repo;
    public LoanProductController(LoanProductRepository repo) { this.repo = repo; }

    @GetMapping
    public List<LoanProduct> list() { return repo.findAll(); }

    @PostMapping
    public LoanProduct create(@RequestBody LoanProduct p) { return repo.save(p); }

    @GetMapping("/{id}")
    public ResponseEntity<LoanProduct> get(@PathVariable Long id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
}
