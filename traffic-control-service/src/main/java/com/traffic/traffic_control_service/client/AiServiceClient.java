package com.traffic.traffic_control_service.client;

import com.traffic.traffic_control_service.dto.TrafficDataResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

@FeignClient(name = "ai-service",url = "${AI_SERVICE_URL:http://ai-service:8000}")
public interface AiServiceClient {
    @PostMapping(value = "/analyze-traffic", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    TrafficDataResponse getAiAnalysis(@RequestPart("file") MultipartFile file);
}
