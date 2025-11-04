package com.signup.form.service;

import com.signup.form.Helper.StudentHelper;
import com.signup.form.dto.StudentDto;
import com.signup.form.entity.Student;
import com.signup.form.exception.StudentNotFoundException;
import com.signup.form.mapper.StudentMapperClass;
import com.signup.form.repository.StudentRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
@AllArgsConstructor
public class StudentServiceImpl implements StudentService{

    private StudentRepository studentRepository;
    private StudentMapperClass studentMapperClass;
    private StudentHelper studentHelper;

    @Override
    public void saveToData(MultipartFile multipartFile) {
        try {
            List<StudentDto> studentsDto = studentHelper.convertToListOfStudentDto(multipartFile.getInputStream());
            List<Student> studentList = studentsDto.stream().map(studentDto -> new Student(
                    studentDto.getStudentId(),
                    studentDto.getStudentName(),
                    studentDto.getStudentAddress(),
                    studentDto.getStudentDesc(),
                    studentDto.getStudentAge()
            )).toList();
            studentRepository.saveAll(studentList);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<StudentDto> getFromData() {
        List<Student> students = studentRepository.findAll();
        return students.stream().map(student -> new StudentDto(
                student.getStudentId(),
                student.getStudentName(),
                student.getStudentAddress(),
                student.getStudentDesc(),
                student.getStudentAge()
        )).toList();
    }

    @Override
    public StudentDto getStudentById(Integer id){
        Student student = studentRepository.findById(id)
                .orElseThrow(()-> new StudentNotFoundException("Student with the above Id not Found")); //custom Exception which extends RuntimeException class
        return studentMapperClass.toStudentDto(student);
    }
}
