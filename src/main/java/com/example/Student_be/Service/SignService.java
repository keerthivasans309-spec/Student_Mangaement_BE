package com.example.Student_be.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Student_be.Model.Sign;
import com.example.Student_be.Repository.SignRepository;

@Service
public class SignService {
   @Autowired
   private SignRepository repo;

   public String signUpUser(Sign s) throws Exception {
      if (s == null) {
         throw new Exception("invalid input");
      }

      repo.save(s);
      return "successful added";
   }

   public String signInuser(Sign s) throws Exception {
      if(s==null){
         throw new Exception("invalid input");
      }
      Optional<Sign> opt = repo.findByUsernameAndPassword(s.getUsername(), s.getPassword());

      if (opt.isPresent()) 
         {
         return "Login successful";
      } else {
         throw new Exception("Invalid username or password");
      }
   }
}