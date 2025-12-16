package java_project;

public class BusinessLoan extends Loan {

    public BusinessLoan(double principal, double annualRate, int months) {
        super(principal, annualRate, months);
    }

    @Override
    public String getLoanType() {
        return "Business Loan";
    }
}
