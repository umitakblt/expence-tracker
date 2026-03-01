package com.umitakbulut.expensetracker.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExpenseResponseDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private UUID uuid;
    private BigDecimal amount;
    private String description;
    private LocalDate date;
    private String category;
    private LocalDateTime created;
    private LocalDateTime modified;
}
