package com.eazybytes.loans.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Author: john
 * Date: 9/2/26
 */
@Schema(name = "Response", description = "Response DTO for loan operations")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResponseDto {

    private String statusCode;
    private String message;
}
