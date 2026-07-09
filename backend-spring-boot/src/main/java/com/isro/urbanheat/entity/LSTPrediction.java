package com.isro.urbanheat.entity;

import jakarta.persistence.*;
import lombok.*;
import org.locationtech.jts.geom.Polygon;

import java.time.LocalDateTime;

@Entity
@Table(name = "lst_predictions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LSTPrediction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "city_id", nullable = false)
    private City city;

    @Column(name = "grid_cell", columnDefinition = "geometry(Polygon, 4326)")
    private Polygon gridCell;

    @Column(name = "predicted_lst", nullable = false)
    private double predictedLst;

    private double ndvi;
    private double ndbi;

    @Column(name = "shap_summary", columnDefinition = "jsonb")
    private String shapSummary;

    @Column(name = "predicted_at")
    private LocalDateTime predictedAt;

    @Column(name = "model_version", length = 50)
    private String modelVersion;

    @Prepersist
    protected void oncreate() {
        this.predictedAt = LocalDateTime.now();
    }
}