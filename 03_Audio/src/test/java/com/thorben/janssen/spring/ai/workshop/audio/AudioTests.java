package com.thorben.janssen.spring.ai.workshop.audio;

import com.thorben.janssen.spring.ai.workshop.audio.rest.ChatController;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@SpringBootTest
class AudioTests {

	private static final Logger logger = LoggerFactory.getLogger(AudioTests.class);

	@Autowired
    private ChatController chatController;

    @Autowired
    private ChatClient.Builder chatClientBuilder;

	@Test
	void test() throws IOException {
        var question = "Hey, how are you?";
        var response = chatController.askQuestion(question);
        logger.info(response.content());

        Assertions.assertNotNull(response.content());
        Assertions.assertFalse(response.content().isEmpty());
        Assertions.assertNotNull(response.audio());
        Files.write(Path.of("./audio.mp3"), response.audio());
    }
}
