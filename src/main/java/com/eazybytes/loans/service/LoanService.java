package com.eazybytes.loans.service;

import com.eazybytes.loans.dto.LoanRequest;
import com.eazybytes.loans.dto.LoanResponse;

public interface LoanService {

    /**
     *
     * @param loanRequest - Loan details of the customer
     */
    LoanResponse createLoan(LoanRequest loanRequest);

    /**
     *
     * @param phoneNumber - Phone number of the customer
     * @return - Loan details of the customer
     */
    LoanResponse findLoanByPhoneNumber(String phoneNumber);

    /**
     *
     * @param loanNumber - Loan number
     * @return - Loan details of the customer
     */
    LoanResponse findLoan(String loanNumber);

    /**
     *
     * @param loanRequest - Loan details of the customer
     * @return - True if the loan details are updated successfully, false otherwise
     */
    boolean updateLoan(String loanNumber, LoanRequest loanRequest);


    /**
     *
     * @param phoneNumber - Phone number of the customer
     * @return - True if the loan details are deleted successfully, false otherwise
     */
    boolean deleteLoanByPhoneNumber(String phoneNumber);

    /**
     *
     * @param loanNumber - Loan number
     */
    void deleteLoanByLoanNumber(String loanNumber);
}
