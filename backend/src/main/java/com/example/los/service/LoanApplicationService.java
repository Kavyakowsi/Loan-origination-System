package com.example.los.service;

import com.example.los.dto.LoanApplicationRequest;
import com.example.los.dto.LoanApplicationResponse;
import com.example.los.model.ApplicationStatus;
import com.example.los.model.Applicant;
import com.example.los.model.LoanApplication;
import com.example.los.model.LoanProduct;
import com.example.los.repository.ApplicantRepository;
import com.example.los.repository.LoanApplicationRepository;
import com.example.los.repository.LoanProductRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class LoanApplicationService {

    private final LoanApplicationRepository applicationRepository;
    private final ApplicantRepository applicantRepository;
    private final LoanProductRepository productRepository;

    public LoanApplicationService(LoanApplicationRepository applicationRepository,
                                  ApplicantRepository applicantRepository,
                                  LoanProductRepository productRepository) {
        this.applicationRepository = applicationRepository;
        this.applicantRepository = applicantRepository;
        this.productRepository = productRepository;
    }

    public LoanApplicationResponse submitApplication(LoanApplicationRequest req) {
        Optional<Applicant> a = applicantRepository.findById(req.getApplicantId());
        Optional<LoanProduct> p = productRepository.findById(req.getProductId());
        if (a.isEmpty()) throw new IllegalArgumentException("Applicant not found");
        if (p.isEmpty()) throw new IllegalArgumentException("Loan product not found");

        LoanProduct product = p.get();
        if (req.getAmountRequested() < product.getMinAmount() || req.getAmountRequested() > product.getMaxAmount()) {
            throw new IllegalArgumentException("Requested amount out of allowed range for this product");
        }

        LoanApplication app = new LoanApplication();
        app.setApplicant(a.get());
        app.setProduct(product);
        app.setAmountRequested(req.getAmountRequested());
        app.setTermMonths(req.getTermMonths());
        app.setStatus(ApplicationStatus.SUBMITTED);
        app.setCreatedAt(LocalDateTime.now());
        app.setNotes("Auto-submitted");

        LoanApplication saved = applicationRepository.save(app);
        return toResponse(saved);
    }

    public LoanApplicationResponse toResponse(LoanApplication app) {
        LoanApplicationResponse r = new LoanApplicationResponse();
        r.setId(app.getId());
        r.setApplicantId(app.getApplicant().getId());
        r.setProductId(app.getProduct().getId());
        r.setAmountRequested(app.getAmountRequested());
        r.setTermMonths(app.getTermMonths());
        r.setStatus(app.getStatus());
        r.setCreatedAt(app.getCreatedAt());
        r.setNotes(app.getNotes());
        return r;
    }

    public List<LoanApplicationResponse> listAll() {
        return applicationRepository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    public LoanApplicationResponse getById(Long id) {
        return applicationRepository.findById(id).map(this::toResponse).orElseThrow(() -> new IllegalArgumentException("Application not found"));
    }

    public LoanApplicationResponse updateStatus(Long id, ApplicationStatus status, String notes) {
        LoanApplication app = applicationRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Application not found"));
        app.setStatus(status);
        if (notes != null) app.setNotes(notes);
        applicationRepository.save(app);
        return toResponse(app);
    }

}
