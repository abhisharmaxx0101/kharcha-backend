package com.hisabkitab.kharchabackend.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Expense {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int amount;
    private String status;

    public Expense() {
    }

    public Expense(String name, int amount, String status) {
        this.name = name;
        this.amount = amount;
        this.status = status;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public int getAmount() { return amount; }
    public String getStatus() { return status; }

    public void setName(String name) { this.name = name; }
    public void setAmount(int amount) { this.amount = amount; }
    public void setStatus(String status) { this.status = status; }
}