
package com.lawsongl.lawsongl_app.service;

import com.lawsongl.lawsongl_app.model.Transaction;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TransactionService {

    private final ConcurrentHashMap<Long, Transaction> transactions =
            new ConcurrentHashMap<>();

    private final AtomicLong idGenerator = new AtomicLong(0);

    public Transaction createTransaction(
            String accountNumber,
            BigDecimal amount,
            String description) {

        Long id = idGenerator.incrementAndGet();

        Transaction transaction = new Transaction(
                id, accountNumber, amount, description);

        transactions.put(id, transaction);

        return transaction;
    }

    public List<Transaction> getAllTransactions() {
        return new ArrayList<>(transactions.values());
    }

    public Transaction getTransactionById(Long id) {
        return transactions.get(id);
    }
}
