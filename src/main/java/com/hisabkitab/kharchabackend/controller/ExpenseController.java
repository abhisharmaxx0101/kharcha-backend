package com.hisabkitab.kharchabackend.controller;

import com.hisabkitab.kharchabackend.entity.Expense;
import com.hisabkitab.kharchabackend.repository.ExpenseRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.bind.annotation.RequestHeader;
import java.time.LocalDateTime;
import java.time.ZoneId;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")
@CrossOrigin(origins = "*")
public class ExpenseController {

    private final ExpenseRepository repository;
    @Value("${app.key}")
    private String appKey;

    public ExpenseController(ExpenseRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Expense> getAll(@RequestHeader(value = "X-App-Key", required = false) String key) {
        checkKey(key);
        return repository.findAll();
    }

    @PostMapping
    public Expense add(@RequestHeader(value = "X-App-Key", required = false) String key,
                       @RequestBody Expense expense) {
        checkKey(key);
        expense.setCreatedAt(LocalDateTime.now(ZoneId.of("Asia/Kolkata")));
        return repository.save(expense);
    }

    @DeleteMapping("/{id}")
    public void delete(@RequestHeader(value = "X-App-Key", required = false) String key,
                       @PathVariable Long id) {
        checkKey(key);
        repository.deleteById(id);
    }

    @PutMapping("/{id}")
    public Expense update(@RequestHeader(value = "X-App-Key", required = false) String key,
                          @PathVariable Long id,
                          @RequestBody Expense expense) {
        checkKey(key);
        expense.setId(id);
        repository.findById(id).ifPresent(old -> expense.setCreatedAt(old.getCreatedAt()));
        return repository.save(expense);
    }

    private void checkKey(String key) {
        if (appKey == null || appKey.isEmpty() || !appKey.equals(key)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Wrong PIN");
        }
    }
}