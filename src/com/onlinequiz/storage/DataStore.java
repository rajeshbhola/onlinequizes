package com.onlinequiz.storage;

import com.onlinequiz.model.Quiz;
import com.onlinequiz.model.QuizAttempt;
import com.onlinequiz.model.Student;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class DataStore {
    private static final String DATA_DIR = "data";
    private static final String QUIZZES_FILE = DATA_DIR + "/quizzes.dat";
    private static final String STUDENTS_FILE = DATA_DIR + "/students.dat";
    private static final String ATTEMPTS_FILE = DATA_DIR + "/attempts.dat";

    private static DataStore instance;

    private List<Quiz> quizzes = new ArrayList<>();
    private List<Student> students = new ArrayList<>();
    private List<QuizAttempt> attempts = new ArrayList<>();

    private DataStore() {}

    public static DataStore getInstance() {
        if (instance == null) {
            instance = new DataStore();
        }
        return instance;
    }

    public List<Quiz> getQuizzes() { return quizzes; }
    public List<Student> getStudents() { return students; }
    public List<QuizAttempt> getAttempts() { return attempts; }

    public void addQuiz(Quiz quiz) { quizzes.add(quiz); saveQuizzes(); }
    public void addStudent(Student student) { students.add(student); saveStudents(); }
    public void addAttempt(QuizAttempt attempt) { attempts.add(attempt); saveAttempts(); }

    public void loadAll() {
        File dir = new File(DATA_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        quizzes = loadList(QUIZZES_FILE);
        students = loadList(STUDENTS_FILE);
        attempts = loadList(ATTEMPTS_FILE);
    }

    public void saveQuizzes() { saveList(quizzes, QUIZZES_FILE); }
    public void saveStudents() { saveList(students, STUDENTS_FILE); }
    public void saveAttempts() { saveList(attempts, ATTEMPTS_FILE); }

    @SuppressWarnings("unchecked")
    private <T> List<T> loadList(String filename) {
        File file = new File(filename);
        if (!file.exists()) return new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<T>) ois.readObject();
        } catch (Exception e) {
            System.err.println("Warning: Could not load " + filename + ": " + e.getMessage());
            return new ArrayList<>();
        }
    }

    private <T> void saveList(List<T> list, String filename) {
        File dir = new File(DATA_DIR);
        if (!dir.exists()) dir.mkdirs();
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(list);
        } catch (Exception e) {
            System.err.println("Error saving " + filename + ": " + e.getMessage());
        }
    }
}
