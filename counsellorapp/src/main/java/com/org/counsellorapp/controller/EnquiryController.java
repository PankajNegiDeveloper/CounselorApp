package com.org.counsellorapp.controller;

import com.org.counsellorapp.dto.EnqFilterRequestDto;
import com.org.counsellorapp.dto.EnquiryDto;
import com.org.counsellorapp.entity.Enquiry;
import com.org.counsellorapp.service.CourseService;
import com.org.counsellorapp.service.EnquiryService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class EnquiryController {

    @Autowired
    private EnquiryService enquiryService;

    @Autowired
    private CourseService courseService;

    @GetMapping("/enquiry")
    public String loadEnquiryForm(Model model) {
        model.addAttribute("enquiryDto", new EnquiryDto());
        model.addAttribute("courses", courseService.getCourses());
        return "add-enquiry";
    }

    @PostMapping("/enquiry")
    public String addEnquiry(EnquiryDto enquiryDto, Model model, HttpServletRequest request) {

        String smsg = null;

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("CID") == null) {
            return "redirect:/login";
        }
        Integer counsellorId = (Integer) session.getAttribute("CID");

        boolean isSaved = enquiryService.addEnquiry(enquiryDto, counsellorId);

        if (enquiryDto.getEnquiryId() != null) {
            smsg = "Enquiry updated successfully!";
        } else {
            smsg = "Enquiry added successfully!";
        }

        if (isSaved) {
            model.addAttribute("smsg", smsg);
        } else {
            model.addAttribute("emsg", "Failed to add enquiry.");
        }

        model.addAttribute("courses", courseService.getCourses());
        model.addAttribute("enquiryDto", new EnquiryDto());
        return "add-enquiry";
    }

    @GetMapping("/view-enquiries")
    public String viewEnquiries(Model model, HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("CID") == null) {
            return "redirect:/login";
        }
        Integer counsellorId = (Integer) session.getAttribute("CID");

        List<Enquiry> allEnquiries = enquiryService.getAllEnquiries(counsellorId);

        model.addAttribute("enquiries", allEnquiries);
        model.addAttribute("courses", courseService.getCourses());
        model.addAttribute("filter", new EnqFilterRequestDto());
        return "view-enquiries";
    }

    @GetMapping("/editEnquiry")
    public String editEnquiry(@RequestParam Integer enquiryId, Model model, HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("CID") == null) {
            return "redirect:/login";
        }

        EnquiryDto enquiryDto = enquiryService.editEnquiry(enquiryId);
        model.addAttribute("enquiryDto", enquiryDto);
        model.addAttribute("courses", courseService.getCourses());
        return "edit-enquiry";
    }

    @PostMapping("/updateEnquiry")
    public String updateEnquiry(EnquiryDto enquiryDto, Model model, HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("CID") == null) {
            return "redirect:/login";
        }

        boolean isUpdated = enquiryService.updateEnquiry(enquiryDto);

        if (isUpdated) {
            model.addAttribute("smsg", "Enquiry updated successfully!");
        } else {
            model.addAttribute("emsg", "Failed to update enquiry.");
        }

        model.addAttribute("enquiryDto", enquiryDto);
        model.addAttribute("courses", courseService.getCourses());
        return "edit-enquiry";
    }

    @PostMapping("/filterEnquiries")
    public String filterEnquiries(@ModelAttribute("filter") EnqFilterRequestDto filter, Model model, HttpServletRequest request) {
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("CID") == null) {
            return "redirect:/login";
        }

        Integer counsellorId = (Integer) session.getAttribute("CID");

        List<Enquiry> filteredEnquiries = enquiryService.getEnquiriesWithFilter(filter, counsellorId);

        model.addAttribute("enquiries", filteredEnquiries);
        model.addAttribute("courses", courseService.getCourses());
        model.addAttribute("filter", filter);
        return "view-enquiries";
    }
}
