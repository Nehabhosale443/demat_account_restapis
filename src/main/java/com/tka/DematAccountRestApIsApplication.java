package com.tka;

import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DematAccountRestApIsApplication {

	public static void main(String[] args) {
		SpringApplication.run(DematAccountRestApIsApplication.class, args);
		System.out.println("SpringBoot");
	}
	@Bean
	public ModelMapper mapper() {
		return new ModelMapper();
	}

}
