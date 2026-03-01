package com.umitakbulut.expensetracker.service.impl;

import com.umitakbulut.expensetracker.dto.TransactionDTO;
import com.umitakbulut.expensetracker.dto.TransactionSummaryDTO;
import com.umitakbulut.expensetracker.exception.ExpenseException;
import com.umitakbulut.expensetracker.entity.Transaction;
import com.umitakbulut.expensetracker.entity.TransactionType;
import com.umitakbulut.expensetracker.repository.TransactionRepository;
import com.umitakbulut.expensetracker.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;

    @Override
    public TransactionDTO createTransaction(TransactionDTO dto) {
        Transaction transaction = mapToEntity(dto);
        Transaction savedTransaction = transactionRepository.save(transaction);
        return mapToDTO(savedTransaction);
    }

    @Override
    public TransactionDTO getTransactionByUuid(UUID uuid) {
        Transaction transaction = transactionRepository.findByUuid(uuid)
                .orElseThrow(() -> new ExpenseException("Transaction not found with uuid: " + uuid, "NOT_FOUND"));
        return mapToDTO(transaction);
    }

    @Override
    public List<TransactionDTO> getAllTransactions() {
        return transactionRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public TransactionDTO updateTransaction(UUID uuid, TransactionDTO dto) {
        Transaction transaction = transactionRepository.findByUuid(uuid)
                .orElseThrow(() -> new ExpenseException("Transaction not found with uuid: " + uuid, "NOT_FOUND"));

        transaction.setAmount(dto.getAmount());
        transaction.setDescription(dto.getDescription());
        transaction.setType(dto.getType());
        transaction.setCategory(dto.getCategory());
        transaction.setDate(dto.getDate());

        Transaction updatedTransaction = transactionRepository.save(transaction);
        return mapToDTO(updatedTransaction);
    }

    @Override
    public void deleteTransaction(UUID uuid) {
        Transaction transaction = transactionRepository.findByUuid(uuid)
                .orElseThrow(() -> new ExpenseException("Transaction not found with uuid: " + uuid, "NOT_FOUND"));
        transactionRepository.delete(transaction);
    }

    @Override
    public TransactionSummaryDTO getSummary(LocalDate startDate, LocalDate endDate) {
        List<Transaction> transactions;
        if (startDate != null && endDate != null) {
            transactions = transactionRepository.findByDateBetween(startDate, endDate);
        } else {
            transactions = transactionRepository.findAll();
        }

        BigDecimal totalIncome = transactions.stream()
                .filter(t -> t.getType() == TransactionType.INCOME)
                .map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalExpense = transactions.stream()
                .filter(t -> t.getType() == TransactionType.EXPENSE)
                .map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal netBalance = totalIncome.subtract(totalExpense);

        return new TransactionSummaryDTO(totalIncome, totalExpense, netBalance);
    }

    private Transaction mapToEntity(TransactionDTO dto) {
        Transaction transaction = new Transaction();
        transaction.setAmount(dto.getAmount());
        transaction.setDescription(dto.getDescription());
        transaction.setType(dto.getType());
        transaction.setCategory(dto.getCategory());
        transaction.setDate(dto.getDate());
        return transaction;
    }

    private TransactionDTO mapToDTO(Transaction transaction) {
        return TransactionDTO.builder()
                .uuid(transaction.getUuid())
                .amount(transaction.getAmount())
                .description(transaction.getDescription())
                .type(transaction.getType())
                .category(transaction.getCategory())
                .date(transaction.getDate())
                .build();
    }
}
