package com.sqljava.javasql;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"com.sqljava.javasql", "pl.edu.sqljava"})
public class JavasqlApplication {

	public static void main(String[] args) {
		SpringApplication.run(JavasqlApplication.class, args);
	}

}
