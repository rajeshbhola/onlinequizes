package com.onlinequiz.model;

import java.io.Serializable;
import java.util.List;
import java.util.UUID;

public class QuizAttempt implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;
    private String studentId;
    private String quizId;
    private List<AnswerRecord> answers;
    private int score;
    private int totalPoints;
    private long timestamp;

    public QuizAttempt(String studentId, String quizId, List<AnswerRecord> answers, int score, int totalPoints) {
        this.id = UUID.randomUUID().toString();
        this.studentId = studentId;
        this.quizId = quizId;
        this.answers = answers;
        this.score = score;
        this.totalPoints = totalPoints;
        this.timestamp = System.currentTimeMillis();
    }

    public String getId() { return id; }
    public String getStudentId() { return studentId; }
    public String getQuizId() { return quizId; }
    public List<AnswerRecord> getAnswers() { return answers; }
    public int getScore() { return score; }
    public int getTotalPoints() { return totalPoints; }
    public long getTimestamp() { return timestamp; }

    public double getPercentage() {
        if (totalPoints == 0) return 0;
        return (score * 100.0) / totalPoints;
    }
}
