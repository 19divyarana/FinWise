package com.finwise.server.dto;

import java.time.LocalDate;
import com.finwise.server.entity.Category;

public record ExpenseResponse(Long id, double amount, Category category,
                              boolean want, LocalDate date, String note) {}
