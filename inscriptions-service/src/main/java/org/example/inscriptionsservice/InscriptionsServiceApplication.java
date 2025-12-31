package org.example.inscriptionsservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class InscriptionsServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(InscriptionsServiceApplication.class, args);
	}

}
