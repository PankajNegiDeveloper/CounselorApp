package com.org.counsellorapp.repository;

import com.org.counsellorapp.entity.Enquiry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EnquiryRepository extends JpaRepository<Enquiry, Integer> {
//    public List<Enquiry> findByCounsellorId(Integer counsellorId);
    // Select * from enquiry table where counsellorId = ?
    public List<Enquiry> findByCounsellorCounsellorId(Integer counsellorId);
}
