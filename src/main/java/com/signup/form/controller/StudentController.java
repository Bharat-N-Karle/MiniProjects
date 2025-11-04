package com.signup.form.controller;

import com.signup.form.Helper.StudentHelper;
import com.signup.form.dto.StudentDto;
import com.signup.form.service.StudentServiceImpl;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

@RestController
@RequestMapping("/excel")
@AllArgsConstructor
public class StudentController {
    private final StudentServiceImpl studentServiceImpl;
    private StudentHelper studentHelper;

    @PostMapping("/excelTo")
    public ResponseEntity<String> saveExcelToData(@RequestParam("file") MultipartFile multipartFile){
        if(studentHelper.checkExcelFormat(multipartFile)){
            studentServiceImpl.saveToData(multipartFile);
            return ResponseEntity.ok("Data saved successfully");
        }
        else {
            return ResponseEntity.badRequest().body("❌ Please upload a valid Excel file (.xls or .xlsx)");
        }
    }

    @GetMapping("/fetchExcel")
    public ResponseEntity<List<StudentDto>> getData(){
        List<StudentDto> list = studentServiceImpl.getFromData();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/studentById/{id}")
    public ResponseEntity<StudentDto> getStudent(@PathVariable("id") Integer id){
        StudentDto studentDto = studentServiceImpl.getStudentById(id);
        return ResponseEntity.ok(studentDto);
    }
}
