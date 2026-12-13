package org.expense_backend.service;

import org.expense_backend.entity.Expense;
import org.expense_backend.repository.ExpenseRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseService {

    private final ExpenseRepository repository;

    public ExpenseService(ExpenseRepository repository) {
        this.repository = repository;
    }

    public Expense addExpense(Expense expense) {
        return repository.save(expense);
    }

    public List<Expense> getAllExpenses() {
        return repository.findAll();
    }

    public Expense getExpenseById(Long id) throws Throwable {
        return repository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Transaction not found"));
    }

    public Expense updateExpense(Long id, Expense newExpense) throws Throwable {

        Expense oldExpense = getExpenseById(id);

        oldExpense.setTitle(newExpense.getTitle());
        oldExpense.setAmount(newExpense.getAmount());
        oldExpense.setType(newExpense.getType());
        oldExpense.setCategory(newExpense.getCategory());
        oldExpense.setPaymentMethod(newExpense.getPaymentMethod());
        oldExpense.setExpenseDate(newExpense.getExpenseDate());
        oldExpense.setDescription(newExpense.getDescription());

        return repository.save(oldExpense);
    }

    public void deleteExpense(Long id) {
        repository.deleteById(id);
    }
}