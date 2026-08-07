package com.example.Student_be.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Student_be.Model.Course;
import com.example.Student_be.Model.Student;
import com.example.Student_be.Repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepo;
    @Autowired
    private CourseService courseRepo;

   public String addStudent(Student s) {
        if (s.getCourse() == null || s.getCourse().getCourseId() == null) {
            throw new IllegalArgumentException("Course id is required to add a student.");
        }

        Course course = courseRepo.findById(s.getCourse().getCourseId())
            .orElseThrow(() -> new RuntimeException("Course not found"));

        s.setCourse(course);
        studentRepo.save(s);

        return "Student added successfully";
    }

    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }

    public String deleteStudentId(Integer studentid) {
        studentRepo.deleteById(studentid);
        return "successful deleted";
    }

    public String updateStudent(Integer studentid, Student s) {
        Optional<Student> temp = studentRepo.findById(studentid);

        if (temp.isPresent()) {
            Student existing = temp.get();

            existing.setStudentName(s.getStudentName());
            existing.setFatherName(s.getFatherName());
            existing.setMotherName(s.getMotherName());
            existing.setPhoneNumber(s.getPhoneNumber());
            existing.setFatherNumber(s.getFatherNumber());
            existing.setMailId(s.getMailId());
            existing.setAddress(s.getAddress());

            studentRepo.save(existing);
            return "Updated successfully";
        } else {
            return "Student not found";
        }
    }

    public Student showStudentId(Integer studentid)
    {
        return studentRepo.findById(studentid).orElse(null);
    }
}
