package com.bank.loan_api.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CreateLoanRequest {

    @NotBlank
    private String applicantName;

    @Positive
    private BigDecimal amount;

    @NotBlank
    private String currency;

    @NotBlank
    private String documentId;

}
