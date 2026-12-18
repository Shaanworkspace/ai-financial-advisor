package com.shaanlabs.advisor.Controller;

import com.shaanlabs.advisor.DTO.AskRequest;
import com.shaanlabs.advisor.DTO.AskResponse;
import com.shaanlabs.advisor.Service.AdvisorService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class AdvisorController {
	private final AdvisorService advisorService;
	public AdvisorController(AdvisorService advisorService) {
		this.advisorService = advisorService;
	}

	@PostMapping("/ask")
	public AskResponse ask(@RequestBody AskRequest request) {
		if (request.question() == null || request.question().isBlank()) {
			return new AskResponse("Please type a question first.");
		}
		String answer = advisorService.ask(request.question(),request.level());
		return new AskResponse(answer);
	}
}
