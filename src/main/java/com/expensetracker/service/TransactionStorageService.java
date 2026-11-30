
package com.expensetracker.service;

import com.expensetracker.entity.Transaction;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;

@Service
public class TransactionStorageService {

    private final ObjectMapper objectMapper;

    private final Path filePath =
            Paths.get("data", "transactions.json");

    public TransactionStorageService(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public synchronized List<Transaction> loadTransactions() {

        try {
            Files.createDirectories(filePath.getParent());

            if (!Files.exists(filePath)) {
                Files.writeString(filePath, "[]");
            }

            return objectMapper.readValue(
                    filePath.toFile(),
                    new TypeReference<List<Transaction>>() {}
            );

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Could not read transactions file", e);
        }
    }

    public synchronized void saveTransactions(
            List<Transaction> transactions) {

        try {
            Files.createDirectories(filePath.getParent());

            objectMapper.writerWithDefaultPrettyPrinter()
                    .writeValue(filePath.toFile(), transactions);

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Could not save transactions", e);
        }
    }
}
