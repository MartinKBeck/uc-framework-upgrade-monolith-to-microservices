package io.spring.application.data;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class LoanPaymentDataList {
  private final List<LoanPaymentData> payments;
  private final int paymentsCount;
}
