package com.traffic.traffic_control_service.repository;

import com.traffic.traffic_control_service.entity.TrafficData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TrafficDataRepository extends JpaRepository<TrafficData,Long> {
}
