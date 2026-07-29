package com.openai.SpringAI.controller;

import java.util.List;
import java.util.Map;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.converter.ListOutputConverter;
import org.springframework.ai.converter.MapOutputConverter;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.openai.SpringAI.dto.Employee;

@RestController
@RequestMapping("/structured")
public class StructuredOutputController {

	private final ChatClient chatClient;

	public StructuredOutputController(@Qualifier("structuredChatClient") ChatClient chatClient) {
		this.chatClient = chatClient;
	}

	@GetMapping("/employee")
	public Employee employee(@RequestParam String prompt) {

		return chatClient.prompt().user(prompt).call().entity(Employee.class);
	}

	@GetMapping("/cities-list")
	public List<String> citiesList(@RequestParam String prompt) {

		return chatClient.prompt().user(prompt).call().entity(new ListOutputConverter());
	}

	@GetMapping("/cities-map")
	public Map<String, Object> citiesMap(@RequestParam String prompt) {

		return chatClient.prompt().user(prompt).call().entity(new MapOutputConverter());
	}

	@GetMapping("/list-employees")
	public List<Employee> listAllEmployees(@RequestParam String prompt) {

		return chatClient.prompt().user(prompt).call().entity(new ParameterizedTypeReference<List<Employee>>() {
		});
	}
}
