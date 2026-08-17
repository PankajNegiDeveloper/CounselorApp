package com.org.counsellorapp.dto;

import lombok.Data;

@Data
public class EnqFilterRequestDto {

    private String classMode;

    private Integer courseId;

    private String enquiryStatus;
}
