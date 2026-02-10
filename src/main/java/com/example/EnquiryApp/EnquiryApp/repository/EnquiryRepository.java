package com.example.EnquiryApp.EnquiryApp.repository;

import com.example.EnquiryApp.EnquiryApp.entity.Enquiry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EnquiryRepository extends JpaRepository<Enquiry, Long> {

}

