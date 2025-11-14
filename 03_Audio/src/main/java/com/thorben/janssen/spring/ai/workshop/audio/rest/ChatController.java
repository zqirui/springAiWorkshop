package com.thorben.janssen.spring.ai.workshop.audio.rest;

import com.thorben.janssen.spring.ai.workshop.AiResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.audio.speech.SpeechModel;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
public class ChatController {

    private static final Logger logger = LoggerFactory.getLogger(ChatController.class);

    private final ChatClient chatClient;
    private final SpeechModel speechModel;

    public ChatController(ChatClient.Builder chatClientBuilder, SpeechModel speechModel) {
        this.chatClient = chatClientBuilder.build();
        this.speechModel = speechModel;
    }

    @PostMapping(path="/chat")
    public AiResponse askQuestion(@RequestBody String message) throws IOException {
        // Use chat model to answer question
        String response = chatClient.prompt(message).call().content();

        // Have SpeechModel read the response
        byte[] audio = speechModel.call(response);
        return new AiResponse(response, null, audio);
    }
}
