package com.eazybytes.loans.dto;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;
import java.util.Map;

/**
 * Author: john
 * Date: 9/17/26
 */
@ConfigurationProperties(prefix = "loans")
@Data
public class ContactInfo {
    private String message;
    private Map<String, String> contactDetails;
    private List<String> onCallSupport;
}
