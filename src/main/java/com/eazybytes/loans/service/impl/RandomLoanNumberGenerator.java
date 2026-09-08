package com.eazybytes.loans.service.impl;

import com.eazybytes.loans.repository.LoanRepository;
import com.eazybytes.loans.service.LoanNumberGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;

/**
 * Author: john
 * Date: 9/1/26
 */
@Service
@RequiredArgsConstructor
public class RandomLoanNumberGenerator implements LoanNumberGenerator {

    private static final long MIN_LOAN_NUMBER = 100_000_000_000L; // 12 digits, no leading zero
    private static final long MAX_LOAN_NUMBER = 999_999_999_999L;
    private static final long RANGE = MAX_LOAN_NUMBER - MIN_LOAN_NUMBER + 1;
    private static final int MAX_ATTEMPTS = 10;

    // SecureRandom is thread-safe; a single shared instance is fine and preferred.
    private static final SecureRandom RANDOM = new SecureRandom();

    private final LoanRepository loanRepository;

    @Override
    public String generate() {
        for (int attempt = 0; attempt < MAX_ATTEMPTS; attempt++) {
            String loanNumber = String.valueOf(MIN_LOAN_NUMBER + RANDOM.nextLong(RANGE));
            if (!loanRepository.existsByLoanNumber(loanNumber)) {
                return loanNumber;
            }
        }
        throw new IllegalStateException(
                "Unable to generate a unique loan number after " + MAX_ATTEMPTS + " attempts");
    }
}
