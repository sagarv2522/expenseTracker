package repository;

import model.Expense;
import java.util.List;

public interface IExpenseRepository {
    void addExpense(Expense expense);
    List<Expense> getAllExpenses();
    void updateExpense(Expense expense);
    void deleteExpense(int id);
}
