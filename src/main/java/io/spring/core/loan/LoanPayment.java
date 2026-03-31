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
public class LoanPayment {
  private String id;
  private String loanId;
  private BigDecimal amount;
  private BigDecimal principalAmount;
  private BigDecimal interestAmount;
  private String paymentType;
  private DateTime paymentDate;
  private String status;
  private String referenceNumber;
  private DateTime createdAt;

  public LoanPayment(
      String loanId,
      BigDecimal amount,
      BigDecimal principalAmount,
      BigDecimal interestAmount,
      String paymentType,
      DateTime paymentDate,
      String referenceNumber) {
    this.id = UUID.randomUUID().toString();
    this.loanId = loanId;
    this.amount = amount;
    this.principalAmount = principalAmount;
    this.interestAmount = interestAmount;
    this.paymentType = paymentType;
    this.paymentDate = paymentDate;
    this.status = "COMPLETED";
    this.referenceNumber = referenceNumber;
    this.createdAt = new DateTime();
  }
}
