package java_project;

public class HomeLoan extends Loan {

    private static final long serialVersionUID = 1L;

    public HomeLoan(double principal, double annualRate, int months) {
        super(principal, annualRate, months);
    }

    @Override
    public String getLoanType() {
        return "Home Loan";
    }
}
