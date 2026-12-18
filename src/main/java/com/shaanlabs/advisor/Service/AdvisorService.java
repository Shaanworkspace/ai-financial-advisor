package com.shaanlabs.advisor.Service;

import com.shaanlabs.advisor.model.ExplanationLevel;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import org.springframework.core.io.Resource;

@Service
public class AdvisorService {
	private final ChatClient chatClient;
	private final Resource userPrompt;
	private final Resource systemPrompt;
	public AdvisorService(ChatClient.Builder builder, @Value("classpath:prompts/user-prompt.st") Resource userPrompt,@Value("classpath:prompts/system-prompt.st") Resource systemPrompt) {
		this.chatClient = builder
				.defaultSystem(systemPrompt)
				.build();
		this.userPrompt = userPrompt;
		this.systemPrompt = systemPrompt;
	}

	public String ask(String question, ExplanationLevel level) {
		ExplanationLevel finalLevel = (level == null) ? ExplanationLevel.BEGINNER : level;
		 try {
			 return chatClient.prompt()
					 .user(u -> u.text(userPrompt)
							 .param("question", question)
							 .param("level", level.getInstruction()))
					 .call()
					 .content();
		 } catch (Exception e) {
			 System.out.println("Gemini call failed: " + e.getMessage());
			 return "Sorry, Shaan-AI is not available right now. Please try again in a minute.";
		 }
	}
}
