package com.openai.SpringAI.config;

import java.util.List;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.openai.SpringAI.advisors.TokenUsageAuditAdvisor;

@Configuration
public class StructuredOutputConfig {

    @Bean
    @Qualifier("structuredChatClient")
    public ChatClient structuredChatClient(ChatClient.Builder builder) {

        return builder
        		.defaultOptions(
	                    OllamaChatOptions.builder()
	                            .model("qwen2.5:latest")
	                            .temperature(0.0)
	            )                .defaultAdvisors(
                        List.of(
                                new TokenUsageAuditAdvisor(),
                                new SimpleLoggerAdvisor()
                        )
                )
                .defaultSystem("""
                        You are a structured output assistant.

                        Always return valid JSON only.
                        Never add explanations.
                        Never wrap JSON inside markdown.
                        """)
                .build();
    }
}