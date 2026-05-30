package com.traffic.traffic_control_service.services;

import com.traffic.traffic_control_service.client.AiServiceClient;
import com.traffic.traffic_control_service.dto.TrafficDataRequest;
import com.traffic.traffic_control_service.dto.TrafficDataResponse;
import com.traffic.traffic_control_service.entity.TrafficData;
import com.traffic.traffic_control_service.repository.TrafficDataRepository;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Getter
public class TrafficDataServiceImpl implements TrafficDataService {
    private final TrafficDataRepository trafficDataRepository;
    private final AiServiceClient aiServiceClient;

    @Override
    public TrafficDataResponse processTrafficInfo(TrafficDataRequest requestData) {
        TrafficData trafficData = TrafficData.builder()
                .vehicleCount(requestData.getVehicleCount())
                .junctionName(requestData.getJunctionName())
                .status(requestData.getStatus())
                .timeStamp(LocalDateTime.now())
                .build();
        if (trafficData.getVehicleCount() > 20)
        {
            trafficData.setStatus("DENSE");
        }
        else
        {
            trafficData.setStatus("NORMAL");
        }
        trafficDataRepository.save(trafficData);
        return mapToDto(trafficData);
    }

    @Override
    public List<TrafficDataResponse> getLogs() {
        return trafficDataRepository.findAll()
                .stream().map(this::mapToDto)
                .toList();
    }

    @Override
    public TrafficDataResponse processTrafficWithAI(MultipartFile file, String junctionName) {
        TrafficDataResponse aiResult = aiServiceClient.getAiAnalysis(file);

        TrafficData trafficData = TrafficData.builder()
                .junctionName(junctionName)
                .vehicleCount(aiResult.getVehicleCount())
                .status(aiResult.getStatus())
                .timeStamp(LocalDateTime.now())
                .build();
        trafficDataRepository.save(trafficData);
        return mapToDto(trafficData);
    }

    private TrafficDataResponse mapToDto(TrafficData trafficData)
    {
        return TrafficDataResponse.builder()
                .id(trafficData.getId())
                .vehicleCount(trafficData.getVehicleCount())
                .junctionName(trafficData.getJunctionName())
                .status(trafficData.getStatus())
                .timeStamp(trafficData.getTimeStamp())
                .build();
    }
}
