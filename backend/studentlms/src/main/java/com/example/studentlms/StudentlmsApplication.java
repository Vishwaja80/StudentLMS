package com.example.studentlms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;

@SpringBootApplication(exclude = {SecurityAutoConfiguration.class})
public class StudentlmsApplication {

	public static void main(String[] args) {
		SpringApplication.run(StudentlmsApplication.class, args);
	}

}
