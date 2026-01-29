package com.bank.loan_api.service;

import com.bank.loan_api.dto.CreateLoanRequest;
import com.bank.loan_api.exception.InvalidStatusTransitionException;
import com.bank.loan_api.exception.NotFoundException;
import com.bank.loan_api.model.*;
import com.bank.loan_api.repository.LoanRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.*;

@Service
public class LoanService {

    private final LoanRepository repository = new LoanRepository();

    public LoanRequest create(CreateLoanRequest request) {
        LoanRequest loan = LoanRequest.builder()
                .id(UUID.randomUUID())
                .applicantName(request.getApplicantName())
                .amount(request.getAmount())
                .currency(request.getCurrency())
                .documentId(request.getDocumentId())
                .createdAt(Instant.now())
                .status(LoanStatus.PENDING)
                .build();

        return repository.save(loan);
    }

    public List<LoanRequest> findAll() {
        return repository.findAll();
    }

    public LoanRequest findById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Loan request not found: " + id));
    }

    public LoanRequest updateStatus(UUID id, LoanStatus newStatus) {
        LoanRequest loan = findById(id);
        LoanStatus current = loan.getStatus();

        if (!isAllowed(current, newStatus)) {
            throw new InvalidStatusTransitionException(
                    "Invalid transition: " + current + " -> " + newStatus
            );
        }

        loan.setStatus(newStatus);
        return repository.save(loan);
    }

    private boolean isAllowed(LoanStatus from, LoanStatus to) {
        return (from == LoanStatus.PENDING && (to == LoanStatus.APPROVED || to == LoanStatus.REJECTED))
                || (from == LoanStatus.APPROVED && to == LoanStatus.CANCELED);
    }
}

