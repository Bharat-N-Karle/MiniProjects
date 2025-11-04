package com.signup.form.immutableClass;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public final class StudentCustomImmutableClass {
    private final String name;
    private final String address;
    private final String city;
    private final Integer age;
}
