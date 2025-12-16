package java_project;

import java.io.Serializable;

public abstract class Loan implements Serializable {

    private static final long serialVersionUID = 1L;

    public double principal;
    public double annualRate;
    public int months;
    public int monthsPaid = 0;

    public Loan(double principal, double annualRate, int months) {
        this.principal = principal;
        this.annualRate = annualRate;
        this.months = months;
    }

    public double calculateEMI() {
        double r = annualRate / (12 * 100);
        return (principal * r * Math.pow(1 + r, months)) /
               (Math.pow(1 + r, months) - 1);
    }

    public double getOutstandingBalance() {
        double balance = principal;
        double r = annualRate / (12 * 100);
        double emi = calculateEMI();

        for (int i = 1; i <= monthsPaid; i++) {
            double interest = balance * r;
            double principalPaid = emi - interest;
            balance -= principalPaid;
        }
        return balance < 0 ? 0 : balance;
    }

    public abstract String getLoanType();
}
