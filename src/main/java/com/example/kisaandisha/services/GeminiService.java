package com.example.kisaandisha.services;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class GeminiService {


    @Value("${gemini.api.key}")
    private String apiKey;

    private final WebClient.Builder webClientBuilder;


   /* public String getAdvice(String question) {

        String url =
                "https://generativelanguage.googleapis.com/v1beta/models/gemini-pro:generateContent?key="
                        + apiKey;

        Map<String, Object> requestBody = Map.of(
                "contents",
                new Object[]{
                        Map.of(
                                "parts",
                                new Object[]{
                                        Map.of(
                                                "text",
                                                "You are an agriculture expert. Answer briefly: "
                                                        + question
                                        )
                                }
                        )
                }
        );
        try {
            return webClientBuilder
                    .build()
                    .post()
                    .uri(url)
                    .contentType(MediaType.APPLICATION_JSON)
                    .bodyValue(requestBody)
                    .retrieve()
                    .bodyToMono(String.class)
                   *//* .onErrorReturn(
                            "AI service temporarily unavailable")*//*
                    .block();
        } catch (Exception e) {
            e.printStackTrace();

            return e.getMessage();
            //return "AI service temporarily unavailable";
        }


    }*/

    public String getAdvice(String question) {

        String url =
                "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash:generateContent?key="
                        + apiKey;

        Map<String, Object> requestBody =
                Map.of(
                        "contents",
                        List.of(
                                Map.of(
                                        "parts",
                                        List.of(
                                                Map.of(
                                                        "text",
                                                        question
                                                )
                                        )
                                )
                        )
                );

        try {

            return webClientBuilder
                    .build()
                    .post()
                    .uri(url)
                    .contentType(MediaType.APPLICATION_JSON)
                    .bodyValue(requestBody)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

        } catch (Exception e) {

            e.printStackTrace();

            return e.getMessage();
        }
    }
}
