package com.bank.loan_api.repository;

import com.bank.loan_api.model.LoanRequest;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class LoanRepository {

    private final Map<UUID, LoanRequest> storage = new ConcurrentHashMap<>();

    public LoanRequest save(LoanRequest loan){
        storage.put(loan.getId(), loan);
        return loan;
    }

    public Optional<LoanRequest> findById(UUID id) {
        return Optional.ofNullable(storage.get(id));
    }

    public List<LoanRequest> findAll() {
        return new ArrayList<>(storage.values());
    }
}
