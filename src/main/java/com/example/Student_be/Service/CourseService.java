package com.example.Student_be.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Student_be.Model.Course;
import com.example.Student_be.Repository.CourseRepository;

@Service
public class CourseService {
    @Autowired
    private CourseRepository repo;

    public String addCourse(Course course) {
        repo.save(course);
        return "Course added successfully";
    }

    public List<Course> getCourse() {
        return repo.findAll();
        // List<Course> temp=new ArrayList<>();
        // l.get
    }

    public Optional<Course> findById(Integer courseId) {
        return repo.findById(courseId);
    }

    public List<Course> getUpcomingCourses() {
        List<Course> courses = repo.findByStatus("UPCOMING");

        Map<String, Course> uniqueCourses = new LinkedHashMap<>();

        for (Course c : courses) {
            uniqueCourses.put(c.getCourseName(), c); // keeps only one per name
        }

        return new ArrayList<>(uniqueCourses.values());
    }
}
