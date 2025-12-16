package java_project;

import java.io.*;
import java.util.ArrayList;

public class CsvFileService {

    private static final String FILE_NAME = "customers.csv";

    public static boolean saveCustomers(ArrayList<Customer> customers) {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {

            bw.write("Bank,AccountNo,Name,LoanType,Principal,Rate,Months,MonthsPaid");
            bw.newLine();

            for (Customer c : customers) {
                Loan l = c.getLoan();

                bw.write(
                    c.getBankName() + "," +
                    c.getAccountNo() + "," +
                    c.getName() + "," +
                    l.getLoanType() + "," +
                    l.principal + "," +
                    l.annualRate + "," +
                    l.months + "," +
                    l.monthsPaid
                );
                bw.newLine();
            }

            return true; 
        } catch (IOException e) {
            return false; 
            }
    }

   
    public static ArrayList<Customer> loadCustomers() {

        ArrayList<Customer> customers = new ArrayList<>();
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return customers;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {

            String line;
            br.readLine(); 

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                String bank = data[0];
                long accNo = Long.parseLong(data[1]);
                String name = data[2];
                String loanType = data[3];
                double principal = Double.parseDouble(data[4]);
                double rate = Double.parseDouble(data[5]);
                int months = Integer.parseInt(data[6]);
                int monthsPaid = Integer.parseInt(data[7]);

                Loan loan = createLoan(loanType, principal, rate, months);
                if (loan != null) {
                    loan.monthsPaid = monthsPaid;
                    customers.add(new Customer(bank, accNo, name, loan));
                }
            }

        } catch (Exception e) {
           
        }

        return customers;
    }

        private static Loan createLoan(
            String type, double p, double r, int m) {

        switch (type) {
        case "Home Loan":
            return new HomeLoan(p, r, m);
        case "Education Loan":
            return new EducationLoan(p, r, m, 0);
        case "Gold Loan":
            return new GoldLoan(p, r, m);
        case "Personal Loan":
            return new PersonalLoan(p, r, m);
        case "Business Loan":
            return new BusinessLoan(p, r, m);
        case "Agriculture Loan":
            return new AgricultureLoan(p, r, m);
        default:
            return null;
        }
    }
}
