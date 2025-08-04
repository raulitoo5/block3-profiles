package com.example.block3_profiles;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@Slf4j
@RequiredArgsConstructor
@SpringBootApplication
public class Block3ProfilesApplication implements CommandLineRunner {

	@Value("${bd.url}")
	private String url;

	public static void main(String[] args) {
		SpringApplication.run(Block3ProfilesApplication.class, args);
	}

	@Override
	public void run(String... args) {
		log.info("Active profile loaded BD URL: {}", url);
	}
}
