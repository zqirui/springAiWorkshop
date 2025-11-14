package com.thorben.janssen.spring.ai.frontend.web;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestClient;

import java.util.Base64;

@Controller
public class ChatController {

    private final RestClient client;

    public ChatController() {
        this.client = RestClient.create();
    }

    @GetMapping
    public String index() {
        return "index.html";
    }

    @PostMapping("/ask")
    public String askQuestionAudio(MessageIn message, Model model) {
        AiResponse response;
        try {
            response = client.post().uri("http://localhost:8080/chat")
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(message.message()).retrieve().body(AiResponse.class);
        } catch (HttpServerErrorException e) {
            throw new RuntimeException(e);
        }
        model.addAttribute("in", message.message());
        model.addAttribute("outMessage", response.content());
        if (response.image() != null) {
            model.addAttribute("outImage", response.image());
            return "chatMessage :: chatFragmentImage";
        }
        if (response.audio() != null) {
            model.addAttribute("outAudio", "data:audio/mpeg;base64," + Base64.getEncoder().encodeToString(response.audio()));
            return "chatMessage :: chatFragmentAudio";
        }

        return "chatMessage :: chatFragmentText";

    }
}
