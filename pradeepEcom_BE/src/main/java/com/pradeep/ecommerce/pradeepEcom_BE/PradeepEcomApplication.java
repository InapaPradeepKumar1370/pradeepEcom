package com.pradeep.ecommerce.pradeepEcom_BE;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing(auditorAwareRef = "auditorProvider")
@SpringBootApplication
public class PradeepEcomApplication {

	public static void main(String[] args) {
		SpringApplication.run(PradeepEcomApplication.class, args);
		System.out.println("Working.........................................................");
	}

}
