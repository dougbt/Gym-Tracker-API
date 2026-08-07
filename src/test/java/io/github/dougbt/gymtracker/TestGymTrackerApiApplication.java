package io.github.dougbt.gymtracker;

import org.springframework.boot.SpringApplication;

public class TestGymTrackerApiApplication {

	public static void main(String[] args) {
		SpringApplication.from(GymTrackerApiApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
