package io.spring.infrastructure.mybatis.readservice;

import io.spring.application.Page;
import io.spring.application.data.LoanPaymentData;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.joda.time.DateTime;

@Mapper
public interface LoanPaymentReadService {

  List<LoanPaymentData> findPaymentsByLoanId(
      @Param("loanId") String loanId,
      @Param("paymentType") String paymentType,
      @Param("startDate") DateTime startDate,
      @Param("endDate") DateTime endDate,
      @Param("page") Page page);

  int countPaymentsByLoanId(
      @Param("loanId") String loanId,
      @Param("paymentType") String paymentType,
      @Param("startDate") DateTime startDate,
      @Param("endDate") DateTime endDate);
}
