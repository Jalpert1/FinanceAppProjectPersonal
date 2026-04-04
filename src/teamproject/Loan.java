package teamproject;

import java.time.LocalDate;

public class Loan {
    private String loanId, uuid, loanStatus, loanType;
    private double principal, interest, additionalPayments;
    private int term;
    private LocalDate startDate;

    public Loan(String loanId, String uuid, double principal, double interest, int term, 
                double extra, LocalDate start, String status, String type) {
        this.loanId = loanId;
        this.uuid = uuid;
        this.principal = principal;
        this.interest = interest;
        this.term = term;
        this.additionalPayments = extra;
        this.startDate = start;
        this.loanStatus = status;
        this.loanType = type;
    }

    public double getMonthlyPayment() {
        double r = (interest / 100) / 12;
        if (r == 0 || term <= 0) return principal / (term > 0 ? term : 1);
        return (principal * r * Math.pow(1 + r, term)) / (Math.pow(1 + r, term) - 1);
    }

    public double getTotalInterestCost() {
        return (getMonthlyPayment() * term) - principal;
    }

    public double getTotalMonthlyOutflow() {
        return getMonthlyPayment() + additionalPayments;
    }

    // Getters for TableView PropertyValueFactory
    public String getLoanId() { return loanId; }
    public String getUuid() { return uuid; }
    public double getPrincipal() { return principal; }
    public double getInterest() { return interest; }
    public int getTerm() { return term; }
    public double getAdditionalPayments() { return additionalPayments; }
    public LocalDate getStartDate() { return startDate; }
    public String getLoanStatus() { return loanStatus; }
    public String getLoanType() { return loanType; }
}