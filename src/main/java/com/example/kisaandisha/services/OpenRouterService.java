package com.example.kisaandisha.services;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class OpenRouterService {

    @Value("${openrouter.api.key}")
    private String apiKey;

    private final WebClient.Builder webClientBuilder;

    public String getAdvice(String question) {

        String url = "https://openrouter.ai/api/v1/chat/completions";

        Map<String, Object> requestBody =
                Map.of(
                        "model",
                        "openai/gpt-3.5-turbo",

                        "messages",
                        List.of(
                                Map.of(
                                        "role", "user",
                                        "content",
                                        """
                                                You are an expert Indian agriculture advisor.
                                                     Return ONLY valid JSON.
                                                     Required fields:
                                                     - problem
                                                     - advice
                                                     - recommendation
                                                     - severity
                                                                {
                                                               "problem":"",
                                                               "advice":"",
                                                               "recommendation":"",
                                                               "severity":""
                                                                }
                                                                                
                                                Question:
                                                """
                                                + question
                                )
                        )
                );

        try {

            String response =  webClientBuilder
                    .build()
                    .post()
                    .uri(url)
                    .header(HttpHeaders.AUTHORIZATION,
                            "Bearer " + apiKey)
                    .contentType(MediaType.APPLICATION_JSON)
                    .bodyValue(requestBody)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

            ObjectMapper objectMapper =
                    new ObjectMapper();

            JsonNode root =
                    objectMapper.readTree(response);

            return root
                    .get("choices")
                    .get(0)
                    .get("message")
                    .get("content")
                    .asText();

        } catch (Exception e) {

            e.printStackTrace();

            return e.getMessage();
        }
    }
}