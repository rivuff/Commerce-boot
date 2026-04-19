package com.real.commerce;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import io.github.cdimascio.dotenv.Dotenv;

@SpringBootApplication
@EnableJpaAuditing
public class CommerceApplication {

	public static void main(String[] args) {
		Dotenv dotenv = Dotenv.configure().directory(".").ignoreIfMissing().load();

		System.out.println("DB_URL: " + dotenv.get("DB_URL"));

		dotenv.entries().forEach(entry -> {
			System.setProperty(entry.getKey(), entry.getValue());
		});
		SpringApplication.run(CommerceApplication.class, args);
	}

}
