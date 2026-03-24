package com.onlinequiz.model;

import java.io.Serializable;

public class AnswerRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    private String questionId;
    private String studentAnswer;
    private boolean correct;
    private int pointsEarned;

    public AnswerRecord(String questionId, String studentAnswer, boolean correct, int pointsEarned) {
        this.questionId = questionId;
        this.studentAnswer = studentAnswer;
        this.correct = correct;
        this.pointsEarned = pointsEarned;
    }

    public String getQuestionId() { return questionId; }
    public String getStudentAnswer() { return studentAnswer; }
    public boolean isCorrect() { return correct; }
    public int getPointsEarned() { return pointsEarned; }
}
