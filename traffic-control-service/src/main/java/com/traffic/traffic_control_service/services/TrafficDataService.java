package com.traffic.traffic_control_service.services;

import com.traffic.traffic_control_service.dto.TrafficDataRequest;
import com.traffic.traffic_control_service.dto.TrafficDataResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface TrafficDataService {
    TrafficDataResponse processTrafficInfo(TrafficDataRequest requestData);
    List<TrafficDataResponse> getLogs();
    TrafficDataResponse processTrafficWithAI(MultipartFile file,String junctionName);
}
