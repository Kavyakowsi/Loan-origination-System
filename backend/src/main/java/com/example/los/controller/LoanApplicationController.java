package com.example.los.controller;

import com.example.los.dto.LoanApplicationRequest;
import com.example.los.dto.LoanApplicationResponse;
import com.example.los.model.ApplicationStatus;
import com.example.los.service.LoanApplicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
public class LoanApplicationController {
    private final LoanApplicationService service;

    public LoanApplicationController(LoanApplicationService service) { this.service = service; }

    @PostMapping("/submit")
    public ResponseEntity<LoanApplicationResponse> submit(@RequestBody LoanApplicationRequest req) {
        try {
            LoanApplicationResponse res = service.submitApplication(req);
            return ResponseEntity.ok(res);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping
    public List<LoanApplicationResponse> list() { return service.listAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<LoanApplicationResponse> get(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(service.getById(id));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<LoanApplicationResponse> updateStatus(@PathVariable Long id,
                                                                 @RequestParam ApplicationStatus status,
                                                                 @RequestParam(required = false) String notes) {
        try {
            return ResponseEntity.ok(service.updateStatus(id, status, notes));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.notFound().build();
        }
    }
}
