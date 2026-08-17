package com.org.counsellorapp.serviceimpl;

import com.org.counsellorapp.dto.CounsellorDto;
import com.org.counsellorapp.dto.DashboardResponseDto;
import com.org.counsellorapp.entity.Counsellor;
import com.org.counsellorapp.entity.Enquiry;
import com.org.counsellorapp.repository.CounsellorRepository;
import com.org.counsellorapp.repository.EnquiryRepository;
import com.org.counsellorapp.service.CounsellorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CounsellorServiceImpl implements CounsellorService {

    @Autowired
    public CounsellorRepository counsellorRepo;

    @Autowired
    public EnquiryRepository enquiryRepo;

    @Override
    public boolean saveCounsellor(Counsellor counsellor) {

        Counsellor savedCounsellor = counsellorRepo.save(counsellor);
        if (savedCounsellor.getCounsellorId() != null) {
            return true;
        }
        return false;
    }

    @Override
    public Counsellor loginCounsellor(String email, String password) {
        Optional<Counsellor> councellor = counsellorRepo.findByCounsellorEmailAndCounsellorPwd(email, password);
//                .orElseThrow(() -> new ResourceNotFoundException("Counsellor not found with email and pwd: " + email + " and " +pwd));
        if (councellor.isPresent()) {
            return councellor.get();
        }
        return null;
    }

    @Override
    public DashboardResponseDto getDashboardData(Integer counsellorId) {
        List<Enquiry> enqList = enquiryRepo.findByCounsellorCounsellorId(counsellorId);
        int totalEnqCount = enqList.size();
        //this is going to give us Map
        Map<String, Long> statusWiseCount = enqList.stream().collect(Collectors.groupingBy(Enquiry::getEnquiryStatus, Collectors.counting()));
        int newEnquiries = statusWiseCount.getOrDefault("NEW", 0L).intValue();
        int enrolledEnquiries = statusWiseCount.getOrDefault("ENROLLED", 0L).intValue();
        int lostEnquiries = statusWiseCount.getOrDefault("LOST", 0L).intValue();

        DashboardResponseDto dto = new DashboardResponseDto();
        dto.setTotalEnquiries(totalEnqCount);
        dto.setNewEnquiries(newEnquiries);
        dto.setEnrolledEnquiries(enrolledEnquiries);
        dto.setLostEnquiries(lostEnquiries);

        return dto;
    }
}
