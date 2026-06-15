package com.example.kisaandisha.dto;

import lombok.Data;

@Data
public class FarmerQueryRequest {

    private Long userId;

    private String cropName;

    private String question;

    private String imageUrl;
}