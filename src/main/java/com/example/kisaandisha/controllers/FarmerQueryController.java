package com.example.kisaandisha.controllers;


import com.example.kisaandisha.dto.AiResponseDTO;
import com.example.kisaandisha.dto.FarmerQueryRequest;
import com.example.kisaandisha.dto.QueryHistoryResponse;
import com.example.kisaandisha.enities.FarmerQueries;
import com.example.kisaandisha.services.FarmerQueryService;
import com.example.kisaandisha.services.GeminiService;
import com.example.kisaandisha.services.OpenRouterService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/queries")
@RequiredArgsConstructor
public class FarmerQueryController {

    private final FarmerQueryService farmerQueryService;

    private final GeminiService geminiService;

    private final OpenRouterService openRouterService;
    private ObjectMapper objectMapper;

    @PostMapping
    public ResponseEntity<?> saveQuery(
            @RequestBody FarmerQueryRequest request) {

        String aiResponse =
                farmerQueryService.saveQuery(request);

        ObjectMapper mapper =
                new ObjectMapper();

        AiResponseDTO response =
                mapper.readValue(
                        aiResponse,
                        AiResponseDTO.class);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{userId}")
    public List<QueryHistoryResponse> getQueries(
            @PathVariable Long userId) {

        return farmerQueryService
                .getUserQueries(userId);
    }

    @GetMapping("/test-ai")
    public String testAI(String question) {

        return openRouterService.getAdvice(
                question);
    }
}
