package com.signup.form.dto;

import com.signup.form.annotation.MyOwnCustom;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@MyOwnCustom(name = "StudentDtoClass") //custom annotation
public class StudentDto {
    private Integer studentId;
    private String studentName;
    private String studentDesc;
    private String studentAddress;
    private Integer studentAge;
}
