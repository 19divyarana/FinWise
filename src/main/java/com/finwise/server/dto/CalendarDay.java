package com.finwise.server.dto;

import java.time.LocalDate;
import com.finwise.server.entity.Category;

public record CalendarDay(LocalDate date, double total, Category topCategory, int count) {}
