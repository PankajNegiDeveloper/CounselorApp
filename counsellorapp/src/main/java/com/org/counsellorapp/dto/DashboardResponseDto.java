package com.org.counsellorapp.dto;

import lombok.Data;

@Data
public class DashboardResponseDto {

    private int totalEnquiries;
    private int newEnquiries;
    private int enrolledEnquiries;
    private int lostEnquiries;
}
