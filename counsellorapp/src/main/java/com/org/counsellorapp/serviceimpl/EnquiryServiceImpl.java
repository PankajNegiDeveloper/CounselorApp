package com.org.counsellorapp.serviceimpl;

import com.org.counsellorapp.dto.EnqFilterRequestDto;
import com.org.counsellorapp.dto.EnquiryDto;
import com.org.counsellorapp.entity.Counsellor;
import com.org.counsellorapp.entity.Course;
import com.org.counsellorapp.entity.Enquiry;
import com.org.counsellorapp.repository.CounsellorRepository;
import com.org.counsellorapp.repository.CourseRepository;
import com.org.counsellorapp.repository.EnquiryRepository;
import com.org.counsellorapp.service.EnquiryService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class EnquiryServiceImpl implements EnquiryService {

    @Autowired
    public CounsellorRepository counsellorRepo;

    @Autowired
    public EnquiryRepository enquiryRepo;

    @Autowired
    public CourseRepository courseRepo;

    @Override
    public boolean addEnquiry(EnquiryDto enquiryDto, Integer counsellorId) {

        Enquiry enquiry = new Enquiry();

        // copying DTO obj to entity obj
        BeanUtils.copyProperties(enquiryDto, enquiry);

        Course course = courseRepo.findById(enquiryDto.getCourseId()).orElseThrow();
        Counsellor counsellor = counsellorRepo.findById(counsellorId).orElseThrow();

        // association mapping
        enquiry.setCourse(course);
        enquiry.setCounsellor(counsellor);

        Enquiry savedEnquiry = enquiryRepo.save(enquiry);
        if (savedEnquiry.getEnquiryId() != null) {
            return true;
        }
        return false;
    }

    @Override
    public List<Enquiry> getAllEnquiries(Integer counsellorId) {

        // Fetch all enquiries of logged-in counsellor
        List<Enquiry> allEnquiries = enquiryRepo.findByCounsellorCounsellorId(counsellorId);
        return allEnquiries;
    }

    @Override
    public List<Enquiry> getEnquiriesWithFilter(EnqFilterRequestDto enqFilterRequestDto, Integer counsellorId) {

        Enquiry enquiry = new Enquiry();

        //going query by example concept
        if (enqFilterRequestDto.getClassMode() != null && !enqFilterRequestDto.getClassMode().equals("")) {
            enquiry.setClassMode(enqFilterRequestDto.getClassMode());
        }

        if (enqFilterRequestDto.getEnquiryStatus() != null && !enqFilterRequestDto.getEnquiryStatus().equals("")) {
            enquiry.setEnquiryStatus(enqFilterRequestDto.getEnquiryStatus());
        }

        if (enqFilterRequestDto.getCourseId() != null && enqFilterRequestDto.getCourseId() > 0) {
            Course course = courseRepo.findById(enqFilterRequestDto.getCourseId()).orElseThrow();
            enquiry.setCourse(course);
        }

        Counsellor counsellor = counsellorRepo.findById(counsellorId).orElseThrow();
        enquiry.setCounsellor(counsellor);

        List<Enquiry> allEnquiriesByFilter = enquiryRepo.findAll(Example.of(enquiry));
        //Example.of is a data JPA concept, whatever the entity we are passing in the Example it will check what data
        //is available in the entity based on that it will prepare the query with the condition
        //if we simply use findAll method, it is going to retrieve all the records from the database

        return allEnquiriesByFilter;
    }

    @Override
    public EnquiryDto editEnquiry(Integer enqId) {

        Enquiry enquiry = enquiryRepo.findById(enqId).orElseThrow();

        EnquiryDto enquiryDto = new EnquiryDto();
        BeanUtils.copyProperties(enquiry, enquiryDto);

        enquiryDto.setCourseId(enquiry.getCourse().getCourseId());
        return enquiryDto;
    }

    @Override
    public boolean updateEnquiry(EnquiryDto enquiryDto) {
        Enquiry enquiry = enquiryRepo.findById(enquiryDto.getEnquiryId()).orElseThrow();

        enquiry.setClassMode(enquiryDto.getClassMode());
        enquiry.setEnquiryStatus(enquiryDto.getEnquiryStatus());
        enquiry.setStudentName(enquiryDto.getStudentName());
        enquiry.setStudentPhone(enquiryDto.getStudentPhone());
        enquiry.setCourse(courseRepo.findById(enquiryDto.getCourseId()).orElseThrow());

        enquiryRepo.save(enquiry);

        return true;
    }
}
