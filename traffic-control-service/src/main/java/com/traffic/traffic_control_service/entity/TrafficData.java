package com.traffic.traffic_control_service.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "trafficData")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TrafficData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "junctionName",nullable = false)
    private String junctionName;

    @Column(name = "vehicleCount",nullable = false)
    private Integer vehicleCount;

    @Column(name = "status",nullable = false)
    private String status;

    @Column(name = "timeStamp")
    private LocalDateTime timeStamp;
}
