package com.eazybytes.loans.mapper;

import com.eazybytes.loans.dto.LoanRequest;
import com.eazybytes.loans.dto.LoanResponse;
import com.eazybytes.loans.entity.Loan;

/**
 * Author: john
 * Date: 9/1/26
 */
public final class LoanMapper {

    private LoanMapper() {
    }

//    public static LoanRequest mapToLoanRequest(Loan loan, LoanRequest loanRequest) {
//        loanRequest.setPhoneNumber(loan.getPhoneNumber());
//        loanRequest.setLoanType(loan.getLoanType());
//        loanRequest.setTotalLoan(loan.getTotalLoan());
//        loanRequest.setAmountPaid(loan.getAmountPaid());
//        loanRequest.setOutstandingAmount(loan.getOutstandingAmount());
//        return loanRequest;
//    }

    public static Loan mapToLoan(LoanRequest loanRequest, Loan loan) {
        loan.setPhoneNumber(loanRequest.getPhoneNumber());
        loan.setLoanType(loanRequest.getLoanType());
        loan.setTotalLoan(loanRequest.getTotalLoan());
        loan.setAmountPaid(loanRequest.getAmountPaid());
        loan.setOutstandingAmount(loanRequest.getOutstandingAmount());
        return loan;
    }

    public static LoanResponse mapToLoanResponse(Loan loan) {
        return new LoanResponse(loan.getLoanNumber(),
                loan.getPhoneNumber(),
                loan.getLoanType(),
                loan.getTotalLoan(),
                loan.getAmountPaid(),
                loan.getOutstandingAmount());
    }
}
