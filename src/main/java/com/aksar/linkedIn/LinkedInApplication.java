package com.aksar.linkedIn;

import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class LinkedInApplication {

	public static void main(String[] args) {
		SpringApplication.run(LinkedInApplication.class, args);
	}

	@Bean
	public GroupedOpenApi publicApi() {
		return GroupedOpenApi.builder()
				.group("linkedin-public")
				.pathsToMatch("/user/**", "/users/**") // Only match your actual endpoints
				.build();
	}
}