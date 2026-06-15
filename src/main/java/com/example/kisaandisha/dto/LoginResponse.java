package com.example.kisaandisha.dto;

import lombok.Data;

@Data
public class LoginResponse {
    private Long id;
    private String fullName;
    private String mobileNumber;

    public LoginResponse() {
    }

    public LoginResponse(Long id,
                         String fullName,
                         String mobileNumber) {

        this.id = id;
        this.fullName = fullName;
        this.mobileNumber = mobileNumber;
    }
}
