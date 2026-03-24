package com.onlinequiz.ui;

import com.onlinequiz.model.*;
import com.onlinequiz.service.GradingService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class QuizPanel extends JPanel {
    private final MainFrame mainFrame;
    private final GradingService gradingService = new GradingService();

    private Quiz quiz;
    private int currentIndex = 0;
    private Map<String, String> answers = new HashMap<>();

    // UI components that get updated
    private JLabel titleLabel;
    private JLabel progressLabel;
    private JPanel questionArea;
    private JButton prevBtn, nextBtn, submitBtn;

    // Current question's input components
    private ButtonGroup radioGroup;
    private JTextField shortAnswerField;

    public QuizPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        setLayout(new BorderLayout());
        setBackground(new Color(245, 245, 250));
        buildUI();
    }

    private void buildUI() {
        // Top bar
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(new Color(50, 50, 120));
        topBar.setBorder(new EmptyBorder(12, 20, 12, 20));

        titleLabel = new JLabel("Quiz");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);
        topBar.add(titleLabel, BorderLayout.WEST);

        progressLabel = new JLabel("Question 1 of 1");
        progressLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        progressLabel.setForeground(new Color(200, 200, 255));
        topBar.add(progressLabel, BorderLayout.EAST);
        add(topBar, BorderLayout.NORTH);

        // Question area (center)
        questionArea = new JPanel();
        questionArea.setLayout(new BoxLayout(questionArea, BoxLayout.Y_AXIS));
        questionArea.setBackground(Color.WHITE);
        questionArea.setBorder(new EmptyBorder(30, 40, 30, 40));

        JScrollPane scrollPane = new JScrollPane(questionArea);
        scrollPane.setBorder(new EmptyBorder(15, 20, 10, 20));
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollPane, BorderLayout.CENTER);

        // Bottom navigation
        JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        navPanel.setBackground(new Color(245, 245, 250));

        prevBtn = new StyledButton("Previous", new Color(50, 50, 120));
        nextBtn = new StyledButton("Next", new Color(50, 50, 120));
        submitBtn = new StyledButton("Submit Quiz", new Color(180, 50, 50));

        prevBtn.addActionListener(e -> navigateTo(currentIndex - 1));
        nextBtn.addActionListener(e -> navigateTo(currentIndex + 1));
        submitBtn.addActionListener(e -> submitQuiz());

        navPanel.add(prevBtn);
        navPanel.add(nextBtn);
        navPanel.add(submitBtn);
        add(navPanel, BorderLayout.SOUTH);
    }

    private JButton createNavButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        btn.setBackground(new Color(50, 50, 120));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 24, 10, 24));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setOpaque(true);
        return btn;
    }

    public void loadQuiz(Quiz quiz) {
        this.quiz = quiz;
        this.currentIndex = 0;
        this.answers.clear();
        titleLabel.setText(quiz.getTitle());
        displayQuestion();
    }

    private void saveCurrentAnswer() {
        if (quiz == null) return;
        Question q = quiz.getQuestions().get(currentIndex);

        if (q instanceof MultipleChoiceQuestion) {
            if (radioGroup != null && radioGroup.getSelection() != null) {
                answers.put(q.getId(), radioGroup.getSelection().getActionCommand());
            }
        } else if (q instanceof TrueFalseQuestion) {
            if (radioGroup != null && radioGroup.getSelection() != null) {
                answers.put(q.getId(), radioGroup.getSelection().getActionCommand());
            }
        } else if (q instanceof ShortAnswerQuestion) {
            if (shortAnswerField != null) {
                answers.put(q.getId(), shortAnswerField.getText());
            }
        }
    }

    private void navigateTo(int index) {
        saveCurrentAnswer();
        currentIndex = index;
        displayQuestion();
    }

    private void displayQuestion() {
        List<Question> questions = quiz.getQuestions();
        int total = questions.size();

        progressLabel.setText("Question " + (currentIndex + 1) + " of " + total);
        prevBtn.setEnabled(currentIndex > 0);
        nextBtn.setVisible(currentIndex < total - 1);
        submitBtn.setVisible(currentIndex == total - 1);

        questionArea.removeAll();
        Question q = questions.get(currentIndex);

        // Question type badge
        String typeName;
        Color badgeColor;
        if (q instanceof MultipleChoiceQuestion) {
            typeName = "Multiple Choice";
            badgeColor = new Color(30, 100, 180);
        } else if (q instanceof TrueFalseQuestion) {
            typeName = "True / False";
            badgeColor = new Color(150, 100, 20);
        } else {
            typeName = "Short Answer";
            badgeColor = new Color(34, 120, 34);
        }

        JLabel badge = new JLabel("  " + typeName + "  ");
        badge.setFont(new Font("SansSerif", Font.BOLD, 11));
        badge.setForeground(Color.WHITE);
        badge.setOpaque(true);
        badge.setBackground(badgeColor);
        badge.setBorder(BorderFactory.createEmptyBorder(3, 8, 3, 8));
        badge.setAlignmentX(Component.LEFT_ALIGNMENT);
        questionArea.add(badge);
        questionArea.add(Box.createVerticalStrut(12));

        // Points
        JLabel pointsLabel = new JLabel("Points: " + q.getPoints());
        pointsLabel.setFont(new Font("SansSerif", Font.ITALIC, 12));
        pointsLabel.setForeground(Color.GRAY);
        pointsLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        questionArea.add(pointsLabel);
        questionArea.add(Box.createVerticalStrut(8));

        // Question text
        JLabel questionText = new JLabel("<html><body style='width:500px'>" + q.getText() + "</body></html>");
        questionText.setFont(new Font("SansSerif", Font.BOLD, 16));
        questionText.setAlignmentX(Component.LEFT_ALIGNMENT);
        questionArea.add(questionText);
        questionArea.add(Box.createVerticalStrut(20));

        // Answer input
        String savedAnswer = answers.get(q.getId());

        if (q instanceof MultipleChoiceQuestion) {
            buildMCQInput((MultipleChoiceQuestion) q, savedAnswer);
        } else if (q instanceof TrueFalseQuestion) {
            buildTFInput(savedAnswer);
        } else if (q instanceof ShortAnswerQuestion) {
            buildShortInput(savedAnswer);
        }

        questionArea.revalidate();
        questionArea.repaint();
    }

    private void buildMCQInput(MultipleChoiceQuestion mcq, String savedAnswer) {
        radioGroup = new ButtonGroup();
        List<String> options = mcq.getOptions();
        for (int i = 0; i < options.size(); i++) {
            JRadioButton rb = new JRadioButton(options.get(i));
            rb.setActionCommand(String.valueOf(i));
            rb.setFont(new Font("SansSerif", Font.PLAIN, 14));
            rb.setBackground(Color.WHITE);
            rb.setAlignmentX(Component.LEFT_ALIGNMENT);
            rb.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
            if (savedAnswer != null && savedAnswer.equals(String.valueOf(i))) {
                rb.setSelected(true);
            }
            radioGroup.add(rb);
            questionArea.add(rb);
        }
    }

    private void buildTFInput(String savedAnswer) {
        radioGroup = new ButtonGroup();
        JRadioButton trueBtn = new JRadioButton("True");
        trueBtn.setActionCommand("true");
        trueBtn.setFont(new Font("SansSerif", Font.PLAIN, 14));
        trueBtn.setBackground(Color.WHITE);
        trueBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        trueBtn.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        JRadioButton falseBtn = new JRadioButton("False");
        falseBtn.setActionCommand("false");
        falseBtn.setFont(new Font("SansSerif", Font.PLAIN, 14));
        falseBtn.setBackground(Color.WHITE);
        falseBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        falseBtn.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        if ("true".equals(savedAnswer)) trueBtn.setSelected(true);
        if ("false".equals(savedAnswer)) falseBtn.setSelected(true);

        radioGroup.add(trueBtn);
        radioGroup.add(falseBtn);
        questionArea.add(trueBtn);
        questionArea.add(falseBtn);
    }

    private void buildShortInput(String savedAnswer) {
        shortAnswerField = new JTextField(30);
        shortAnswerField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        shortAnswerField.setMaximumSize(new Dimension(400, 35));
        shortAnswerField.setAlignmentX(Component.LEFT_ALIGNMENT);
        if (savedAnswer != null) shortAnswerField.setText(savedAnswer);
        questionArea.add(shortAnswerField);
        shortAnswerField = shortAnswerField; // reference for saving
    }

    private void submitQuiz() {
        saveCurrentAnswer();

        // Check for unanswered questions
        long unanswered = quiz.getQuestions().stream()
                .filter(q -> !answers.containsKey(q.getId()) || answers.get(q.getId()).trim().isEmpty())
                .count();

        if (unanswered > 0) {
            int choice = JOptionPane.showConfirmDialog(this,
                    unanswered + " question(s) are unanswered. Submit anyway?",
                    "Unanswered Questions",
                    JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            if (choice != JOptionPane.YES_OPTION) return;
        }

        QuizAttempt attempt = gradingService.gradeAttempt(
                mainFrame.getCurrentStudent().getId(), quiz.getId(), answers);

        mainFrame.getResultPanel().showResult(attempt, quiz);
        mainFrame.showPanel("RESULT");
    }
}
