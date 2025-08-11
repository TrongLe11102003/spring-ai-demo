package com.example.spring_ai_demo.dto;

public record ChatRequest(String message) {
    // This record class is used to encapsulate the chat request data
    // It contains a single field 'message' which represents the user's input message
}
