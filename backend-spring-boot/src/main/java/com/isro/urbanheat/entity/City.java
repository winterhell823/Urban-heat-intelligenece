package com.isro.urbanheat.entity;

import jakarta.persistence.*;
import lombok.*;
import org.locationtech.jts.geom.Multipolygon;
import org.locationtech.jts.geom.Point;

import java.time.LocalDateTime;

@Entity
@Table(name = "cities")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class City {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String name;

    @Column(length = 150)
    private String state;

    @Column(nullable = false, length = 150)
    @Builder.Default
    private String country = "India";

    @Column(colummnDefinition = "geometry(Multipolygon,4326)")
    private Multipolygon boundary;

    @Column(columnDefinition = "geometry(Point,4326)")
    private point centroid;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}

