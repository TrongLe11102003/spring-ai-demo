package com.example.spring_ai_demo.dto;

public record BillItem(String itemName,String unit, Integer quantity, Double price, Double total) {
}
