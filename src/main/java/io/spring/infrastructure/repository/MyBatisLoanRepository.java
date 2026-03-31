package io.spring.infrastructure.repository;

import io.spring.core.loan.Loan;
import io.spring.core.loan.LoanRepository;
import io.spring.infrastructure.mybatis.mapper.LoanMapper;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class MyBatisLoanRepository implements LoanRepository {
  private LoanMapper loanMapper;

  public MyBatisLoanRepository(LoanMapper loanMapper) {
    this.loanMapper = loanMapper;
  }

  @Override
  public Optional<Loan> findById(String id) {
    return Optional.ofNullable(loanMapper.findById(id));
  }
}
