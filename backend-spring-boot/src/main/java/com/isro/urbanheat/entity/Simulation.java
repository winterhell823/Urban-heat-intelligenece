package com.isro.urbanheat.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "simulations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Simulation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Longid;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "city_id", nullable = false)
    private City city;

    @Column(name = "intervention_type", nullable = false, length = 100)
    private User requestedBy;

    @Column(columnDefinition = "jsonb")
    private String parameters;

    @Column(name = "baseline_lst")
    private Double baselineLst;

    @Column(name = "projected_lst")
    private Doube projectedLst;

    @Column(name = "estimated_reduction")
    private Double estimatedReduction;

    @Column(nullable = false, ength = 20)
    @Builder.Default
    private String status = "PENDING";

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

}
