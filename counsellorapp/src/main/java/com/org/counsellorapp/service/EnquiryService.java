package com.org.counsellorapp.service;

import com.org.counsellorapp.dto.EnqFilterRequestDto;
import com.org.counsellorapp.dto.EnquiryDto;
import com.org.counsellorapp.entity.Enquiry;

import java.util.List;

public interface EnquiryService {

    public boolean addEnquiry(EnquiryDto enquiryDto, Integer counsellorId);

    public List<Enquiry> getAllEnquiries(Integer counsellorId);

    public List<Enquiry> getEnquiriesWithFilter(EnqFilterRequestDto enqFilterRequestDto, Integer counsellorId);

    public EnquiryDto editEnquiry(Integer enqId);

    public boolean updateEnquiry(EnquiryDto enquiryDto);


}
