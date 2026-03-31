package io.spring.api;

import io.spring.api.exception.ResourceNotFoundException;
import io.spring.application.LoanPaymentQueryService;
import io.spring.application.Page;
import io.spring.application.data.LoanPaymentDataList;
import io.spring.core.loan.LoanRepository;
import lombok.AllArgsConstructor;
import org.joda.time.DateTime;
import org.joda.time.format.ISODateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/api/loans")
@AllArgsConstructor
public class LoanPaymentsApi {
  private LoanRepository loanRepository;
  private LoanPaymentQueryService loanPaymentQueryService;

  @GetMapping(path = "/{id}/payments")
  public ResponseEntity<LoanPaymentDataList> getLoanPayments(
      @PathVariable("id") String loanId,
      @RequestParam(value = "offset", defaultValue = "0") int offset,
      @RequestParam(value = "limit", defaultValue = "20") int limit,
      @RequestParam(value = "paymentType", required = false) String paymentType,
      @RequestParam(value = "startDate", required = false) String startDate,
      @RequestParam(value = "endDate", required = false) String endDate) {
    loanRepository.findById(loanId).orElseThrow(ResourceNotFoundException::new);

    DateTime parsedStartDate = parseDate(startDate);
    DateTime parsedEndDate = parseDate(endDate);

    if (parsedStartDate != null
        && parsedEndDate != null
        && parsedStartDate.isAfter(parsedEndDate)) {
      throw new IllegalArgumentException("startDate must be before endDate");
    }

    LoanPaymentDataList payments =
        loanPaymentQueryService.findPaymentsByLoanId(
            loanId, paymentType, parsedStartDate, parsedEndDate, new Page(offset, limit));
    return ResponseEntity.ok(payments);
  }

  private DateTime parseDate(String date) {
    if (date == null || date.isEmpty()) {
      return null;
    }
    return ISODateTimeFormat.dateOptionalTimeParser().parseDateTime(date);
  }
}
