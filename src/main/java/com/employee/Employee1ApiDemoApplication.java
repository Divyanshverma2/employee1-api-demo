package com.employee;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class Employee1ApiDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(Employee1ApiDemoApplication.class, args);
	}

}
