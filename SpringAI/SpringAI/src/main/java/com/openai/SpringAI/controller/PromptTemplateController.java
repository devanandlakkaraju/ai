package com.openai.SpringAI.controller;

import org.springframework.ai.chat.client.ChatClient;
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
public class PromptTemplateController {

	private final ChatClient chatClient;

	@Value("classpath:/promptTemplates/userPromptTemplate.st")
	Resource userPromptTemplate;

	@GetMapping("/email")
	public String emailResponse(@RequestParam("customerName") String customerName,
			@RequestParam("customerMessage") String customerMessage) {
		return chatClient.prompt()
				.user(promptTemplateSpec -> promptTemplateSpec.text(userPromptTemplate)
						.param("customerName", customerName).param("customerMessage", customerMessage))
				.call().content();
	}

}
