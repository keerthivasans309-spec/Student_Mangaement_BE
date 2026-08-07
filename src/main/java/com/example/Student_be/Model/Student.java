package com.example.Student_be.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Table
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer StudentId;
    private String StudentName;
    private String FatherName;
    private String MotherName;
    private String PhoneNumber;
    private String FatherNumber;
    private String MailId;
    private String Address;
 
    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;
}
