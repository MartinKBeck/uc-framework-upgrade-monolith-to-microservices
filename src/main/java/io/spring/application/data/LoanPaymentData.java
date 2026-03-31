package io.spring.application.data;

import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.joda.time.DateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoanPaymentData {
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
}
