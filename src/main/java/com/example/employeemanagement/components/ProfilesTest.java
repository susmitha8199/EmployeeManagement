package com.example.employeemanagement.components;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class ProfilesTest {
    @Autowired
    private Environment env;

    @PostConstruct
    public void logProfile() {
        System.out.println("Active Profile: " + Arrays.toString(env.getActiveProfiles()));
    }
}

