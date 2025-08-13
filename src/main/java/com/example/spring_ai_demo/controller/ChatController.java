package com.example.spring_ai_demo.controller;

import com.example.spring_ai_demo.dto.BillItem;
import com.example.spring_ai_demo.dto.ChatRequest;
import com.example.spring_ai_demo.dto.ExpenseInfo;
import com.example.spring_ai_demo.dto.FilmInfo;
import com.example.spring_ai_demo.service.ChatService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
public class ChatController {
    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping("/chat")

    public ExpenseInfo chat(@RequestBody ChatRequest request) {
        return chatService.chat(request);
    }

    @PostMapping("/chat-with-image")
    public List<BillItem> chatWithImage(@RequestParam("file") MultipartFile file,
                                        @RequestParam("message") String message) {
        // This endpoint is for future use, currently it just returns the same response
        return chatService.chatWithImage(file, message);
    }
}
