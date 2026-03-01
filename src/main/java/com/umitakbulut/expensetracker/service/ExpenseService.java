package com.umitakbulut.expensetracker.service;

import com.umitakbulut.expensetracker.dto.request.ExpenseRequestDTO;
import com.umitakbulut.expensetracker.dto.response.ExpenseResponseDTO;

import java.util.List;
import java.util.UUID;

public interface ExpenseService {
    List<ExpenseResponseDTO> getAllExpenses();

    ExpenseResponseDTO getExpenseByUuid(UUID uuid);

    ExpenseResponseDTO createExpense(ExpenseRequestDTO requestDTO);

    ExpenseResponseDTO updateExpense(UUID uuid, ExpenseRequestDTO requestDTO);

    void deleteExpense(UUID uuid);
}
