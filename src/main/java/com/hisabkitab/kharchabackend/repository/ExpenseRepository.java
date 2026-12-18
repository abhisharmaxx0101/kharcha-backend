package com.hisabkitab.kharchabackend.repository;

import com.hisabkitab.kharchabackend.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
}