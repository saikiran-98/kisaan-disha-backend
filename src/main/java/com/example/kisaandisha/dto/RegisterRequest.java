package com.example.kisaandisha.dto;

import lombok.Data;

@Data
public class RegisterRequest {

    private String fullName;

    private String mobileNumber;

    private String password;

    private String village;

    private String district;

    private String state;

    private String preferredLanguage;
}