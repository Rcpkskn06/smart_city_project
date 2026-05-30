package com.traffic.traffic_control_service.controller;

import com.traffic.traffic_control_service.dto.TrafficDataRequest;
import com.traffic.traffic_control_service.dto.TrafficDataResponse;
import com.traffic.traffic_control_service.services.TrafficDataService;
import jakarta.validation.Valid;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/trafficData")
@RequiredArgsConstructor
@Getter
public class TrafficDataController {
    private final TrafficDataService trafficDataService;

    @PostMapping(path = "/report")
    public ResponseEntity<TrafficDataResponse> reportTraffic(@Valid @RequestBody TrafficDataRequest dataRequest)
    {
        return ResponseEntity.ok(trafficDataService.processTrafficInfo(dataRequest));
    }

    @GetMapping(path = "/logs")
    public ResponseEntity<List<TrafficDataResponse>> getLogs()
    {
        return ResponseEntity.ok(trafficDataService.getLogs());
    }

    @PostMapping(path = "/analyze", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<TrafficDataResponse> analyzeTraffic(@RequestPart("file") MultipartFile file, @RequestParam("junctionName") String junctionName)
    {
        TrafficDataResponse response = trafficDataService.processTrafficWithAI(file, junctionName);
        return ResponseEntity.ok(response);
    }
}

