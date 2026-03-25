package com.hockey.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class Microservice2HockeyGatewayServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(Microservice2HockeyGatewayServiceApplication.class, args);
		System.out.println("Microservice 2 :: Ice Hocket Application is Started...");
	}

}
