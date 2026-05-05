package teamproject.loan;

import java.time.LocalDate;

public class LoanTest {
    public static void main(String[] args) {
        // 1. Create a dummy Loan object to test with
        // Parameters: ID, UUID, Principal, Interest, Term, Extra, StartDate, Status, Type, Name
        Loan myLoan = new Loan(
            "LN-TEST", 
            "USER-123", 
            10000.0, 
            5.0, 
            6, // 6 months term for a quick test
            0.0, 
            LocalDate.of(2024, 1, 1), 
            "Active", 
            "Fixed", 
            "Test Car Loan"
        );

        // 2. Wrap the loan in your new LoanCashFlow class
        LoanCashFlow cashFlow = new LoanCashFlow(myLoan);

        // 3. Print the data to the console
        System.out.println("Loan Name: " + cashFlow.getName());
        System.out.println("Loan Status: " + cashFlow.getStatus());
        System.out.println("--- Payment Timeline ---");

        // 4. Loop through the timeline list and print each date and amount
        for (PaymentDate payment : cashFlow.getTimeline()) {
            System.out.println("Date: " + payment.getDate() + " | Amount: $" + String.format("%.2f", payment.getAmount()));
        }
    }
}