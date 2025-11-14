package com.thorben.janssen.spring.ai.workshop.observe.rest;

import com.thorben.janssen.spring.ai.workshop.AiResponse;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {

    private final ChatClient chatClient;

    public ChatController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder
                .defaultAdvisors(
                    SimpleLoggerAdvisor.builder().build()
                )
                .build();
    }

    @PostMapping("/chat")
    public AiResponse askQuestion(@RequestBody String message) {
        return new AiResponse(chatClient.prompt(message).call().content());
    }
}
