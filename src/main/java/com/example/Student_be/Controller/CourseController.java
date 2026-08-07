package com.example.Student_be.Controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Student_be.Model.Course;
import com.example.Student_be.Service.CourseService;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/course")
public class CourseController {
    @Autowired
    private CourseService courseser;

    @PostMapping("/addcourse")
    public String addCourse(@RequestBody Course course) {
        return courseser.addCourse(course);
        // return "Course added successfully";
    }

    @GetMapping("/getCourse")
    public List<Course> getCourse() {
        return courseser.getCourse();
    }

    @GetMapping("/upcoming")
    public List<Course> getUpcomingCourses() {
        return courseser.getUpcomingCourses();
    }

    @GetMapping("/student-count")
public List<Map<String, Object>> getStudentCountPerCourse() {

    List<Course> courses = courseser.getCourse(); // use service
    List<Map<String, Object>> result = new ArrayList<>();

    for (Course c : courses) {
        Map<String, Object> map = new HashMap<>();

        map.put("name", c.getCourseName());

        // TEMP FAKE DATA
        map.put("students", new Random().nextInt(50));

        result.add(map);
    }

    return result;
}

}
