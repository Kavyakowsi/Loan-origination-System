package com.example.los.model;

import jakarta.persistence.*;

@Entity
@Table(name = "LOAN_PRODUCT")
public class LoanProduct {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(name = "min_amount")
    private Double minAmount;

    @Column(name = "max_amount")
    private Double maxAmount;

    @Column(name = "base_interest_rate")
    private Double baseInterestRate;

    public LoanProduct() {}

    // getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Double getMinAmount() { return minAmount; }
    public void setMinAmount(Double minAmount) { this.minAmount = minAmount; }
    public Double getMaxAmount() { return maxAmount; }
    public void setMaxAmount(Double maxAmount) { this.maxAmount = maxAmount; }
    public Double getBaseInterestRate() { return baseInterestRate; }
    public void setBaseInterestRate(Double baseInterestRate) { this.baseInterestRate = baseInterestRate; }
}
