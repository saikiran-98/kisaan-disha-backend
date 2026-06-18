package com.example.kisaandisha.controllers;

import com.example.kisaandisha.enities.Expert;
import com.example.kisaandisha.repositories.ExpertRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/experts")
@RequiredArgsConstructor
public class ExpertController {
    private final ExpertRepository expertRepository;

    @GetMapping
    public List<Expert> getAllExperts() {
        return expertRepository.findAll();
    }
}
