package com.example.Student_be.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.Student_be.Model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
    @Query("SELECT s.course.courseName, COUNT(s) FROM Student s GROUP BY s.course.courseName")
    List<Object[]> getStudentCountPerCourse();
}
