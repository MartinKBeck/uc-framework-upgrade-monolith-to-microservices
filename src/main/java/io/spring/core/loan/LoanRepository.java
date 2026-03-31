package io.spring.core.loan;

import java.util.Optional;

public interface LoanRepository {

  Optional<Loan> findById(String id);
}
