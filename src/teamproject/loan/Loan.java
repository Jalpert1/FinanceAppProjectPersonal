package teamproject.loan;

import java.time.LocalDate;

public class Loan {
    private String loanId, uuid, loanStatus, loanType, loanName;
    private double principal, interest, additionalPayments;
    private int term;
    private LocalDate startDate;

    public Loan(String loanId, String uuid, double principal, double interest, int term, 
                double additionalPayments, LocalDate startDate, String loanStatus, String loanType, String loanName) {
        this.loanId = loanId;
        this.uuid = uuid;
        this.principal = principal;
        this.interest = interest;
        this.term = term;
        this.additionalPayments = additionalPayments;
        this.startDate = startDate;
        this.loanStatus = loanStatus;
        this.loanType = loanType;
        this.loanName = loanName;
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

    public String getLoanId() { return loanId; }
    public String getUuid() { return uuid; }
    public double getPrincipal() { return principal; }
    public double getInterest() { return interest; }
    public int getTerm() { return term; }
    public double getAdditionalPayments() { return additionalPayments; }
    public LocalDate getStartDate() { return startDate; }
    public String getLoanStatus() { return loanStatus; }
    public String getLoanType() { return loanType; }
    public String getLoanName() { return loanName; }
}