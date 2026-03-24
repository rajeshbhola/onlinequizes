package com.onlinequiz.model;

public class TrueFalseQuestion extends Question {
    private static final long serialVersionUID = 1L;

    private boolean correctAnswer;

    public TrueFalseQuestion(String text, int points, boolean correctAnswer) {
        super(text, points);
        this.correctAnswer = correctAnswer;
    }

    public boolean getCorrectAnswer() { return correctAnswer; }

    @Override
    public String getType() { return "TF"; }

    @Override
    public boolean checkAnswer(String studentAnswer) {
        if (studentAnswer == null || studentAnswer.trim().isEmpty()) return false;
        return Boolean.parseBoolean(studentAnswer.trim()) == correctAnswer;
    }

    @Override
    public String getCorrectAnswerDisplay() {
        return correctAnswer ? "True" : "False";
    }
}
