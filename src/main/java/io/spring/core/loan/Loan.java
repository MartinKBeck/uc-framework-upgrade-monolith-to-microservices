package io.spring.core.loan;

import java.math.BigDecimal;
import java.util.UUID;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.joda.time.DateTime;

@Getter
@NoArgsConstructor
@EqualsAndHashCode(of = {"id"})
public class Loan {
  private String id;
  private String userId;
  private String loanNumber;
  private BigDecimal principalAmount;
  private BigDecimal interestRate;
  private int termMonths;
  private String status;
  private DateTime createdAt;
  private DateTime updatedAt;

  public Loan(
      String userId,
      String loanNumber,
      BigDecimal principalAmount,
      BigDecimal interestRate,
      int termMonths) {
    this.id = UUID.randomUUID().toString();
    this.userId = userId;
    this.loanNumber = loanNumber;
    this.principalAmount = principalAmount;
    this.interestRate = interestRate;
    this.termMonths = termMonths;
    this.status = "ACTIVE";
    this.createdAt = new DateTime();
    this.updatedAt = new DateTime();
  }
}
