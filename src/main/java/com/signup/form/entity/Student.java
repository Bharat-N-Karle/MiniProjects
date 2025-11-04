package com.signup.form.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "StudentDataFromExcel")
public class Student {

    @Id
    private Integer studentId;
    private String studentName;
    private String studentDesc;
    private String studentAddress;
    private Integer studentAge;
}
