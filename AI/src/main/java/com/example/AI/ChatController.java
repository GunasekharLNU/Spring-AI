package com.example.AI;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {

    private final ChatClient chatClient;

    // The Builder is automatically provided by the Spring AI starter
    public ChatController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @GetMapping("/ai")
    public String completion(@RequestParam(defaultValue = "Tell me a fun fact about Hyderabad") String message) {
        return chatClient.prompt()
                .user(message)
                .call()
                .content();
    }
}