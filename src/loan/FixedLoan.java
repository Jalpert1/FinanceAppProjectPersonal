package loan;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

public class FixedLoan extends Loan {
	private final BigDecimal annualInterestRate;
	private final BigDecimal monthlyInterestRate;
	private final BigDecimal totalPayment;
	public FixedLoan(BigDecimal principal, BigDecimal annualInterestRate, BigInteger termYears, Date startDate) {
		super(principal, termYears, startDate);
		this.annualInterestRate = annualInterestRate;
		monthlyInterestRate = calculateMonthlyInterestRate(this.annualInterestRate);
		totalPayment = calculateTotalPayment();
	}
	public BigDecimal calculateMonthlyInterestRate(BigDecimal AnnualInterestRate) {
		return null;
	}
	public BigDecimal calculateTotalPayment() {
		return null;
	}
}

//test for commit. New Test. Test 4. Test bajillion.