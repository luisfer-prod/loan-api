package com.bank.loan_api.dto;

import com.bank.loan_api.model.LoanStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateStatusRequest(
        @NotNull LoanStatus status
){}
