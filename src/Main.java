import repository.ExpenseRepositoryImpl;
import service.ExpenseService;
import model.Expense;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ExpenseService service = new ExpenseService(new ExpenseRepositoryImpl());
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Expense Tracker ---");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Monthly Total");
            System.out.println("4. Category Summary");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Amount: ");
                    double amt = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Category: ");
                    String cat = sc.nextLine();
                    System.out.print("Description: ");
                    String desc = sc.nextLine();
                    service.addExpense(amt, cat, desc);
                }
                case 2 -> service.getAllExpenses().forEach(System.out::println);
                case 3 -> {
                    System.out.print("Year: ");
                    int y = sc.nextInt();
                    System.out.print("Month (1-12): ");
                    int m = sc.nextInt();
                    System.out.println("Total = " + service.getMonthlyTotal(y, m));
                }
                case 4 -> service.getCategorySummary().forEach((k, v) ->
                        System.out.println(k + " = " + v));
                case 5 -> System.exit(0);
                default -> System.out.println("Invalid!");
            }
        }
    }
}
