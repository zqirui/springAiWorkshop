package com.thorben.janssen.spring.ai.workshop.image;

import com.thorben.janssen.spring.ai.workshop.image.rest.ChatController;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

@SpringBootTest
class ImageTests {

	private static final Logger logger = LoggerFactory.getLogger(ImageTests.class);

	@Autowired
    private ChatController chatController;

    @Autowired
    private ChatClient.Builder chatClientBuilder;

	@Test
	void test() throws IOException {
        var question = "Create an image of a cat";
        var response = chatController.askQuestion(question);
        logger.info(response.content());

        Assertions.assertNotNull(response.content());
        Assertions.assertFalse(response.content().isEmpty());
        Assertions.assertNotNull(response.image());
        Assertions.assertFalse(response.image().isEmpty());
        URL website = new URL(response.image());
        try (InputStream in = website.openStream()) {
            Files.copy(in, Path.of("./image.png"), StandardCopyOption.REPLACE_EXISTING);
        }
    }

}
