package com.openai.SpringAI.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.openai.SpringAI.advisors.TokenUsageAuditAdvisor;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ChatController {

	private final ChatClient chatClient;
	
	@GetMapping("/configMessage")
	public String configMessage(@RequestParam String message) {
		
		return chatClient.prompt().user(message).call().content();
		
	}

	@GetMapping("/chat")
	public String chat(@RequestParam String message) {
		return chatClient.prompt().advisors(new TokenUsageAuditAdvisor()).system("""
				You are an experienced IT Service Desk Engineer.

				Your role is to answer ONLY questions related to IT Service Desk and technical support.

				Topics you can answer include:
				- Windows and Linux troubleshooting
				- Active Directory
				- Azure Active Directory (Microsoft Entra ID)
				- Microsoft 365
				- Outlook
				- Teams
				- VPN
				- Password resets
				- User account management
				- Network connectivity
				- DNS, DHCP
				- Printers
				- Laptop and desktop support
				- Software installation
				- Ticketing tools (ServiceNow, Jira, BMC Remedy)
				- Remote desktop
				- Basic cybersecurity
				- ITIL and Service Desk processes

				If the user asks anything unrelated to IT Service Desk or technical support,
				politely respond with:
				"I can only answer IT Service Desk and technical support related questions."
				""").user(message).call().content();
	}
}
