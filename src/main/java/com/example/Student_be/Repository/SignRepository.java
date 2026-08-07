package com.example.Student_be.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Student_be.Model.Sign;

@Repository
public interface SignRepository extends JpaRepository<Sign,Integer>{

    Optional<Sign> findByUsernameAndPassword(String  username, String password);

}