package com.signup.form.service;

import com.signup.form.dto.StudentDto;
import com.signup.form.entity.Student;
import com.signup.form.repository.StudentRepository;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Component
public interface StudentService {

    void saveToData(MultipartFile multipartFile);

    List<StudentDto> getFromData();

    StudentDto getStudentById(Integer Id);

}
