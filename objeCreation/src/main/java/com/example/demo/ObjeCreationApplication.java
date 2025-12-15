package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ObjeCreationApplication implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(ObjeCreationApplication.class, args);
	}

    @Bean
    Student stdt() {
		
		return new Student();
	}
	 
	@Override
	public void run(String... arg) {
		stdt().name();
		
	}

}
