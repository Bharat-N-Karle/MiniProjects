package com.signup.form.multiblebeans;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class ScienceCourseFee implements CourseFeePayment{
    @Override
    public String pay() {
        return "Fees from students of ScienceCourseFee";
    }
}
