package com.traffic.traffic_control_service.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TrafficDataRequest {
    @NotNull(message = "Bu alan boş bırakılamaz")
    private String junctionName;

    @NotNull(message = "Bu alan boş bırakılamaz")
    private Integer vehicleCount;

    @NotNull(message = "Bu alan boş bırakılamaz")
    private String status;

    private LocalDateTime timeStamp;
}
