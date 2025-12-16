package java_project;

import java.io.Serializable;

public class Customer implements Serializable {

    private static final long serialVersionUID = 1L;

    private String bankName;
    private long accountNo;
    private String name;
    private Loan loan;

    public Customer(String bankName, long accountNo, String name, Loan loan) {
        this.bankName = bankName;
        this.accountNo = accountNo;
        this.name = name;
        this.loan = loan;
    }

    public String getBankName() {
        return bankName;
    }

    public long getAccountNo() {
        return accountNo;
    }

    public String getName() {
        return name;
    }

    public Loan getLoan() {
        return loan;
    }
}
