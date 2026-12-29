import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double budget;
        double total = 0;
        int choice = 0;

        System.out.println("===== EXPENSE TRACKER =====");
        System.out.print("Enter monthly budget: ");
        budget = sc.nextDouble();

        while (choice != 4) {

            System.out.println("\n1. Add Expense");
            System.out.println("2. View Total Expenses");
            System.out.println("3. Check Remaining Budget");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter expense amount: ");
                double expense = sc.nextDouble();

                if (expense > 0) {
                    total = total + expense;
                    System.out.println("Expense added successfully!");

                    if (total > budget) {
                        System.out.println("Warning: Budget exceeded!");
                    }
                } else {
                    System.out.println("Invalid amount!");
                }

            } else if (choice == 2) {
                System.out.println("Total expenses: Rs. " + total);

            } else if (choice == 3) {
                System.out.println("Remaining budget: Rs. " + (budget - total));

            } else if (choice == 4) {
                System.out.println("Thank you for using Expense Tracker!");

            } else {
                System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}
