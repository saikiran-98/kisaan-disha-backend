package com.example.kisaandisha.enities;

import com.example.kisaandisha.enums.QueryStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "farmer_queries")

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FarmerQueries {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "crop_name")
    private String cropName;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String question;

    @Column(name = "ai_response",
            columnDefinition = "TEXT")
    private String aiResponse;

    @Column(name = "image_url")
    private String imageUrl;

    @Enumerated(EnumType.STRING)
    private QueryStatus status;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id",
            nullable = false)
    private Users user;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();

        if (status == null) {
            status = QueryStatus.OPEN;
        }
    }
}