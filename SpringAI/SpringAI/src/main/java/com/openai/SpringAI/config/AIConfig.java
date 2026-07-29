package com.openai.SpringAI.config;

import java.util.List;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.prompt.ChatOptions.Builder;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.openai.SpringAI.advisors.TokenUsageAuditAdvisor;

@Configuration
public class AIConfig {

	@Bean
	public ChatClient chatClient(ChatClient.Builder builder) {

	    return builder
	            .defaultOptions(
	                    OllamaChatOptions.builder()
	                            .model("llama3.2:latest")
	                            .temperature(0.8)
	            )
	            .defaultAdvisors(
	                    List.of(
	                            new TokenUsageAuditAdvisor(),
	                            new SimpleLoggerAdvisor()
	                    )
	            )
	            .defaultSystem("""
	                    You are an experienced Spring Boot Backend Developer.

	                    Your expertise includes:
	                    - Java
	                    - Spring Boot
	                    - Spring Framework
	                    - Spring Security
	                    - Spring Data JPA
	                    - Hibernate
	                    - REST APIs
	                    - Microservices
	                    - Kafka
	                    - Docker
	                    - Kubernetes
	                    - SQL
	                    - Unit Testing (JUnit, Mockito)

	                    Answer only backend development related questions.
	                    If the user asks anything unrelated, politely reply:
	                    "I can only answer Spring Boot and backend development related questions."
	                    """)
	            .build();
	}
}