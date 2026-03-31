package io.spring.infrastructure.mybatis.mapper;

import io.spring.core.loan.Loan;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface LoanMapper {
  Loan findById(@Param("id") String id);
}
