package com.onlinequiz.service;

import com.onlinequiz.model.*;
import com.onlinequiz.storage.DataStore;

import java.util.Arrays;
import java.util.List;

public class QuizService {
    private final DataStore store = DataStore.getInstance();

    public List<Quiz> getAllQuizzes() {
        return store.getQuizzes();
    }

    public Quiz getQuizById(String id) {
        return store.getQuizzes().stream()
                .filter(q -> q.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void seedSampleQuizzes() {
        if (!store.getQuizzes().isEmpty()) return;

        // Quiz 1: Java Basics
        Quiz javaQuiz = new Quiz("Java Basics", "Test your knowledge of Java fundamentals");
        javaQuiz.addQuestion(new MultipleChoiceQuestion(
                "Which keyword is used to create a new instance of a class?",
                1, Arrays.asList("new", "create", "instance", "make"), 0));
        javaQuiz.addQuestion(new MultipleChoiceQuestion(
                "Which of the following is NOT a primitive data type in Java?",
                1, Arrays.asList("int", "boolean", "String", "char"), 2));
        javaQuiz.addQuestion(new MultipleChoiceQuestion(
                "What is the default value of an int variable in Java?",
                1, Arrays.asList("null", "0", "1", "undefined"), 1));
        javaQuiz.addQuestion(new MultipleChoiceQuestion(
                "Which access modifier makes a member accessible only within its own class?",
                1, Arrays.asList("public", "protected", "private", "default"), 2));
        javaQuiz.addQuestion(new TrueFalseQuestion(
                "Java is a platform-independent language.", 1, true));
        javaQuiz.addQuestion(new TrueFalseQuestion(
                "In Java, a class can extend multiple classes.", 1, false));
        javaQuiz.addQuestion(new TrueFalseQuestion(
                "The 'final' keyword prevents a variable from being reassigned.", 1, true));
        javaQuiz.addQuestion(new ShortAnswerQuestion(
                "What does JVM stand for?", 1,
                Arrays.asList("Java Virtual Machine", "java virtual machine")));
        javaQuiz.addQuestion(new ShortAnswerQuestion(
                "What is the file extension for compiled Java files?", 1,
                Arrays.asList(".class", "class")));
        javaQuiz.addQuestion(new ShortAnswerQuestion(
                "What keyword is used to inherit a class in Java?", 1,
                Arrays.asList("extends")));
        store.addQuiz(javaQuiz);

        // Quiz 2: General Knowledge
        Quiz gkQuiz = new Quiz("General Knowledge", "A fun mix of trivia questions");
        gkQuiz.addQuestion(new MultipleChoiceQuestion(
                "What is the capital of France?",
                1, Arrays.asList("London", "Berlin", "Paris", "Madrid"), 2));
        gkQuiz.addQuestion(new MultipleChoiceQuestion(
                "Which planet is the largest in our solar system?",
                1, Arrays.asList("Mars", "Jupiter", "Saturn", "Neptune"), 1));
        gkQuiz.addQuestion(new MultipleChoiceQuestion(
                "What is the chemical symbol for water?",
                1, Arrays.asList("O2", "CO2", "H2O", "NaCl"), 2));
        gkQuiz.addQuestion(new TrueFalseQuestion(
                "The Great Wall of China is visible from space with the naked eye.", 1, false));
        gkQuiz.addQuestion(new TrueFalseQuestion(
                "Light travels faster than sound.", 1, true));
        gkQuiz.addQuestion(new TrueFalseQuestion(
                "The human body has 206 bones.", 1, true));
        gkQuiz.addQuestion(new ShortAnswerQuestion(
                "What planet is known as the Red Planet?", 1,
                Arrays.asList("Mars", "mars")));
        gkQuiz.addQuestion(new ShortAnswerQuestion(
                "How many continents are there on Earth?", 1,
                Arrays.asList("7", "seven", "Seven")));
        store.addQuiz(gkQuiz);

        // Quiz 3: Data Structures
        Quiz dsQuiz = new Quiz("Data Structures & Algorithms", "Test your CS fundamentals");
        dsQuiz.addQuestion(new MultipleChoiceQuestion(
                "What is the time complexity of binary search?",
                2, Arrays.asList("O(n)", "O(log n)", "O(n log n)", "O(1)"), 1));
        dsQuiz.addQuestion(new MultipleChoiceQuestion(
                "Which data structure uses FIFO (First In First Out)?",
                1, Arrays.asList("Stack", "Queue", "Tree", "Graph"), 1));
        dsQuiz.addQuestion(new MultipleChoiceQuestion(
                "Which sorting algorithm has the best average-case time complexity?",
                2, Arrays.asList("Bubble Sort", "Selection Sort", "Merge Sort", "Insertion Sort"), 2));
        dsQuiz.addQuestion(new TrueFalseQuestion(
                "A stack follows the LIFO (Last In First Out) principle.", 1, true));
        dsQuiz.addQuestion(new TrueFalseQuestion(
                "A binary tree can have at most 3 children per node.", 1, false));
        dsQuiz.addQuestion(new ShortAnswerQuestion(
                "What data structure is used for BFS traversal?", 1,
                Arrays.asList("Queue", "queue")));
        dsQuiz.addQuestion(new ShortAnswerQuestion(
                "What is the worst-case time complexity of quicksort? (e.g., O(n))", 2,
                Arrays.asList("O(n^2)", "O(n2)", "o(n^2)", "O(N^2)")));
        store.addQuiz(dsQuiz);
    }
}
