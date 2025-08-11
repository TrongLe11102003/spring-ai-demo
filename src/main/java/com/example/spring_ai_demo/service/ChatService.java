package com.example.spring_ai_demo.service;

import com.example.spring_ai_demo.dto.ChatRequest;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.stereotype.Service;

@Service
public class ChatService {
    private final ChatClient chatClient;
    public ChatService(ChatClient.Builder builder) {
        chatClient = builder.build();
    }
    public String chat(ChatRequest request) {
        SystemMessage systemMessage = new SystemMessage(
                """
                You are Trong.AI
                You should response with a formal tone.
                """);
        UserMessage userMessage = new UserMessage(request.message());
        Prompt prompt = new Prompt(systemMessage, userMessage);
        return chatClient
                .prompt(prompt)
                .call()
                .content();
    }
}
