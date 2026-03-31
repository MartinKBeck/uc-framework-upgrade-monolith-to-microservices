package io.spring.api;

import static io.restassured.module.mockmvc.RestAssuredMockMvc.given;
import static java.util.Arrays.asList;
import static java.util.Collections.emptyList;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

import io.restassured.module.mockmvc.RestAssuredMockMvc;
import io.spring.JacksonCustomizations;
import io.spring.api.security.WebSecurityConfig;
import io.spring.application.LoanPaymentQueryService;
import io.spring.application.Page;
import io.spring.application.data.LoanPaymentData;
import io.spring.application.data.LoanPaymentDataList;
import io.spring.core.loan.Loan;
import io.spring.core.loan.LoanRepository;
import java.math.BigDecimal;
import java.util.Optional;
import org.joda.time.DateTime;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(LoanPaymentsApi.class)
@Import({WebSecurityConfig.class, JacksonCustomizations.class})
public class LoanPaymentsApiTest extends TestWithCurrentUser {

  @MockBean private LoanRepository loanRepository;

  @MockBean private LoanPaymentQueryService loanPaymentQueryService;

  @Autowired private MockMvc mvc;

  private Loan loan;

  @Override
  @BeforeEach
  public void setUp() throws Exception {
    super.setUp();
    RestAssuredMockMvc.mockMvc(mvc);

    loan =
        new Loan(
            user.getId(),
            "LN-2024-001",
            new BigDecimal("250000.00"),
            new BigDecimal("0.0425"),
            360);
    when(loanRepository.findById(eq(loan.getId()))).thenReturn(Optional.of(loan));
  }

  @Test
  public void should_get_loan_payments_with_defaults() throws Exception {
    LoanPaymentDataList paymentDataList =
        new LoanPaymentDataList(
            asList(
                createPaymentData("pay-1", loan.getId()), createPaymentData("pay-2", loan.getId())),
            2);
    when(loanPaymentQueryService.findPaymentsByLoanId(
            eq(loan.getId()), eq(null), eq(null), eq(null), eq(new Page(0, 20))))
        .thenReturn(paymentDataList);

    given()
        .when()
        .get("/api/loans/{id}/payments", loan.getId())
        .prettyPeek()
        .then()
        .statusCode(200)
        .body("payments", hasSize(2))
        .body("paymentsCount", equalTo(2));
  }

  @Test
  public void should_get_loan_payments_with_pagination() throws Exception {
    LoanPaymentDataList paymentDataList =
        new LoanPaymentDataList(asList(createPaymentData("pay-1", loan.getId())), 5);
    when(loanPaymentQueryService.findPaymentsByLoanId(
            eq(loan.getId()), eq(null), eq(null), eq(null), eq(new Page(2, 1))))
        .thenReturn(paymentDataList);

    given()
        .when()
        .get("/api/loans/{id}/payments?offset=2&limit=1", loan.getId())
        .prettyPeek()
        .then()
        .statusCode(200)
        .body("payments", hasSize(1))
        .body("paymentsCount", equalTo(5));
  }

  @Test
  public void should_filter_by_payment_type() throws Exception {
    LoanPaymentDataList paymentDataList =
        new LoanPaymentDataList(asList(createPaymentData("pay-1", loan.getId())), 1);
    when(loanPaymentQueryService.findPaymentsByLoanId(
            eq(loan.getId()), eq("MONTHLY"), eq(null), eq(null), eq(new Page(0, 20))))
        .thenReturn(paymentDataList);

    given()
        .when()
        .get("/api/loans/{id}/payments?paymentType=MONTHLY", loan.getId())
        .prettyPeek()
        .then()
        .statusCode(200)
        .body("payments", hasSize(1))
        .body("paymentsCount", equalTo(1));
  }

  @Test
  public void should_filter_by_date_range() throws Exception {
    LoanPaymentDataList paymentDataList =
        new LoanPaymentDataList(asList(createPaymentData("pay-1", loan.getId())), 1);
    when(loanPaymentQueryService.findPaymentsByLoanId(
            eq(loan.getId()),
            eq(null),
            any(DateTime.class),
            any(DateTime.class),
            eq(new Page(0, 20))))
        .thenReturn(paymentDataList);

    given()
        .when()
        .get("/api/loans/{id}/payments?startDate=2024-01-01&endDate=2024-12-31", loan.getId())
        .prettyPeek()
        .then()
        .statusCode(200)
        .body("payments", hasSize(1));
  }

  @Test
  public void should_return_404_when_loan_not_found() throws Exception {
    when(loanRepository.findById(eq("non-existent-id"))).thenReturn(Optional.empty());

    given()
        .when()
        .get("/api/loans/{id}/payments", "non-existent-id")
        .prettyPeek()
        .then()
        .statusCode(404);
  }

  @Test
  public void should_return_empty_list_when_no_payments() throws Exception {
    LoanPaymentDataList paymentDataList = new LoanPaymentDataList(emptyList(), 0);
    when(loanPaymentQueryService.findPaymentsByLoanId(
            eq(loan.getId()), eq(null), eq(null), eq(null), eq(new Page(0, 20))))
        .thenReturn(paymentDataList);

    given()
        .when()
        .get("/api/loans/{id}/payments", loan.getId())
        .prettyPeek()
        .then()
        .statusCode(200)
        .body("payments", hasSize(0))
        .body("paymentsCount", equalTo(0));
  }

  @Test
  public void should_combine_all_filters() throws Exception {
    LoanPaymentDataList paymentDataList =
        new LoanPaymentDataList(asList(createPaymentData("pay-1", loan.getId())), 1);
    when(loanPaymentQueryService.findPaymentsByLoanId(
            eq(loan.getId()),
            eq("EXTRA"),
            any(DateTime.class),
            any(DateTime.class),
            eq(new Page(0, 10))))
        .thenReturn(paymentDataList);

    given()
        .when()
        .get(
            "/api/loans/{id}/payments?paymentType=EXTRA&startDate=2024-01-01&endDate=2024-12-31&offset=0&limit=10",
            loan.getId())
        .prettyPeek()
        .then()
        .statusCode(200)
        .body("payments", hasSize(1))
        .body("paymentsCount", equalTo(1));
  }

  private LoanPaymentData createPaymentData(String id, String loanId) {
    DateTime now = new DateTime();
    return new LoanPaymentData(
        id,
        loanId,
        new BigDecimal("1229.85"),
        new BigDecimal("344.60"),
        new BigDecimal("885.25"),
        "MONTHLY",
        now,
        "COMPLETED",
        "REF-" + id,
        now);
  }
}
