package com.openai.SpringAI.dto;


public record Employee(
        String name,
        Integer age,
        String department,
        Double salary
) {
}