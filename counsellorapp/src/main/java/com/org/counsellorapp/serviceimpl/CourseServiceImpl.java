package com.org.counsellorapp.serviceimpl;

import com.org.counsellorapp.dto.CourseDto;
import com.org.counsellorapp.entity.Course;
import com.org.counsellorapp.repository.CourseRepository;
import com.org.counsellorapp.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    CourseRepository courseRepo;
    
    @Override
    public List<Course> getCourses() {

        List<Course> allCourses = courseRepo.findAll();
        return allCourses;
    }
}
