package loan;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

public abstract class Loan {
	private final BigDecimal principal;
	private final BigInteger termMonths;
	private final BigInteger termYears;
	private final Date startDate;
	public Loan(BigDecimal principal, BigInteger termYears, Date startDate) {
		this.principal = principal;
		this.termYears = termYears;
		this.termMonths = convertTermToMonths(termYears);
		this.startDate = startDate;
	}
	private BigInteger convertTermToMonths(BigInteger termYears) {
		return null;
	}
	public BigDecimal getPrincipal() {
		return principal;
	}
	public BigInteger getTermMonths() {
		return termMonths;
	}
	public BigInteger getTermYears() {
		return termYears;
	}
	public Date getStartDate() {
		return startDate;
	}
}
//test
