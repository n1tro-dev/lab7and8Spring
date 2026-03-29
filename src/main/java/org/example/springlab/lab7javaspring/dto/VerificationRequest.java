package org.example.springlab.lab7javaspring.dto;

import lombok.Data;

@Data
public class VerificationRequest {
    private String username;
    private String code;
}
