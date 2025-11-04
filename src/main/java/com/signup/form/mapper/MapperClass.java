package com.signup.form.mapper;

import com.signup.form.dto.SignUpDto;
import com.signup.form.entity.SignUp;
import org.springframework.stereotype.Component;

@Component
public class MapperClass {

    public SignUp toSignUp(SignUpDto signUpDto){
        SignUp signUp = new SignUp();
        signUp.setUserName(signUpDto.getUserName());
        signUp.setPassword(signUpDto.getPassword());
        return signUp;
    }

    public SignUpDto signUpDto(SignUp signUp){
        SignUpDto signUpDto = new SignUpDto();
        signUpDto.setUserName(signUp.getUserName());
        signUpDto.setPassword(signUp.getPassword());
        return signUpDto;
    }
}
