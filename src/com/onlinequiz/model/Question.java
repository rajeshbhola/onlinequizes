package com.onlinequiz.model;

import java.io.Serializable;
import java.util.UUID;

public abstract class Question implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;
    private String text;
    private int points;

    public Question(String text, int points) {
        this.id = UUID.randomUUID().toString();
        this.text = text;
        this.points = points;
    }

    public String getId() { return id; }
    public String getText() { return text; }
    public int getPoints() { return points; }

    public abstract String getType();
    public abstract boolean checkAnswer(String studentAnswer);
    public abstract String getCorrectAnswerDisplay();
}
