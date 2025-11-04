package com.signup.form.multiblebeans;

import jakarta.annotation.Priority;
import org.springframework.stereotype.Service;

@Service
public class CommerceCourseFee implements CourseFeePayment{
    @Override
    public String pay() {
        return "Fees from students of CommerceCourseFee";
    }
}
