package com.umitakbulut.expensetracker.service;

import com.umitakbulut.expensetracker.dto.TransactionDTO;
import com.umitakbulut.expensetracker.dto.TransactionSummaryDTO;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface TransactionService {
    TransactionDTO createTransaction(TransactionDTO transactionDTO);

    TransactionDTO getTransactionByUuid(UUID uuid);

    List<TransactionDTO> getAllTransactions();

    TransactionDTO updateTransaction(UUID uuid, TransactionDTO transactionDTO);

    void deleteTransaction(UUID uuid);

    TransactionSummaryDTO getSummary(LocalDate startDate, LocalDate endDate);
}
