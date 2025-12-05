package com.example.los.dto;

public class LoanApplicationRequest {
    private Long applicantId;
    private Long productId;
    private Double amountRequested;
    private Integer termMonths;

    public LoanApplicationRequest() {}

    public Long getApplicantId() { return applicantId; }
    public void setApplicantId(Long applicantId) { this.applicantId = applicantId; }
    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }
    public Double getAmountRequested() { return amountRequested; }
    public void setAmountRequested(Double amountRequested) { this.amountRequested = amountRequested; }
    public Integer getTermMonths() { return termMonths; }
    public void setTermMonths(Integer termMonths) { this.termMonths = termMonths; }
}
