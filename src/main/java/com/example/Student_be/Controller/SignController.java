package com.example.Student_be.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Student_be.Model.Sign;
import com.example.Student_be.Service.SignService;
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/sign")
public class SignController {
    @Autowired
    private SignService ser;

    @PostMapping("/up")
    public String signupuser(@RequestBody Sign s) throws Exception {
        return ser.signUpUser(s);
    }

    @PostMapping("/in")
    public String signInUser(@RequestBody Sign s) throws Exception {
        return ser.signInuser(s);
    }
    
}