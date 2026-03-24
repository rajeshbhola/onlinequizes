package com.onlinequiz.model;

import java.util.List;

public class MultipleChoiceQuestion extends Question {
    private static final long serialVersionUID = 1L;

    private List<String> options;
    private int correctIndex;

    public MultipleChoiceQuestion(String text, int points, List<String> options, int correctIndex) {
        super(text, points);
        this.options = options;
        this.correctIndex = correctIndex;
    }

    public List<String> getOptions() { return options; }
    public int getCorrectIndex() { return correctIndex; }

    @Override
    public String getType() { return "MCQ"; }

    @Override
    public boolean checkAnswer(String studentAnswer) {
        if (studentAnswer == null || studentAnswer.trim().isEmpty()) return false;
        try {
            return Integer.parseInt(studentAnswer.trim()) == correctIndex;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    @Override
    public String getCorrectAnswerDisplay() {
        return options.get(correctIndex);
    }
}
