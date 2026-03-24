package com.onlinequiz.ui;

import com.onlinequiz.model.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ResultPanel extends JPanel {
    private final MainFrame mainFrame;

    private JLabel scoreLabel;
    private JLabel percentLabel;
    private JPanel gradeBar;
    private DefaultTableModel tableModel;
    private JTable resultTable;

    public ResultPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        setLayout(new BorderLayout());
        setBackground(new Color(245, 245, 250));
        buildUI();
    }

    private void buildUI() {
        // Header
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBackground(new Color(50, 50, 120));
        header.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel titleLabel = new JLabel("Quiz Complete!");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        header.add(titleLabel);
        header.add(Box.createVerticalStrut(10));

        scoreLabel = new JLabel("Score: 0 / 0");
        scoreLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        scoreLabel.setForeground(new Color(200, 220, 255));
        scoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        header.add(scoreLabel);
        header.add(Box.createVerticalStrut(8));

        percentLabel = new JLabel("0%");
        percentLabel.setFont(new Font("SansSerif", Font.BOLD, 28));
        percentLabel.setForeground(Color.WHITE);
        percentLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        header.add(percentLabel);
        header.add(Box.createVerticalStrut(10));

        gradeBar = new JPanel();
        gradeBar.setPreferredSize(new Dimension(300, 8));
        gradeBar.setMaximumSize(new Dimension(300, 8));
        gradeBar.setAlignmentX(Component.CENTER_ALIGNMENT);
        header.add(gradeBar);

        add(header, BorderLayout.NORTH);

        // Result table
        String[] columns = {"#", "Question", "Your Answer", "Correct Answer", "Result", "Points"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        resultTable = new JTable(tableModel);
        resultTable.setFont(new Font("SansSerif", Font.PLAIN, 13));
        resultTable.setRowHeight(30);
        resultTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        resultTable.getTableHeader().setBackground(new Color(230, 230, 240));

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        resultTable.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        resultTable.getColumnModel().getColumn(4).setCellRenderer(centerRenderer);
        resultTable.getColumnModel().getColumn(5).setCellRenderer(centerRenderer);

        resultTable.getColumnModel().getColumn(0).setPreferredWidth(30);
        resultTable.getColumnModel().getColumn(1).setPreferredWidth(250);
        resultTable.getColumnModel().getColumn(2).setPreferredWidth(120);
        resultTable.getColumnModel().getColumn(3).setPreferredWidth(120);
        resultTable.getColumnModel().getColumn(4).setPreferredWidth(60);
        resultTable.getColumnModel().getColumn(5).setPreferredWidth(60);

        JScrollPane scrollPane = new JScrollPane(resultTable);
        scrollPane.setBorder(new EmptyBorder(10, 20, 10, 20));
        add(scrollPane, BorderLayout.CENTER);

        // Bottom buttons
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        bottomPanel.setBackground(new Color(245, 245, 250));

        JButton backBtn =new StyledButton("Back to Quizzes", new Color(50, 50, 120));
        JButton rankBtn = new StyledButton("View Rankings", new Color(34, 139, 34));

        backBtn.addActionListener(e -> {
            mainFrame.getQuizListPanel().refresh();
            mainFrame.showPanel("QUIZ_LIST");
        });
        rankBtn.addActionListener(e -> {
            mainFrame.getRankingPanel().refresh();
            mainFrame.showPanel("RANKING");
        });

        bottomPanel.add(backBtn);
        bottomPanel.add(rankBtn);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private JButton createButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 28, 10, 28));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setOpaque(true);
        return btn;
    }

    public void showResult(QuizAttempt attempt, Quiz quiz) {
        scoreLabel.setText("Score: " + attempt.getScore() + " / " + attempt.getTotalPoints());
        double pct = attempt.getPercentage();
        percentLabel.setText(String.format("%.1f%%", pct));

        // Color-coded grade bar
        if (pct >= 70) {
            gradeBar.setBackground(new Color(46, 204, 113));
        } else if (pct >= 50) {
            gradeBar.setBackground(new Color(241, 196, 15));
        } else {
            gradeBar.setBackground(new Color(231, 76, 60));
        }

        // Populate table
        tableModel.setRowCount(0);
        List<Question> questions = quiz.getQuestions();
        List<AnswerRecord> records = attempt.getAnswers();

        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            AnswerRecord r = records.get(i);

            String yourAnswer = formatAnswer(q, r.getStudentAnswer());
            String correctAnswer = q.getCorrectAnswerDisplay();
            String result = r.isCorrect() ? "CORRECT" : "WRONG";
            String points = r.getPointsEarned() + "/" + q.getPoints();

            tableModel.addRow(new Object[]{i + 1, q.getText(), yourAnswer, correctAnswer, result, points});
        }
    }

    private String formatAnswer(Question q, String raw) {
        if (raw == null || raw.trim().isEmpty()) return "(no answer)";
        if (q instanceof MultipleChoiceQuestion) {
            try {
                int idx = Integer.parseInt(raw.trim());
                List<String> opts = ((MultipleChoiceQuestion) q).getOptions();
                if (idx >= 0 && idx < opts.size()) return opts.get(idx);
            } catch (NumberFormatException e) { /* fall through */ }
        }
        if (q instanceof TrueFalseQuestion) {
            return raw.trim().equalsIgnoreCase("true") ? "True" : "False";
        }
        return raw;
    }
}
