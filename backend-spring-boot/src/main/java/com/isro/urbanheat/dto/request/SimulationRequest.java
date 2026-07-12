package com.isro.urbanheat.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SimulationRequest {

    @NotNull(message = "City id is required")
    private long cityId;

    @NotBlank(message = "Intervention type is required")
    private String interventionType;

    private Map<String, Object> parameters;

}
