package com.example.Student_be.Repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Student_be.Model.Course;
@Repository
public interface CourseRepository extends JpaRepository<Course, Integer> {

    List<Course> findByStatus(String status);

}
