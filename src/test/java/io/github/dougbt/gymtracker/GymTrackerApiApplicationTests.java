package io.github.dougbt.gymtracker;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
class GymTrackerApiApplicationTests {

	@Test
	void contextLoads() {
	}

}
