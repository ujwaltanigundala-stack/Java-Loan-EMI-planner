package java_project;

public class Installment {

    private int month;
    private double emi;
    private double interest;
    private double principal;
    private double balance;

    public Installment(int month, double emi, double interest,
                       double principal, double balance) {
        this.month = month;
        this.emi = emi;
        this.interest = interest;
        this.principal = principal;
        this.balance = balance;
    }

    public String toString() {
        return String.format(
            "%-6d %-10.2f %-12.2f %-12.2f %-12.2f",
            month, emi, interest, principal, balance
        );
    }
}
