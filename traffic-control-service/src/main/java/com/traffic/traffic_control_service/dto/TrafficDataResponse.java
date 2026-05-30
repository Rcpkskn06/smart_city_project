package com.traffic.traffic_control_service.dto;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TrafficDataResponse {
    private Long id;
    private String junctionName;
    private Integer vehicleCount;
    private String status;
    private LocalDateTime timeStamp;
}
