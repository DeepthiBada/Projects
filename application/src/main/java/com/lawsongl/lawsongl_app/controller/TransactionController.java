
package com.lawsongl.lawsongl_app.controller;

import com.lawsongl.lawsongl_app.model.Transaction;
import com.lawsongl.lawsongl_app.service.TransactionService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    public record TransactionRequest(
            @NotBlank String accountNumber,
            @NotNull @DecimalMin("0.01") BigDecimal amount,
            @NotBlank String description
    ) {}

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Transaction createTransaction(
            @Valid @RequestBody TransactionRequest request) {

        return transactionService.createTransaction(
                request.accountNumber(),
                request.amount(),
                request.description()
        );
    }

    @GetMapping
    public List<Transaction> getAllTransactions() {
        return transactionService.getAllTransactions();
    }

    @GetMapping("/{id}")
    public Transaction getTransactionById(@PathVariable Long id) {
        Transaction transaction =
                transactionService.getTransactionById(id);

        if (transaction == null) {
            throw new org.springframework.web.server.ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Transaction not found");
        }

        return transaction;
    }
}
