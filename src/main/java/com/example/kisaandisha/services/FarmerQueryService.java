package com.example.kisaandisha.services;

import com.example.kisaandisha.dto.FarmerQueryRequest;
import com.example.kisaandisha.dto.QueryHistoryResponse;
import com.example.kisaandisha.enities.FarmerQueries;
import com.example.kisaandisha.enities.Users;
import com.example.kisaandisha.repositories.FarmerQueriesRepo;
import com.example.kisaandisha.repositories.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FarmerQueryService {

    private final FarmerQueriesRepo farmerQueryRepository;

    private final UserRepo userRepository;

    private final OpenRouterService openRouterService;


    public String saveQuery(
            FarmerQueryRequest request) {

        Users user = userRepository.findById(
                        request.getUserId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found"));
        String aiResponse =  openRouterService.getAdvice(
                request.getQuestion());

        FarmerQueries farmerQuery =
                FarmerQueries.builder()
                        .cropName(request.getCropName())
                        .question(request.getQuestion())
                        .imageUrl(request.getImageUrl())
                        .aiResponse(aiResponse)
                        .user(user)
                        .build();

        farmerQueryRepository.save(farmerQuery);
        System.out.println(aiResponse);
        return aiResponse;
    }


    public List<QueryHistoryResponse> getUserQueries(
            Long userId) {

        List<FarmerQueries> queries = farmerQueryRepository
                .findByUserIdOrderByCreatedAtDesc(
                        userId);

        return queries.stream()

                .map(q -> new QueryHistoryResponse(

                        q.getId(),
                        q.getCropName(),
                        q.getQuestion(),
                        q.getAiResponse(),
                        q.getCreatedAt().toString()
                ))

                .toList();
    }
}
