
package com.expensetracker.service;

import com.expensetracker.entity.Transaction;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;

@Service
public class TransactionService {

    private final TransactionStorageService storage;

    public TransactionService(TransactionStorageService storage) {
        this.storage = storage;
    }

    public List<Transaction> getAllTransactions() {

        return storage.loadTransactions()
                .stream()
                .sorted(Comparator.comparing(
                        Transaction::getDate,
                        Comparator.reverseOrder()))
                .toList();
    }

    public Transaction getTransactionById(Long id) {

        return storage.loadTransactions()
                .stream()
                .filter(t -> id.equals(t.getId()))
                .findFirst()
                .orElse(null);
    }

    public void addTransaction(Transaction transaction) {

        List<Transaction> transactions =
                storage.loadTransactions();

        long nextId = transactions.stream()
                .mapToLong(Transaction::getId)
                .max()
                .orElse(0) + 1;

        transaction.setId(nextId);

        transactions.add(transaction);
        storage.saveTransactions(transactions);
    }

    public void updateTransaction(
            Long id, Transaction updatedTransaction) {

        List<Transaction> transactions =
                storage.loadTransactions();

        for (int i = 0; i < transactions.size(); i++) {

            if (transactions.get(i).getId().equals(id)) {

                updatedTransaction.setId(id);
                transactions.set(i, updatedTransaction);

                storage.saveTransactions(transactions);
                return;
            }
        }
    }

    public void deleteTransaction(Long id) {

        List<Transaction> transactions =
                storage.loadTransactions();

        transactions.removeIf(t -> t.getId().equals(id));

        storage.saveTransactions(transactions);
    }

    public BigDecimal getTotalIncome() {

        return calculateTotal("INCOME");
    }

    public BigDecimal getTotalExpense() {

        return calculateTotal("EXPENSE");
    }

    public BigDecimal getBalance() {

        return getTotalIncome().subtract(getTotalExpense());
    }

    private BigDecimal calculateTotal(String type) {

        return storage.loadTransactions()
                .stream()
                .filter(t -> t.getType().equals(type))
                .map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
