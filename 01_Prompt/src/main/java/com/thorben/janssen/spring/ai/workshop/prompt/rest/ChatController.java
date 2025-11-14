package com.thorben.janssen.spring.ai.workshop.prompt.rest;

import com.thorben.janssen.spring.ai.workshop.AiResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.stream.Collectors;

@RestController
public class ChatController {

    private static final Logger logger = LoggerFactory.getLogger(ChatController.class);

//    private static final String SYSTEM_PROMPT = """
//        You are a friendly and helpful senior Java developer.
//        You format all your answers as a HTML snippet so that it looks nice as the content of a <div> on a website using TailwindCSS.
//        Don't include any Markdown markups.
//        """;

    private static final String SYSTEM_PROMPT = """
        You are a friendly and helpful senior Java developer.
        """;

    private final ChatClient chatClient;

    public ChatController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder
                .defaultSystem(SYSTEM_PROMPT)
                .build();
    }

    @PostMapping("/chat")
    public AiResponse askQuestion(@RequestBody String message) {
        // synchronous
        var response = chatClient.prompt(message).call().content();

        // streaming
//        var responseFlux = chatClient.prompt(message).stream().content();
//        var response = responseFlux.doOnNext(s -> logger.info("Received: " + s)).collectList().block().stream().collect(Collectors.joining());

        // prompt template
//        var promptTemplate = new PromptTemplate("Answer the following question and provide at least 1 code snippet. {question}");
//        var response = chatClient.prompt(promptTemplate.create(Map.of("question", message))).call().content();

        // structured output
//        List<ClassDescription> classes = chatClient.prompt(message).call().entity(new ParameterizedTypeReference<List<ClassDescription>>() {});
//        var response = classes.stream().map(classDescription -> classDescription.name() + ": " + classDescription.description()).collect(Collectors.joining("<br>"));

        // response metadata
//        var aiResponse = chatClient.prompt(message).call().responseEntity(new ParameterizedTypeReference<List<ClassDescription>>() {});
//        logger.info("Response metadata: " + aiResponse.response().getMetadata().toString());
//        var response = aiResponse.entity().stream().map(classDescription -> classDescription.name() + ": " + classDescription.description()).collect(Collectors.joining("<br>"));

        return new AiResponse(response);
    }
}
