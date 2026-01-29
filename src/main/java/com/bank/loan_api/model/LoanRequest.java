package com.bank.loan_api.model;

import lombok.*;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LoanRequest {

    private UUID id;
    private String applicantName;
    private BigDecimal amount;
    private String currency;
    private String documentId;
    private Instant createdAt;
    private LoanStatus status;
}
