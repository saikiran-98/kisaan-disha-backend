package com.example.kisaandisha.controllers;
import com.example.kisaandisha.dto.WeatherResponse;
import com.example.kisaandisha.enities.Users;
import com.example.kisaandisha.services.WeatherService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/weather")
@RequiredArgsConstructor
public class WeatherController {

    private final WeatherService weatherService;

    @GetMapping
    public WeatherResponse getWeather(
            @RequestParam(
                    defaultValue = "Hyderabad")
            String city) {

        return weatherService.getWeather(city);
    }

    @GetMapping("/user/{userId}")
    public WeatherResponse getWeatherByUser(
            @PathVariable Integer userId) {
        return weatherService.getWeatherByUser(userId);
    }
}
