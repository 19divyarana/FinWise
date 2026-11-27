package com.finwise.server.service;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.finwise.server.dto.CalendarDay;
import com.finwise.server.dto.ExpenseRequest;
import com.finwise.server.dto.ExpenseResponse;
import com.finwise.server.entity.Expense;
import com.finwise.server.entity.User;
import com.finwise.server.repository.ExpenseRepository;
import com.finwise.server.repository.UserRepository;

@Service
public class ExpenseService {

    private final ExpenseRepository expenses;
    private final UserRepository users;

    public ExpenseService(ExpenseRepository expenses, UserRepository users) {
        this.expenses = expenses;
        this.users = users;
    }

    private User currentUser(String email) {
        return users.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "User not found"));
    }

    private ExpenseResponse toResponse(Expense e) {
        return new ExpenseResponse(e.getId(), e.getAmount(), e.getCategory(),
                e.getCategory().isWant(), e.getDate(), e.getNote());
    }

    private List<Expense> forMonth(User user, String month) {
        YearMonth ym;
        try {
            ym = YearMonth.parse(month);            // e.g. "2026-11"
        } catch (Exception ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "month must look like 2026-11");
        }
        return expenses.findByUserAndDateBetweenOrderByDateDesc(user, ym.atDay(1), ym.atEndOfMonth());
    }

    public ExpenseResponse add(String email, ExpenseRequest r) {
        Expense e = new Expense();
        e.setUser(currentUser(email));
        e.setAmount(r.amount());
        e.setCategory(r.category());
        e.setDate(r.date());
        e.setNote(r.note());
        return toResponse(expenses.save(e));
    }

    public List<ExpenseResponse> list(String email, String month) {
        return forMonth(currentUser(email), month).stream().map(this::toResponse).toList();
    }

    public List<CalendarDay> calendar(String email, String month) {
        Map<LocalDate, List<Expense>> byDay = forMonth(currentUser(email), month).stream()
                .collect(Collectors.groupingBy(Expense::getDate));

        return byDay.entrySet().stream()
                .map(entry -> {
                    List<Expense> day = entry.getValue();
                    double total = day.stream().mapToDouble(Expense::getAmount).sum();
                    Expense biggest = day.stream()
                            .max(Comparator.comparingDouble(Expense::getAmount)).get();
                    return new CalendarDay(entry.getKey(), total, biggest.getCategory(), day.size());
                })
                .sorted(Comparator.comparing(CalendarDay::date))
                .toList();
    }

    public void delete(String email, Long id) {
        Expense e = expenses.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Expense not found"));
        if (!e.getUser().getEmail().equals(email)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Not your expense");
        }
        expenses.delete(e);
    }
}