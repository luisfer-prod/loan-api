package com.bank.loan_api.controller;

import com.bank.loan_api.dto.CreateLoanRequest;
import com.bank.loan_api.model.LoanRequest;
import com.bank.loan_api.service.LoanService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.bank.loan_api.dto.UpdateStatusRequest;
import com.bank.loan_api.model.LoanStatus;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PatchMapping;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    private final LoanService service;

    public LoanController(LoanService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LoanRequest create(@Valid @RequestBody CreateLoanRequest request) {
        return service.create(request);
    }

    @GetMapping
    public List<LoanRequest> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public LoanRequest findById(@PathVariable UUID id) {
        return service.findById(id);
    }

    @PatchMapping("/{id}/status")
    public LoanRequest updateStatus(@PathVariable UUID id,
                                    @Valid @RequestBody UpdateStatusRequest request) {
        return service.updateStatus(id, request.status());
    }

}

