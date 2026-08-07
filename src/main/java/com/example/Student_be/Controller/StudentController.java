package com.example.Student_be.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Student_be.Model.Student;
import com.example.Student_be.Service.StudentService;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/student")
public class StudentController {
    @Autowired
    private StudentService studentser;

    @PostMapping("/addDetails")
    public String addDetails(@RequestBody Student s) {
        return studentser.addStudent(s);
    }

    @GetMapping("/getDetails")
    public List<Student> getDetails() {
        return studentser.getAllStudents();
    }

    @DeleteMapping("/deleteDetails/{studentid}")
    public String deleteDetail(@PathVariable Integer studentid) {
        return studentser.deleteStudentId(studentid);
    }

    @PutMapping("/updateDetails/{studentid}")
    public String updateDetails(@PathVariable Integer studentid, @RequestBody Student s) {
        return studentser.updateStudent(studentid, s);
    }

    @GetMapping("/getStudentId/{studentid}")
    public Student getDetailsById(@PathVariable Integer studentid) {
        return studentser.showStudentId(studentid);
    }
}