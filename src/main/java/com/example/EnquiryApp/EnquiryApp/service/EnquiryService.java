package com.example.EnquiryApp.EnquiryApp.service;

import com.example.EnquiryApp.EnquiryApp.dto.request.EnquiryCreateRequest;
import com.example.EnquiryApp.EnquiryApp.dto.response.EnquiryCreateResponse;
import com.example.EnquiryApp.EnquiryApp.entity.Enquiry;
import com.example.EnquiryApp.EnquiryApp.repository.EnquiryRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class EnquiryService {

    private final EnquiryRepository enquiryRepository;

    public EnquiryService(EnquiryRepository enquiryRepository) {
        this.enquiryRepository = enquiryRepository;
    }

    //Create enquiry
    public EnquiryCreateResponse createEnquiry(EnquiryCreateRequest request){
        // Here you would typically convert the request DTO to an entity, save it to the database, and return a response DTO.
        // For simplicity, we are just returning the request as is.
        Enquiry enquiry = new Enquiry();

        enquiry.setCustomerName(request.getCustomerName());
        enquiry.setCustomerEmail(request.getCustomerEmail());
        enquiry.setCustomerPhone(request.getCustomerPhone());
        enquiry.setMessage(request.getMessage());
        enquiry.setCategoryId(request.getCategoryId());
        enquiry.setStatusId(request.getStatusId());
        enquiry.setEnquiryType(request.getEnquiryType());
        enquiry.setIsConverted(
                request.getIsConverted() != null ? request.getIsConverted() : false
        );
        enquiry.setEnquiryDate(
                request.getEnquiryDate() != null ? request.getEnquiryDate() : LocalDateTime.now()
        );
        enquiry.setFollowUpDate(request.getFollowUpDate());
        enquiry.setFeedback(request.getFeedback());

        Enquiry savedEnquiry = enquiryRepository.save(enquiry);
        
        return mapToResponse(savedEnquiry);
    }

    // ENTITY → RESPONSE DTO
    private EnquiryCreateResponse mapToResponse(Enquiry enquiry) {
        EnquiryCreateResponse response = new EnquiryCreateResponse();

        response.setEnquiryId(enquiry.getEnquiryId());
        response.setCustomerName(enquiry.getCustomerName());
        response.setCustomerEmail(enquiry.getCustomerEmail());
        response.setCustomerPhone(enquiry.getCustomerPhone());
        response.setMessage(enquiry.getMessage());
        response.setCategoryId(enquiry.getCategoryId());
        response.setStatusId(enquiry.getStatusId());
        response.setEnquiryType(enquiry.getEnquiryType());
        response.setIsConverted(enquiry.getIsConverted());
        response.setEnquiryDate(enquiry.getEnquiryDate());
        response.setFollowUpDate(enquiry.getFollowUpDate());
        response.setFeedback(enquiry.getFeedback());

        return response;
    }

    // GET ALL ENQUIRIES
    public List<EnquiryCreateResponse> getAllEnquiries() {

        List<Enquiry> enquiries = enquiryRepository.findAll();

        //Version 2 - mid-level developer approach - using Java Streams
        return enquiries.stream()
                .map(enquiry -> mapToResponse(enquiry))
                .toList();

        /*
        //Version 1 - junior developer approach - using for loop
        List<EnquiryCreateResponse> responseList = new ArrayList<>();
        for (Enquiry enquiry : enquiries) {
            EnquiryCreateResponse response = mapToResponse(enquiry);
            responseList.add(response);
        }
        return responseList;
        //Version 3 - senior developer approach - using Java 17+ features
        return enquiries.stream()
                .map(this::mapToResponse)
                .toList();
         */
    }
}

