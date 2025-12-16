package java_project;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class LoanApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        ArrayList<Customer> customers = CsvFileService.loadCustomers();

        String bankName = null;
        int attempts = 0;

        
        while (true) {
            try {
                System.out.println("Select Bank:");
                System.out.println("1. SBI");
                System.out.println("2. AXIS");
                System.out.println("3. ICICI");
                System.out.println("4. HDFC");

                int ch = sc.nextInt();

                switch (ch) {
                case 1: bankName = "SBI"; break;
                case 2: bankName = "AXIS"; break;
                case 3: bankName = "ICICI"; break;
                case 4: bankName = "HDFC"; break;
                default:
                    System.out.println("Invalid bank choice!");
                    attempts++;
                    continue;
                }
                break;

            } catch (InputMismatchException e) {
                sc.next();
                System.out.println("Enter numbers only!");
                attempts++;
            }

            if (attempts >= 3) {
                System.out.println("Too many wrong attempts. Exiting.");
                sc.close();
                return;
            }
        }

        
        long accNo = 0;

        while (true) {
            try {
                System.out.print("Enter Account Number: ");
                accNo = sc.nextLong();

                validateAccountNumber(bankName, accNo);
                break;

            } catch (InvalidAccountException e) {
                System.out.println(e.getMessage());
            } catch (InputMismatchException e) {
                sc.next();
                System.out.println("Enter digits only!");
            }
        }

        
        Customer customer = findCustomerByAccount(customers, accNo);

        if (customer != null) {
            System.out.println("\nWelcome back, " + customer.getName());
            System.out.println("Existing Loan: " +
                    customer.getLoan().getLoanType());

        } else {
            System.out.println("\nNew customer detected.");

            System.out.print("Enter Customer Name: ");
            String name = sc.next();

            Loan loan = createLoan(sc);
            if (loan == null) {
                System.out.println("Loan creation failed. Exiting.");
                sc.close();
                return;
            }

            customer = new Customer(bankName, accNo, name, loan);
            customers.add(customer);

            System.out.println("Account created successfully!");
        }

        
        while (true) {
            try {
                System.out.println("\n1. Pay EMI");
                System.out.println("2. Prepayment");
                System.out.println("3. Display Loan Details");
                System.out.println("4. Exit");

                int choice = sc.nextInt();

                switch (choice) {

                case 1:
                    InstallmentService.payMonthlyEMI(customer.getLoan());
                    break;

                case 2:
                    PrepaymentService.payAdvanceEMI(customer.getLoan());
                    break;

                case 3:
                    displayLoanDetails(customer);
                    break;

                case 4:
                  
                    boolean saved = CsvFileService.saveCustomers(customers);
                    if (saved) {
                        System.out.println("Data saved to customers.csv");
                    } else {
                        System.out.println("Data NOT saved.");
                    }
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid option!");
                }

            } catch (InputMismatchException e) {
                sc.next();
                System.out.println("Enter valid number!");
            }
        }
    }

    static Customer findCustomerByAccount(
            ArrayList<Customer> customers, long accNo) {

        for (Customer c : customers) {
            if (c.getAccountNo() == accNo) {
                return c;
            }
        }
        return null;
    }

    static Loan createLoan(Scanner sc) {

        try {
            System.out.println("\nSelect Loan Type:");
            System.out.println("1. Home Loan");
            System.out.println("2. Education Loan");
            System.out.println("3. Gold Loan");
            System.out.println("4. Personal Loan");
            System.out.println("5. Business Loan");
            System.out.println("6. Agriculture Loan");

            int choice = sc.nextInt();

            System.out.print("Enter Loan Amount: ");
            double amount = sc.nextDouble();

            System.out.print("Enter Interest Rate (%): ");
            double rate = sc.nextDouble();

            System.out.print("Enter Tenure (months): ");
            int months = sc.nextInt();

            switch (choice) {
            case 1:
                return new HomeLoan(amount, rate, months);
            case 2:
                System.out.print("Enter Moratorium Period: ");
                int m = sc.nextInt();
                return new EducationLoan(amount, rate, months, m);
            case 3:
                return new GoldLoan(amount, rate, months);
            case 4:
                return new PersonalLoan(amount, rate, months);
            case 5:
                return new BusinessLoan(amount, rate, months);
            case 6:
                return new AgricultureLoan(amount, rate, months);
            default:
                System.out.println("Invalid loan type!");
                return null;
            }

        } catch (InputMismatchException e) {
            sc.next();
            System.out.println("Invalid input while creating loan!");
            return null;
        }
    }
    static void displayLoanDetails(Customer customer) {

        Loan loan = customer.getLoan();

        System.out.println("\n----- LOAN DETAILS -----");
        System.out.println("Bank Name       : " + customer.getBankName());
        System.out.println("Account Number : " + customer.getAccountNo());
        System.out.println("Customer Name  : " + customer.getName());
        System.out.println("Loan Type      : " + loan.getLoanType());
        System.out.printf("Monthly EMI    : %.2f%n",
                loan.calculateEMI());
        System.out.println("Months Paid    : " + loan.monthsPaid);
        System.out.println("Total Months   : " + loan.months);
        System.out.printf("Balance        : %.2f%n",
                loan.getOutstandingBalance());
    }
   static void validateAccountNumber(String bank, long accNo)
            throws InvalidAccountException {

        int length = String.valueOf(accNo).length();

        switch (bank) {
        case "SBI":
            if (length != 7)
                throw new InvalidAccountException(
                    "SBI account number must be 7 digits");
            break;

        case "AXIS":
            if (length != 6)
                throw new InvalidAccountException(
                    "AXIS account number must be 6 digits");
            break;

        case "ICICI":
            if (length != 8)
                throw new InvalidAccountException(
                    "ICICI account number must be 8 digits");
            break;

        case "HDFC":
            if (length != 9)
                throw new InvalidAccountException(
                    "HDFC account number must be 9 digits");
            break;
        }
    }
}
