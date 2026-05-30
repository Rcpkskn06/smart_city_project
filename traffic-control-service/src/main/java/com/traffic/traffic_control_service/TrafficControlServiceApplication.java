package com.traffic.traffic_control_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class TrafficControlServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(TrafficControlServiceApplication.class, args);
	}

}
