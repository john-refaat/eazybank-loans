package com.eazybytes.loans.dto;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;
import java.util.Map;

/**
 * Author: john
 * Date: 9/17/26
 */
@ConfigurationProperties(prefix = "loans")
public record ContactInfo(
        String message,
        Map<String, String> contactDetails,
        List<String> onCallSupport
) {
}
