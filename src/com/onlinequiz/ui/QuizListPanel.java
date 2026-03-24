package com.onlinequiz.ui;

import com.onlinequiz.model.Quiz;
import com.onlinequiz.service.QuizService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class QuizListPanel extends JPanel {
    private final MainFrame mainFrame;
    private final QuizService quizService = new QuizService();
    private JTable quizTable;
    private DefaultTableModel tableModel;
    private List<Quiz> quizzes;
    private JLabel welcomeLabel;

    public QuizListPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        setLayout(new BorderLayout());
        setBackground(new Color(245, 245, 250));
        buildUI();
    }

    private void buildUI() {
        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(50, 50, 120));
        headerPanel.setBorder(new EmptyBorder(15, 20, 15, 20));

        welcomeLabel = new JLabel("Welcome!");
        welcomeLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        welcomeLabel.setForeground(Color.WHITE);
        headerPanel.add(welcomeLabel, BorderLayout.WEST);

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setFont(new Font("SansSerif", Font.PLAIN, 13));
        logoutBtn.setFocusPainted(false);
        logoutBtn.addActionListener(e -> {
            mainFrame.setCurrentStudent(null);
            mainFrame.showPanel("LOGIN");
        });
        headerPanel.add(logoutBtn, BorderLayout.EAST);
        add(headerPanel, BorderLayout.NORTH);

        // Table
        String[] columns = {"#", "Quiz Title", "Description", "Questions", "Total Points"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        quizTable = new JTable(tableModel);
        quizTable.setFont(new Font("SansSerif", Font.PLAIN, 14));
        quizTable.setRowHeight(32);
        quizTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        quizTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 14));
        quizTable.getTableHeader().setBackground(new Color(230, 230, 240));

        // Center align number columns
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        quizTable.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        quizTable.getColumnModel().getColumn(3).setCellRenderer(centerRenderer);
        quizTable.getColumnModel().getColumn(4).setCellRenderer(centerRenderer);

        quizTable.getColumnModel().getColumn(0).setPreferredWidth(40);
        quizTable.getColumnModel().getColumn(1).setPreferredWidth(200);
        quizTable.getColumnModel().getColumn(2).setPreferredWidth(300);
        quizTable.getColumnModel().getColumn(3).setPreferredWidth(80);
        quizTable.getColumnModel().getColumn(4).setPreferredWidth(90);

        JScrollPane scrollPane = new JScrollPane(quizTable);
        scrollPane.setBorder(new EmptyBorder(15, 20, 10, 20));
        add(scrollPane, BorderLayout.CENTER);

        // Bottom buttons
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        bottomPanel.setBackground(new Color(245, 245, 250));

        JButton takeQuizBtn = new StyledButton("Take Quiz", new Color(50, 50, 120));
        JButton rankingsBtn = new StyledButton("View Rankings", new Color(34, 139, 34));

        takeQuizBtn.addActionListener(e -> {
            int row = quizTable.getSelectedRow();
            if (row < 0) {
                JOptionPane.showMessageDialog(this, "Please select a quiz first.", "No Selection", JOptionPane.WARNING_MESSAGE);
                return;
            }
            Quiz selected = quizzes.get(row);
            mainFrame.getQuizPanel().loadQuiz(selected);
            mainFrame.showPanel("QUIZ");
        });

        rankingsBtn.addActionListener(e -> {
            mainFrame.getRankingPanel().refresh();
            mainFrame.showPanel("RANKING");
        });

        bottomPanel.add(takeQuizBtn);
        bottomPanel.add(rankingsBtn);
        add(bottomPanel, BorderLayout.SOUTH);
    }


    public void refresh() {
        if (mainFrame.getCurrentStudent() != null) {
            welcomeLabel.setText("Welcome, " + mainFrame.getCurrentStudent().getDisplayName() + "!");
        }
        quizzes = quizService.getAllQuizzes();
        tableModel.setRowCount(0);
        for (int i = 0; i < quizzes.size(); i++) {
            Quiz q = quizzes.get(i);
            tableModel.addRow(new Object[]{i + 1, q.getTitle(), q.getDescription(), q.getQuestionCount(), q.getTotalPoints()});
        }
    }
}
