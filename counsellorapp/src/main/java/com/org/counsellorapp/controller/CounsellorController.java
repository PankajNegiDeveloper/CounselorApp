package com.org.counsellorapp.controller;

import com.org.counsellorapp.dto.DashboardResponseDto;
import com.org.counsellorapp.entity.Counsellor;
import com.org.counsellorapp.service.CounsellorService;
import com.org.counsellorapp.service.EnquiryService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class CounsellorController {

    @Autowired
    private CounsellorService counsellorService;

    @Autowired
    private EnquiryService enquiryService;

    @GetMapping("/register")
    public String registerForm(Model model) {
        //Model is used to pass data from controller to view (UI)
        model.addAttribute("counsellor", new Counsellor());
        //we are sending new counsellor objet to the UI in order to do the form binding
        return "register";
    }

    @PostMapping("/register")
    public String handleRegister(Counsellor counsellor, Model model) {

        boolean savedCounsellor = counsellorService.saveCounsellor(counsellor);

        if (savedCounsellor) {
            model.addAttribute("smsg", "Counsellor Registered Successfully");
        } else {
            model.addAttribute("emsg", "Counsellor Registration Failed");
        }

        return "register";
    }

    @GetMapping("/")
    public String loginForm(Model model) {
        //just to display the login page
        model.addAttribute("counsellor", new Counsellor());
        return "login";
    }

    @PostMapping("/login")
    public String handleLogin(Counsellor counsellor, Model model, HttpServletRequest request) {

        Counsellor loggedInCouncellor = counsellorService.loginCounsellor(counsellor.getCounsellorEmail(), counsellor.getCounsellorPwd());

        if (loggedInCouncellor != null) {
            HttpSession session = request.getSession();
            //id will be strored the session and will be used redirected to dashboard
            session.setAttribute("CID", loggedInCouncellor.getCounsellorId());
            return "redirect:dashboard";
        } else {
            model.addAttribute("emsg", "Invalid Credentials");
            return "login";
        }
    }

    @GetMapping("/dashboard")
    public String buildDashboard(Model model, HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("CID") == null) {
            return "redirect:/";
        }

        //Retrieve the id from the session
        Integer counsellorId = (Integer) session.getAttribute("CID");

        //Get dashboard data based on id
        DashboardResponseDto dashboardInfo = counsellorService.getDashboardData(counsellorId);

        //sending the dashboard data (object) to the dashboard page(UI) using model object
        model.addAttribute("dashboardInfo", dashboardInfo);

        //returning dashboard page
        return "dashboard"; //dashboard is the viewpage name
    }

    @GetMapping("/logout")
    public String logout(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        return "redirect:/"; //redirecting the req to login page
    }
}
