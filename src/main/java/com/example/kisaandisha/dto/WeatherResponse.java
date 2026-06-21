package com.example.kisaandisha.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WeatherResponse {

    private Double temperature;
    private Integer humidity;
    private Double windSpeed;
    private String description;
    private String city;
}