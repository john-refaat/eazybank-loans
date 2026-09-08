package com.eazybytes.loans.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Constraint;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import jakarta.validation.Payload;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.math.BigDecimal;

/**
 * Author: john
 * Date: 9/1/26
 */
@Schema(name = "Loan Request", description = "Loan details")
@Data
@AllArgsConstructor
@NoArgsConstructor
@LoanRequest.LoanBalanceValid
public class LoanRequest {
    @Schema(name = "phoneNumber", description = "Phone number of the customer")
    @NotBlank(message = "Phone number is mandatory")
    @Pattern(regexp = "\\d{10}", message = "Phone number must be 10 digits")
    private String phoneNumber;

//    @Schema(name = "loanNumber", description = "Loan number of the customer")
//    @Pattern(regexp = "\\d{12}", message = "Loan number must be 12 digits")
//    private String loanNumber;

    @Schema(name = "loanType", description = "Loan type of the customer")
    @NotBlank(message = "Loan type is mandatory")
    private String loanType;

    @Schema(name = "totalLoan", description = "Total loan amount of the customer")
    @NotNull(message = "Total loan amount is mandatory")
    @Positive(message = "Total loan amount should be greater than zero")
    @Digits(integer = 11, fraction = 4, message = "Total loan amount should have maximum 11 digits with 4 decimal places")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal totalLoan;

    @Schema(name = "amountPaid", description = "Amount paid by the customer")
    @NotNull(message = "Amount paid is mandatory")
    @PositiveOrZero(message = "Amount paid should be equal or greater than zero")
    @Digits(integer = 11, fraction = 4, message = "Total loan amount should have maximum 11 digits with 4 decimal places")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal amountPaid;

    @Schema(name = "outstandingAmount", description = "Outstanding amount of the customer")
    @NotNull(message = "Outstanding amount is mandatory")
    @PositiveOrZero(message = "Total outstanding amount should be equal or greater than zero")
    @Digits(integer = 11, fraction = 4, message = "Total loan amount should have maximum 11 digits with 4 decimal places")
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private BigDecimal outstandingAmount;

    @Target({ElementType.TYPE})
    @Retention(RetentionPolicy.RUNTIME)
    @Constraint(validatedBy = LoanBalanceValidator.class)
    @Documented
    public @interface LoanBalanceValid {
        String message() default "Amount paid plus outstanding amount must equal total loan";

        Class<?>[] groups() default {};

        Class<? extends Payload>[] payload() default {};
    }

    public static class LoanBalanceValidator implements ConstraintValidator<LoanBalanceValid, LoanRequest> {
        @Override
        public boolean isValid(LoanRequest loanRequest, ConstraintValidatorContext context) {
            if (loanRequest.getTotalLoan() == null || loanRequest.getAmountPaid() == null || loanRequest.getOutstandingAmount() == null) {
                return true;
            }
            BigDecimal sum = loanRequest.getAmountPaid().add(loanRequest.getOutstandingAmount());
            return sum.compareTo(loanRequest.getTotalLoan()) == 0;
        }
    }

}


