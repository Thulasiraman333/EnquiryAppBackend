package com.example.EnquiryApp.EnquiryApp.controller;

import com.example.EnquiryApp.EnquiryApp.dto.request.EnquiryCreateRequest;
import com.example.EnquiryApp.EnquiryApp.dto.response.EnquiryCreateResponse;
import com.example.EnquiryApp.EnquiryApp.service.EnquiryService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enquiries")
@CrossOrigin(origins = "http://localhost:4200")
public class EnquiryController {

    private final EnquiryService enquiryService;

    public EnquiryController(EnquiryService enquiryService) {
        this.enquiryService = enquiryService;
    }

    // CREATE ENQUIRY
    @PostMapping
    public EnquiryCreateResponse createEnquiry(
            @Valid @RequestBody EnquiryCreateRequest request) {

        return enquiryService.createEnquiry(request);
    }

    // GET ALL ENQUIRIES
    @GetMapping
    public List<EnquiryCreateResponse> getAllEnquiries() {
        return enquiryService.getAllEnquiries();
    }
}
