package com.icehockey;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Microservice1IceHockeyManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(Microservice1IceHockeyManagementApplication.class, args);
		System.out.println("Microservice 1 :: Ice Hocket Application is Started...");
	}

}
