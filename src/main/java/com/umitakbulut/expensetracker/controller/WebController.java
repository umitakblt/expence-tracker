package com.umitakbulut.expensetracker.controller;

import com.umitakbulut.expensetracker.dto.TransactionDTO;
import com.umitakbulut.expensetracker.service.ExpenseService;
import com.umitakbulut.expensetracker.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class WebController {

    private final TransactionService transactionService;
    private final ExpenseService expenseService;

    @GetMapping("/")
    public String index(Model model) {
        List<TransactionDTO> transactions = transactionService.getAllTransactions();
        model.addAttribute("transactions", transactions);

        // Calculate summary logic for current month
        LocalDate startOfMonth = LocalDate.now().withDayOfMonth(1);
        LocalDate endOfMonth = LocalDate.now().withDayOfMonth(LocalDate.now().lengthOfMonth());

        var summary = transactionService.getSummary(startOfMonth, endOfMonth);

        model.addAttribute("summary", summary);
        model.addAttribute("currentMonth", LocalDate.now().getMonth().toString());
        model.addAttribute("currentYear", LocalDate.now().getYear());

        return "index"; // Corresponds to templates/index.html
    }
}
