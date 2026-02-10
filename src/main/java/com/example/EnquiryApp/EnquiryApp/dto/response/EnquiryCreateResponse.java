package com.example.EnquiryApp.EnquiryApp.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class EnquiryCreateResponse {

    private Long enquiryId;

    private String customerName;

    private String customerEmail;

    private String customerPhone;

    private String message;

    private Long categoryId;

    private Long statusId;

    private String enquiryType;

    private Boolean isConverted;

    private LocalDateTime enquiryDate;

    private LocalDateTime followUpDate;

    private String feedback;
}
