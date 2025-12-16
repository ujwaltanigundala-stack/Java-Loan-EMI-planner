package java_project;

public class GoldLoan extends Loan {

    public GoldLoan(double principal, double annualRate, int months) {
        super(principal, annualRate, months);
    }

    @Override
    public String getLoanType() {
        return "Gold Loan";
    }
}
