package com.chaoshan;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ChaoshanCultureBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(ChaoshanCultureBackendApplication.class, args);
		System.out.println("📡 API地址: http://localhost:8080/api");
		System.out.println("📱 前端地址: http://localhost:5173");
	}

}
