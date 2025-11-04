package com.signup.form.exception;

public class StudentNotFoundException extends RuntimeException{
    public StudentNotFoundException() {
        super("Student Not found");
    }

    public StudentNotFoundException(String message) {
        super(message);
    }
}
