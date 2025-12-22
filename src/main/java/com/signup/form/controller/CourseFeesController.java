package com.signup.form.controller;

import com.signup.form.multiblebeans.CourseFeePayment;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class CourseFeesController {
    private CourseFeePayment courseFeePayment;

    @GetMapping("/checkAmbiguity")
    public ResponseEntity<String> checkAmbiguity(){
        String msg = courseFeePayment.pay();  // ambiguity occurs and will solve that by making @priority
        return ResponseEntity.ok(msg);
    }

    @GetMapping("/hello")
    public String helloWorld(){
        return "Welcome Bharat";
    }
}
