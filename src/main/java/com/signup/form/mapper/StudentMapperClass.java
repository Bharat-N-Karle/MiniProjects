package com.signup.form.mapper;

import com.signup.form.dto.StudentDto;
import com.signup.form.entity.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentMapperClass {

    public Student toStudent(StudentDto studentDto){
        Student student = new Student();
        student.setStudentId(studentDto.getStudentId());
        student.setStudentName(studentDto.getStudentName());
        student.setStudentDesc(studentDto.getStudentDesc());
        student.setStudentAddress(studentDto.getStudentAddress());
        student.setStudentAge(studentDto.getStudentAge());
        return student;
    }

    public StudentDto toStudentDto(Student student){
        StudentDto studentDto = new StudentDto();
        studentDto.setStudentId(student.getStudentId());
        studentDto.setStudentName(student.getStudentName());
        studentDto.setStudentDesc(student.getStudentDesc());
        studentDto.setStudentAddress(student.getStudentAddress());
        studentDto.setStudentAge(student.getStudentAge());
        return studentDto;
    }
}
