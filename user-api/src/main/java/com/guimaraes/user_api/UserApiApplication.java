package com.guimaraes.user_api;

import com.guimaraes.user_api.domain.User;
import com.guimaraes.user_api.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class UserApiApplication implements CommandLineRunner {

	@Autowired
	private UserRepository userRepository;

	public static void main(String[] args) {
		SpringApplication.run(UserApiApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		userRepository.saveAll(List.of(
				new User(
						null,
						"Guilherme Guimaraes",
						"guilherme@mail.com",
						"123",
						200.0),
				new User(
						null,
						"Emilly Sousa",
						"emilly@mail.com",
						"456",
						150.0)
		));
	}
}
