package com.eazybytes.loans.service.impl;

import com.eazybytes.loans.dto.LoanRequest;
import com.eazybytes.loans.dto.LoanResponse;
import com.eazybytes.loans.entity.Loan;
import com.eazybytes.loans.exceptions.AlreadyExistsException;
import com.eazybytes.loans.exceptions.ResourceNotFoundException;
import com.eazybytes.loans.mapper.LoanMapper;
import com.eazybytes.loans.repository.LoanRepository;
import com.eazybytes.loans.service.LoanNumberGenerator;
import com.eazybytes.loans.service.LoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

/**
 * Author: john
 * Date: 9/1/26
 */
@Service
@RequiredArgsConstructor
public class LoanServiceImpl implements LoanService  {

    private final LoanRepository loanRepository;
    private final LoanNumberGenerator randomLoanNumberGenerator;

    @Override
    @Transactional
    public LoanResponse createLoan(LoanRequest loanRequest) {
        loanRepository.findByPhoneNumber(loanRequest.getPhoneNumber())
                .ifPresent(x-> {
                    throw new AlreadyExistsException("Loan already exists for the given phone number");
                });
        Loan loan = LoanMapper.mapToLoan(loanRequest, new Loan());
        loan.setLoanNumber(randomLoanNumberGenerator.generate());
        Loan savedLoan = loanRepository.save(loan);
        return LoanMapper.mapToLoanResponse(savedLoan);
    }

    @Override
    @Transactional(readOnly = true)
    public LoanResponse findLoanByPhoneNumber(String phoneNumber) {
        Loan loan = loanRepository.findByPhoneNumber(phoneNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Loan not found for the given phone number"));
        return LoanMapper.mapToLoanResponse(loan);
    }

    @Override
    @Transactional(readOnly = true)
    public LoanResponse findLoan(String loanNumber) {
        Loan loan = loanRepository.findByLoanNumber(loanNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Loan not found for the given loan number"));
        return LoanMapper.mapToLoanResponse(loan);
    }

    @Override
    @Transactional
    public boolean updateLoan(String loanNumber, LoanRequest loanRequest) {
        Loan loan = loanRepository.findByLoanNumber(loanNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Loan not found for the given loan number"));
        if (!Objects.equals(loanRequest.getPhoneNumber(), loan.getPhoneNumber())) {
            loanRepository.findByPhoneNumber(loanRequest.getPhoneNumber())
                    .ifPresent(existingLoan -> {
                        throw new AlreadyExistsException("A loan already exists for the given phone number");
                    });
        }

        LoanMapper.mapToLoan(loanRequest, loan);

        loanRepository.save(loan);
        return true;
    }

    @Override
    @Transactional
    public boolean deleteLoanByPhoneNumber(String phoneNumber) {
        Loan loan = loanRepository.findByPhoneNumber(phoneNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Loan not found for the given phone number"));
        loanRepository.delete(loan);
        return true;
    }

    @Override
    @Transactional
    public void deleteLoanByLoanNumber(String loanNumber) {
        Loan loan = loanRepository.findByLoanNumber(loanNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Loan not found for the given loan Number"));
        loanRepository.delete(loan);
    }
}

