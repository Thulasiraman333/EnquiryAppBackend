package com.example.EnquiryApp.EnquiryApp.dto.request;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class EnquiryCreateRequest {

    @NotBlank(message = "Name is required")
    private String customerName;

    @Email
    @NotBlank(message = "Email is required")
    private String customerEmail;

    @NotBlank
    private String customerPhone;

    private String message;

    @NotNull
    private Long categoryId;

    @NotNull
    private Long statusId;

    private String enquiryType;

    private Boolean isConverted;

    private LocalDateTime enquiryDate;

    private LocalDateTime followUpDate;

    private String feedback;
}
