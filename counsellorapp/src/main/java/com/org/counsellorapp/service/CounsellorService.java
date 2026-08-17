package com.org.counsellorapp.service;

import com.org.counsellorapp.dto.DashboardResponseDto;
import com.org.counsellorapp.entity.Counsellor;

public interface CounsellorService {

    public boolean saveCounsellor(Counsellor counsellor);

    public Counsellor loginCounsellor(String email, String password);

    public DashboardResponseDto getDashboardData(Integer counsellorId);
}
