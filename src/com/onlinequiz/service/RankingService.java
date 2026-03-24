package com.onlinequiz.service;

import com.onlinequiz.model.QuizAttempt;
import com.onlinequiz.model.Student;
import com.onlinequiz.storage.DataStore;

import java.util.*;
import java.util.stream.Collectors;

public class RankingService {
    private final DataStore store = DataStore.getInstance();
    private final StudentService studentService = new StudentService();

    public List<RankEntry> getRankingsForQuiz(String quizId) {
        // Get best attempt per student for this quiz
        Map<String, QuizAttempt> bestAttempts = new HashMap<>();
        for (QuizAttempt attempt : store.getAttempts()) {
            if (!attempt.getQuizId().equals(quizId)) continue;
            QuizAttempt existing = bestAttempts.get(attempt.getStudentId());
            if (existing == null || attempt.getPercentage() > existing.getPercentage()) {
                bestAttempts.put(attempt.getStudentId(), attempt);
            }
        }

        List<RankEntry> entries = new ArrayList<>();
        for (QuizAttempt attempt : bestAttempts.values()) {
            Student student = studentService.getStudentById(attempt.getStudentId());
            String name = student != null ? student.getDisplayName() : "Unknown";
            entries.add(new RankEntry(0, name, attempt.getScore(), attempt.getTotalPoints(), attempt.getPercentage()));
        }

        entries.sort((a, b) -> Double.compare(b.percentage, a.percentage));
        for (int i = 0; i < entries.size(); i++) {
            entries.get(i).rank = i + 1;
        }
        return entries;
    }

    public List<RankEntry> getOverallRankings() {
        // Get all students who have attempted any quiz
        Set<String> studentIds = store.getAttempts().stream()
                .map(QuizAttempt::getStudentId)
                .collect(Collectors.toSet());

        List<RankEntry> entries = new ArrayList<>();
        for (String studentId : studentIds) {
            // Get best attempt per quiz for this student
            Map<String, QuizAttempt> bestPerQuiz = new HashMap<>();
            for (QuizAttempt attempt : store.getAttempts()) {
                if (!attempt.getStudentId().equals(studentId)) continue;
                QuizAttempt existing = bestPerQuiz.get(attempt.getQuizId());
                if (existing == null || attempt.getPercentage() > existing.getPercentage()) {
                    bestPerQuiz.put(attempt.getQuizId(), attempt);
                }
            }

            int totalScore = bestPerQuiz.values().stream().mapToInt(QuizAttempt::getScore).sum();
            int totalPoints = bestPerQuiz.values().stream().mapToInt(QuizAttempt::getTotalPoints).sum();
            double avgPercentage = totalPoints > 0 ? (totalScore * 100.0 / totalPoints) : 0;

            Student student = studentService.getStudentById(studentId);
            String name = student != null ? student.getDisplayName() : "Unknown";
            entries.add(new RankEntry(0, name, totalScore, totalPoints, avgPercentage));
        }

        entries.sort((a, b) -> Double.compare(b.percentage, a.percentage));
        for (int i = 0; i < entries.size(); i++) {
            entries.get(i).rank = i + 1;
        }
        return entries;
    }

    public static class RankEntry {
        public int rank;
        public String studentName;
        public int score;
        public int totalPoints;
        public double percentage;

        public RankEntry(int rank, String studentName, int score, int totalPoints, double percentage) {
            this.rank = rank;
            this.studentName = studentName;
            this.score = score;
            this.totalPoints = totalPoints;
            this.percentage = percentage;
        }
    }
}
