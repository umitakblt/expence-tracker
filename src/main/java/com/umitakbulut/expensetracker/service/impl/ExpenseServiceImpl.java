package com.umitakbulut.expensetracker.service.impl;

import com.umitakbulut.expensetracker.dto.request.ExpenseRequestDTO;
import com.umitakbulut.expensetracker.dto.response.ExpenseResponseDTO;
import com.umitakbulut.expensetracker.entity.Expense;
import com.umitakbulut.expensetracker.exception.ExpenseException;
import com.umitakbulut.expensetracker.repository.ExpenseRepository;
import com.umitakbulut.expensetracker.service.ExpenseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseRepository expenseRepository;

    @Override
    public List<ExpenseResponseDTO> getAllExpenses() {
        return expenseRepository.findAll().stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ExpenseResponseDTO getExpenseByUuid(UUID uuid) {
        Expense expense = expenseRepository.findByUuid(uuid)
                .orElseThrow(() -> new ExpenseException("Expense not found with uuid: " + uuid, "NOT_FOUND"));
        return mapToResponseDTO(expense);
    }

    @Override
    public ExpenseResponseDTO createExpense(ExpenseRequestDTO requestDTO) {
        Expense expense = new Expense();
        expense.setAmount(requestDTO.getAmount());
        expense.setDescription(requestDTO.getDescription());
        expense.setDate(requestDTO.getDate());
        expense.setCategory(requestDTO.getCategory());

        Expense savedExpense = expenseRepository.save(expense);
        return mapToResponseDTO(savedExpense);
    }

    @Override
    public ExpenseResponseDTO updateExpense(UUID uuid, ExpenseRequestDTO requestDTO) {
        Expense expense = expenseRepository.findByUuid(uuid)
                .orElseThrow(() -> new ExpenseException("Expense not found with uuid: " + uuid, "NOT_FOUND"));

        expense.setAmount(requestDTO.getAmount());
        expense.setDescription(requestDTO.getDescription());
        expense.setDate(requestDTO.getDate());
        expense.setCategory(requestDTO.getCategory());

        Expense updatedExpense = expenseRepository.save(expense);
        return mapToResponseDTO(updatedExpense);
    }

    @Override
    public void deleteExpense(UUID uuid) {
        Expense expense = expenseRepository.findByUuid(uuid)
                .orElseThrow(() -> new ExpenseException("Expense not found with uuid: " + uuid, "NOT_FOUND"));
        expenseRepository.delete(expense);
    }

    private ExpenseResponseDTO mapToResponseDTO(Expense expense) {
        return ExpenseResponseDTO.builder()
                .uuid(expense.getUuid())
                .amount(expense.getAmount())
                .description(expense.getDescription())
                .date(expense.getDate())
                .category(expense.getCategory())
                .created(expense.getCreated())
                .modified(expense.getModified())
                .build();
    }
}
