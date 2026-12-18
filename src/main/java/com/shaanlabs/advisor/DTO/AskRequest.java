package com.shaanlabs.advisor.DTO;

import com.shaanlabs.advisor.model.ExplanationLevel;

public record AskRequest(String question, ExplanationLevel level) {
}
