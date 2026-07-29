package com.openai.SpringAI.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.openai.SpringAI.dto.Employee;

@RestController
@RequestMapping("/structured")
public class StructuredOutputController {

    private final ChatClient chatClient;

    public StructuredOutputController(
            @Qualifier("structuredChatClient") ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping("/employee")
    public Employee employee(@RequestParam String prompt) {

        return chatClient.prompt()
                .user(prompt)
                .call()
                .entity(Employee.class);
    }
}