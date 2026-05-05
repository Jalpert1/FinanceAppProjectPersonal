package teamproject.loan;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

public class LoanCashFlow {
    private String name;
    private String status; 
    private List<PaymentDate> timeline;

    public LoanCashFlow(Loan loan) {
        this.name = loan.getLoanName();
        this.status = loan.getLoanStatus();
        this.timeline = new ArrayList<>();

        double amount = loan.getTotalMonthlyOutflow();
        int months = loan.getTerm();
        LocalDate date = loan.getStartDate();

        for (int i = 0; i < months; i++) {
            this.timeline.add(new PaymentDate(date.plusMonths(i), amount));
        }
    }

    public String getName() { return name; }
    public String getStatus() { return status; }
    public List<PaymentDate> getTimeline() { return timeline; }
}