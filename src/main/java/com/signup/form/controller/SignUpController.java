package com.signup.form.controller;

import com.signup.form.dto.SignUpDto;
import com.signup.form.service.SignUpService;
import com.signup.form.service.SignUpServiceImpl;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

@RestController
@RequestMapping("/app")
@AllArgsConstructor
public class SignUpController {

    private SignUpService signUpServiceImpl;
    private static final Logger log = Logger.getLogger(SignUpController.class.getName());
    @PostMapping("/signup")
    public ResponseEntity<String> addSignUp(@RequestBody SignUpDto signUpDto){
        signUpServiceImpl.saveLogin(signUpDto);
        return ResponseEntity.ok("Sign up Successfully");
    }

    @GetMapping("/users")
    public ResponseEntity<List<SignUpDto>> getDetails(){
        List<SignUpDto> signUpDto = signUpServiceImpl.getDetails();
        if(signUpDto.isEmpty()){
            ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(signUpDto);
    }
    @PostMapping("/upload-file")
    public boolean saveFile(@RequestParam("file") MultipartFile file)  {
        try {
            signUpServiceImpl.saveUploadedFile(file);
            return true;
        } catch (IOException e) {
            log.log(Level.SEVERE, "Exception occurred during upload", e);
        }
        return false;
    }
}
