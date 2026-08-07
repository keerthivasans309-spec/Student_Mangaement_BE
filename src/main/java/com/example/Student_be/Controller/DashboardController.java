package com.example.Student_be.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.Student_be.Service.DashboardService;

@RestController
@CrossOrigin
@RequestMapping("/dashboard")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    // 🔹 API → /dashboard/stats
    @GetMapping("/stats")
    public Map<String, Long> getStats() {
        return dashboardService.getStats();
    }

    // 🔹 API → /dashboard/course-stats
    @GetMapping("/course-stats")
    public List<Map<String, Object>> getCourseStats() {
        return dashboardService.getCourseStats();
    }
}