package com.example.kisaandisha.services;

import com.example.kisaandisha.dto.WeatherResponse;
import com.example.kisaandisha.enities.Users;
import com.example.kisaandisha.repositories.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class WeatherService {


    @Value("${openweather.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate =
            new RestTemplate();

    private final UserRepo userRepo;

    public WeatherResponse getWeather(String city) {

        String url =
                "https://api.openweathermap.org/data/2.5/weather?q="
                        + city
                        + "&units=metric&appid="
                        + apiKey;

        Map<String, Object> response =
                restTemplate.getForObject(
                        url,
                        Map.class);

        Map<String, Object> main =
                (Map<String, Object>)
                        response.get("main");

        Map<String, Object> wind =
                (Map<String, Object>)
                        response.get("wind");

        List<Map<String, Object>> weatherList =
                (List<Map<String, Object>>)
                        response.get("weather");

        Map<String, Object> weather =
                weatherList.get(0);

        return new WeatherResponse(
                ((Number) main.get("temp"))
                        .doubleValue(),

                ((Number) main.get("humidity"))
                        .intValue(),

                ((Number) wind.get("speed"))
                        .doubleValue(),

                weather.get("description")
                        .toString(),

                response.get("name")
                        .toString()
        );
    }



    public WeatherResponse getWeatherByUser(Integer userId) {
        try {
            Users user =
                    userRepo.findById(Long.valueOf(userId))
                            .orElseThrow(() ->
                                    new RuntimeException("User not found"));
            String district = user.getDistrict();
            if (district == null || district.isBlank()) {
                district = "Hyderabad";
            }
            return getWeather(district);
        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }
}
