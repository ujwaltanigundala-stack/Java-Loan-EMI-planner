package java_project;

import java.util.Scanner;

public class InstallmentService {

    public static void payMonthlyEMI(Loan loan) {

        Scanner sc = new Scanner(System.in);

        int remainingMonths = loan.months - loan.monthsPaid;

        if (remainingMonths <= 0) {
            System.out.println("Loan already completed!");
            return;
        }

        double emi = loan.calculateEMI();

        System.out.printf("Monthly EMI amount: %.2f%n", emi);
        System.out.print("Do you want to proceed with payment? (yes/no): ");
        String confirm = sc.next();

        if (confirm.equalsIgnoreCase("yes")) {

            loan.monthsPaid++;

            System.out.println("EMI payment successful!");
            System.out.println("Remaining EMIs: " + (loan.months - loan.monthsPaid));
            System.out.printf(
                "Outstanding Loan: %.2f%n",
                loan.getOutstandingBalance()
            );

        } else {
            System.out.println("EMI payment cancelled.");
        }
    }
}
