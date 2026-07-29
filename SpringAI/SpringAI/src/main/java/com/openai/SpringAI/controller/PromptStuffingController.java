package com.openai.SpringAI.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class PromptStuffingController {

	private final ChatClient chatClient;

	@Value("classpath:/promptTemplates/systemPromptTemplate.st")
	Resource systemPromptTemplate;

	@GetMapping("/prompt-stuffing")
	public String promptStuffing(@RequestParam("message") String message) {
		return chatClient.prompt().options(OllamaChatOptions.builder() .model("llama3.2:latest")
                .temperature(0.8)).system(systemPromptTemplate).user(message).call().content();
	}
}
