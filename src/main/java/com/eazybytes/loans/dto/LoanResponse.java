package com.eazybytes.loans.dto;


import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

@Schema(name = "Loan Response", description = "Loan details")
public record LoanResponse(
        String loanNumber,
        String phoneNumber,
        String loanType,

        @JsonFormat(shape = JsonFormat.Shape.STRING)
        BigDecimal totalLoan,

        @JsonFormat(shape = JsonFormat.Shape.STRING)
        BigDecimal amountPaid,

        @JsonFormat(shape = JsonFormat.Shape.STRING)
        BigDecimal outstandingAmount
) {}
