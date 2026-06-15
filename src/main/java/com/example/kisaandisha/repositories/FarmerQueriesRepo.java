package com.example.kisaandisha.repositories;

import com.example.kisaandisha.enities.FarmerQueries;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FarmerQueriesRepo extends JpaRepository<FarmerQueries,Long> {

    List<FarmerQueries> findByUserIdOrderByCreatedAtDesc(
            Long userId);
}
