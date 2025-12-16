package java_project;

public class AgricultureLoan extends Loan {

    public AgricultureLoan(double principal, double annualRate, int months) {
        super(principal, annualRate, months);
    }

    @Override
    public String getLoanType() {
        return "Agriculture Loan";
    }
}
