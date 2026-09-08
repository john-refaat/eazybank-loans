package com.eazybytes.loans.repository;

import com.eazybytes.loans.entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Repository interface for managing Loan entities.
 * Author: John
 * Date: 9/01/26
 */
public interface LoanRepository extends JpaRepository<Loan, Long> {

    Optional<Loan> findByPhoneNumber(String phoneNumber);

    Optional<Loan> findByLoanNumber(String loanNumber);

    boolean existsByLoanNumber(String loanNumber);
}
