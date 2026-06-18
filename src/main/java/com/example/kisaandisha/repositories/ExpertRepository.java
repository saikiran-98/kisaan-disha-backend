package com.example.kisaandisha.repositories;

import com.example.kisaandisha.enities.Expert;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExpertRepository
        extends JpaRepository<Expert, Long> {
}