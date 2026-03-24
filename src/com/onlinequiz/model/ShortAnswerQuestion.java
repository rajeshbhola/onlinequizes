package com.onlinequiz.model;

import java.util.List;

public class ShortAnswerQuestion extends Question {
    private static final long serialVersionUID = 1L;

    private List<String> acceptableAnswers;

    public ShortAnswerQuestion(String text, int points, List<String> acceptableAnswers) {
        super(text, points);
        this.acceptableAnswers = acceptableAnswers;
    }

    public List<String> getAcceptableAnswers() { return acceptableAnswers; }

    @Override
    public String getType() { return "SHORT"; }

    @Override
    public boolean checkAnswer(String studentAnswer) {
        if (studentAnswer == null || studentAnswer.trim().isEmpty()) return false;
        String trimmed = studentAnswer.trim();
        return acceptableAnswers.stream()
                .anyMatch(a -> a.equalsIgnoreCase(trimmed));
    }

    @Override
    public String getCorrectAnswerDisplay() {
        return acceptableAnswers.get(0);
    }
}
