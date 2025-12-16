package java_project;

import java.util.Scanner;

public class PrepaymentService {

    public static void payAdvanceEMI(Loan loan) {

        Scanner sc = new Scanner(System.in);

        int remainingMonths = loan.months - loan.monthsPaid;

        if (remainingMonths <= 0) {
            System.out.println("Loan already completed!");
            return;
        }

        System.out.print("Enter number of months to pay in advance: ");
        int advanceMonths = sc.nextInt();

        if (advanceMonths > remainingMonths) {
            advanceMonths = remainingMonths;
        }

        double emi = loan.calculateEMI();
        double advanceAmount = emi * advanceMonths;

        System.out.printf(
            "You need to pay %.2f for %d months%n",
            advanceAmount, advanceMonths
        );

        System.out.print("Do you want to proceed with payment? (yes/no): ");
        String confirm = sc.next();

        if (confirm.equalsIgnoreCase("yes")) {

            loan.monthsPaid += advanceMonths;

            System.out.println("Prepayment successful!");
            System.out.println("Remaining EMIs: " + (loan.months - loan.monthsPaid));
            System.out.printf(
                "Outstanding Loan: %.2f%n",
                loan.getOutstandingBalance()
            );

        } else {
            System.out.println("Prepayment cancelled.");
        }
    }
}
