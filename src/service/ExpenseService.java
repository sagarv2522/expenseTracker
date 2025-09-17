package service;

import model.Expense;
import repository.IExpenseRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ExpenseService {
    private final IExpenseRepository repo;

    public ExpenseService(IExpenseRepository repo) {
        this.repo = repo;
    }

    public void addExpense(double amount, String category, String desc) {
        Expense expense = new Expense(amount, category, desc, LocalDate.now());
        repo.addExpense(expense);
    }

    public List<Expense> getAllExpenses() {
        return repo.getAllExpenses();
    }

    public Map<String, Double> getCategorySummary() {
        return repo.getAllExpenses().stream()
                .collect(Collectors.groupingBy(Expense::getCategory,
                        Collectors.summingDouble(Expense::getAmount)));
    }

    public double getMonthlyTotal(int year, int month) {
        return repo.getAllExpenses().stream()
                .filter(e -> e.getDate().getYear() == year && e.getDate().getMonthValue() == month)
                .mapToDouble(Expense::getAmount)
                .sum();
    }
}
