package com.example.Student_be.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Student_be.Repository.CourseRepository;
import com.example.Student_be.Repository.StudentRepository;

@Service
public class DashboardService {

    @Autowired
    private StudentRepository studentRepo;

    @Autowired
    private CourseRepository courseRepo;

    // 🔹 Get all dashboard stats
    public Map<String, Long> getStats() {
        Map<String, Long> stats = new HashMap<>();

        // ✅ Direct DB count (fast)
        long totalStudents = studentRepo.count();
        long totalCourses = courseRepo.count();

        // ⚠️ Instructor count (since it's a String → workaround)
        long instructors = courseRepo.findAll().stream()
                .map(c -> c.getHandleStaff())
                .filter(Objects::nonNull)
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .distinct()
                .count();

        stats.put("totalStudents", totalStudents);
        stats.put("totalCourses", totalCourses);
        stats.put("instructors", instructors);
        stats.put("enrollments", totalStudents); // same as students (for now)

        return stats;
    }

    // 🔹 Get students per course (for chart)
    public List<Map<String, Object>> getCourseStats() {

        List<Object[]> data = studentRepo.getStudentCountPerCourse();

        List<Map<String, Object>> result = new ArrayList<>();

        for (Object[] row : data) {
            Map<String, Object> map = new HashMap<>();
            map.put("courseName", row[0]);
            map.put("studentCount", row[1]);
            result.add(map);
        }

        return result;
    }
}