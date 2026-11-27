package com.finwise.server.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import com.finwise.server.dto.CalendarDay;
import com.finwise.server.dto.ExpenseRequest;
import com.finwise.server.dto.ExpenseResponse;
import com.finwise.server.service.ExpenseService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    private final ExpenseService service;

    public ExpenseController(ExpenseService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ExpenseResponse add(Authentication auth, @Valid @RequestBody ExpenseRequest r) {
        return service.add(auth.getName(), r);
    }

    @GetMapping
    public List<ExpenseResponse> list(Authentication auth, @RequestParam String month) {
        return service.list(auth.getName(), month);
    }

    @GetMapping("/calendar")
    public List<CalendarDay> calendar(Authentication auth, @RequestParam String month) {
        return service.calendar(auth.getName(), month);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(Authentication auth, @PathVariable Long id) {
        service.delete(auth.getName(), id);
    }
}