package com.eazybytes.loans.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

/**
 * Author: john
 * Date: 9/1/26
 */
@Entity
@Table(name = "loans"/*, uniqueConstraints = {
        @UniqueConstraint(columnNames = "phone_number"),
        @UniqueConstraint(columnNames = "loan_number")
}*/)
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class Loan extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "loan_id")
    private Long loanId;

    @Column(name = "phone_number", unique = true)
    private String phoneNumber;

    @Column(name = "loan_number", unique = true)
    private String loanNumber;

    @Column(name = "loan_type")
    private String loanType;

    @Column(name = "total_loan", precision = 15, scale = 4)
    private BigDecimal totalLoan;

    @Column(name = "amount_paid", precision = 15, scale = 4)
    private BigDecimal amountPaid;

    @Column(name = "outstanding_amount", precision = 15, scale = 4)
    private BigDecimal outstandingAmount;
}
