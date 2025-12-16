package java_project;

public class EducationLoan extends Loan {

    private int moratoriumMonths;

    public EducationLoan(double principal, double annualRate,
                         int totalMonths, int moratoriumMonths) {
        super(principal, annualRate, totalMonths);
        this.moratoriumMonths = moratoriumMonths;
    }

    @Override
    public double calculateEMI() {

        double r = annualRate / (12 * 100);

        // Interest accumulated during moratorium
        double updatedPrincipal =
                principal * Math.pow(1 + r, moratoriumMonths);

        int repaymentMonths = months - moratoriumMonths;

        return (updatedPrincipal * r * Math.pow(1 + r, repaymentMonths)) /
               (Math.pow(1 + r, repaymentMonths) - 1);
    }

    @Override
    public String getLoanType() {
        return "Education Loan (With Moratorium)";
    }
}
