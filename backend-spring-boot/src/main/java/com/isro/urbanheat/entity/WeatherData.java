package  com.isro.urbanheat.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "weather_data")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class weatherData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "city_id", nullable = false)
    private City city;

    @Column(nullable = false, length = 20)
    private String source;

    @Column(name = "air_temperature")
    private Double airTemperature;

    private Double humidity;

    @Column(name = "wind_speed")
    private Double windSpeed;

    @Column(name = "solar_radiation")
    private Double solarRadiation;

    @Column(name = "recorded_at", nullable = false)
    private LocalDateTime recordAt;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Prepersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}