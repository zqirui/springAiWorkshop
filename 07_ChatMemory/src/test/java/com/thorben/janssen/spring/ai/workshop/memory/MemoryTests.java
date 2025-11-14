package com.thorben.janssen.spring.ai.workshop.memory;

import com.thorben.janssen.spring.ai.workshop.memory.rest.ChatController;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class MemoryTests {

	private static final Logger logger = LoggerFactory.getLogger(MemoryTests.class);

	@Autowired
    private ChatController chatController;

	@Test
	void test() {
        chatController.askQuestion("Hey, my name is Thorben.");
        var response = chatController.askQuestion("What's my name?");
        logger.info(response.content());

        Assertions.assertNotNull(response.content());
        Assertions.assertTrue(response.content().contains("Thorben"));
    }

}
