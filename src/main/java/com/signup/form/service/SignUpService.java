package com.signup.form.service;

import com.signup.form.dto.SignUpDto;
import com.signup.form.entity.SignUp;
import com.signup.form.repository.SignUpRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public interface SignUpService {
    void saveLogin(SignUpDto signUpDto);

    List<SignUpDto> getDetails();

    void saveUploadedFile(MultipartFile file) throws IOException;
}
