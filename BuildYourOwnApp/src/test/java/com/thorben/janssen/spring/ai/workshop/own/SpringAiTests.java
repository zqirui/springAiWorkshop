package com.thorben.janssen.spring.ai.workshop.own;

import com.thorben.janssen.spring.ai.workshop.own.rest.ChatController;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SpringAiTests {

	private static final Logger logger = LoggerFactory.getLogger(SpringAiTests.class);

	@Autowired
    private ChatController chatController;

	@Test
	void test() {
        var question = "Can Spring AI stream the result?";
        var response = chatController.askQuestion(question);
		logger.info(response.content());
	}

}
