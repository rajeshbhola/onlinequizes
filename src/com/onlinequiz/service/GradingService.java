package com.onlinequiz.service;

import com.onlinequiz.model.*;
import com.onlinequiz.storage.DataStore;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class GradingService {
    private final DataStore store = DataStore.getInstance();
    private final QuizService quizService = new QuizService();

    public QuizAttempt gradeAttempt(String studentId, String quizId, Map<String, String> answers) {
        Quiz quiz = quizService.getQuizById(quizId);
        if (quiz == null) return null;

        List<AnswerRecord> records = new ArrayList<>();
        int totalScore = 0;

        for (Question question : quiz.getQuestions()) {
            String studentAnswer = answers.getOrDefault(question.getId(), "");
            boolean correct = question.checkAnswer(studentAnswer);
            int earned = correct ? question.getPoints() : 0;
            totalScore += earned;
            records.add(new AnswerRecord(question.getId(), studentAnswer, correct, earned));
        }

        QuizAttempt attempt = new QuizAttempt(studentId, quizId, records, totalScore, quiz.getTotalPoints());
        store.addAttempt(attempt);
        return attempt;
    }
}
