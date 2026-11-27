package com.finwise.server.dto;
import java.time.LocalDate;
import com.finwise.server.entity.Category;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ExpenseRequest(
        @Positive double amount,
        @NotNull Category category,
        @NotNull LocalDate date,
        String note) {}