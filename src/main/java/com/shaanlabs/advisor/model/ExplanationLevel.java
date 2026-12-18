package com.shaanlabs.advisor.model;

public enum ExplanationLevel {
	BEGINNER("Explain like I am 15 years old. "
			+ "Use very simple words and one everyday example."),
	EXPERT("Explain like I already know the basics. "
			+ "Use correct financial terms and go deeper.");

	private final String instruction;

	ExplanationLevel(String instruction) {
		this.instruction = instruction;
	}

	public String getInstruction() {
		return instruction;
	}
}
