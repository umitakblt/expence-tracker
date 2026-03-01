package com.umitakbulut.expensetracker.controller;

import com.umitakbulut.expensetracker.dto.request.ExpenseRequestDTO;
import com.umitakbulut.expensetracker.dto.response.ExpenseResponseDTO;
import com.umitakbulut.expensetracker.service.ExpenseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/expenses")
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseService expenseService;

    @GetMapping
    public ResponseEntity<List<ExpenseResponseDTO>> getAllExpenses() {
        return ResponseEntity.ok(expenseService.getAllExpenses());
    }

    @GetMapping("/{uuid}")
    public ResponseEntity<ExpenseResponseDTO> getExpenseByUuid(@PathVariable UUID uuid) {
        return ResponseEntity.ok(expenseService.getExpenseByUuid(uuid));
    }

    @PostMapping
    public ResponseEntity<ExpenseResponseDTO> createExpense(@Valid @RequestBody ExpenseRequestDTO requestDTO) {
        return new ResponseEntity<>(expenseService.createExpense(requestDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{uuid}")
    public ResponseEntity<ExpenseResponseDTO> updateExpense(
            @PathVariable UUID uuid,
            @Valid @RequestBody ExpenseRequestDTO requestDTO) {
        return ResponseEntity.ok(expenseService.updateExpense(uuid, requestDTO));
    }

    @DeleteMapping("/{uuid}")
    public ResponseEntity<Void> deleteExpense(@PathVariable UUID uuid) {
        expenseService.deleteExpense(uuid);
        return ResponseEntity.noContent().build();
    }
}
