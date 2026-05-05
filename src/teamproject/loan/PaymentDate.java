package teamproject.loan;

import java.time.LocalDate;

public class PaymentDate {
    private LocalDate date;
    private double amount;

    public PaymentDate(LocalDate date, double amount) {
        this.date = date;
        this.amount = amount;
    }

    public LocalDate getDate() { return date; }
    public double getAmount() { return amount; }
}