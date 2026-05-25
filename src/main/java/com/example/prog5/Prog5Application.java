package com.example.prog5;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
@EnableCaching
public class Prog5Application {

	public static void main(String[] args) {
		SpringApplication.run(Prog5Application.class, args);
	}

}
