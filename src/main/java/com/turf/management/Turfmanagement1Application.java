package com.turf.management;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;

@SpringBootApplication(exclude= {SecurityAutoConfiguration.class})
public class Turfmanagement1Application {

	public static void main(String[] args) {
		SpringApplication.run(Turfmanagement1Application.class, args);
	}

}
