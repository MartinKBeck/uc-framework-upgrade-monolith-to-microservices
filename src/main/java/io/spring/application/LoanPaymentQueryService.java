package io.spring.application;

import io.spring.application.data.LoanPaymentData;
import io.spring.application.data.LoanPaymentDataList;
import io.spring.infrastructure.mybatis.readservice.LoanPaymentReadService;
import java.util.List;
import lombok.AllArgsConstructor;
import org.joda.time.DateTime;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class LoanPaymentQueryService {
  private LoanPaymentReadService loanPaymentReadService;

  public LoanPaymentDataList findPaymentsByLoanId(
      String loanId, String paymentType, DateTime startDate, DateTime endDate, Page page) {
    List<LoanPaymentData> payments =
        loanPaymentReadService.findPaymentsByLoanId(loanId, paymentType, startDate, endDate, page);
    int count =
        loanPaymentReadService.countPaymentsByLoanId(loanId, paymentType, startDate, endDate);
    return new LoanPaymentDataList(payments, count);
  }
}
