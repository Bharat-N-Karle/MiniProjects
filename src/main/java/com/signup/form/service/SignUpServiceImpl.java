package com.signup.form.service;

import com.signup.form.dto.SignUpDto;
import com.signup.form.entity.SignUp;
import com.signup.form.mapper.MapperClass;
import com.signup.form.repository.SignUpRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@AllArgsConstructor
@Service
public class SignUpServiceImpl implements SignUpService{

    private SignUpRepository signUpRepository;
    private MapperClass mapperClass;
    private static final String STORAGE_DIRECTORY="C:\\Users\\Dell\\OneDrive\\Desktop\\API_TESTING";

    @Override
    public void saveLogin(SignUpDto signUpDto) {
        SignUp signUp = mapperClass.toSignUp(signUpDto);
        signUpRepository.save(signUp);
    }

    @Override
    public List<SignUpDto> getDetails() {
        List<SignUp>list = signUpRepository.findAll();
        return list.stream()
                .map(mapperClass::signUpDto)
                .toList();
    }

    @Override
    public void saveUploadedFile(MultipartFile file) throws IOException {
        if(file == null){
            throw new RuntimeException("uploaded file is null");
        }
            var targetFile = new File(STORAGE_DIRECTORY + File.separator + file.getOriginalFilename());
        if(!Objects.equals(targetFile.getParent(),STORAGE_DIRECTORY)){
            throw new SecurityException("unsupported file name");
        }
        Files.copy(file.getInputStream(), targetFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
    }
}
