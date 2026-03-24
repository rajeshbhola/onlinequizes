package com.onlinequiz.ui;

import com.onlinequiz.model.Student;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private Student currentStudent;

    private LoginPanel loginPanel;
    private QuizListPanel quizListPanel;
    private QuizPanel quizPanel;
    private ResultPanel resultPanel;
    private RankingPanel rankingPanel;

    public MainFrame() {
        setTitle("Online Quiz System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 650);
        setMinimumSize(new Dimension(800, 600));
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        loginPanel = new LoginPanel(this);
        quizListPanel = new QuizListPanel(this);
        quizPanel = new QuizPanel(this);
        resultPanel = new ResultPanel(this);
        rankingPanel = new RankingPanel(this);

        mainPanel.add(loginPanel, "LOGIN");
        mainPanel.add(quizListPanel, "QUIZ_LIST");
        mainPanel.add(quizPanel, "QUIZ");
        mainPanel.add(resultPanel, "RESULT");
        mainPanel.add(rankingPanel, "RANKING");

        add(mainPanel);
        showPanel("LOGIN");
    }

    public void showPanel(String name) {
        cardLayout.show(mainPanel, name);
    }

    public Student getCurrentStudent() { return currentStudent; }
    public void setCurrentStudent(Student student) { this.currentStudent = student; }

    public QuizListPanel getQuizListPanel() { return quizListPanel; }
    public QuizPanel getQuizPanel() { return quizPanel; }
    public ResultPanel getResultPanel() { return resultPanel; }
    public RankingPanel getRankingPanel() { return rankingPanel; }
}
