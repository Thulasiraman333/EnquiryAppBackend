package com.example.EnquiryApp.EnquiryApp.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name="enquiries")
@Getter
@Setter
public class Enquiry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long enquiryId;

    private String customerName;
    private String customerEmail;
    private String customerPhone;

    @Column(length = 1000)
    private String message;

    private long categoryId;
    private long statusId;

    private String enquiryType;
    private Boolean isConverted;

    private LocalDateTime enquiryDate;
    private LocalDateTime followUpDate;

    private String feedback;
}
