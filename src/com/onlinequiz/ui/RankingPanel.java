package com.onlinequiz.ui;

import com.onlinequiz.model.Quiz;
import com.onlinequiz.service.QuizService;
import com.onlinequiz.service.RankingService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class RankingPanel extends JPanel {
    private final MainFrame mainFrame;
    private final QuizService quizService = new QuizService();
    private final RankingService rankingService = new RankingService();

    private JComboBox<String> quizSelector;
    private DefaultTableModel tableModel;
    private JTable rankTable;
    private List<Quiz> quizzes;

    public RankingPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        setLayout(new BorderLayout());
        setBackground(new Color(245, 245, 250));
        buildUI();
    }

    private void buildUI() {
        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(50, 50, 120));
        header.setBorder(new EmptyBorder(15, 20, 15, 20));

        JLabel titleLabel = new JLabel("Leaderboard");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        header.add(titleLabel, BorderLayout.WEST);

        JButton backBtn = new JButton("Back to Quizzes");
        backBtn.setFont(new Font("SansSerif", Font.PLAIN, 13));
        backBtn.setFocusPainted(false);
        backBtn.addActionListener(e -> {
            mainFrame.getQuizListPanel().refresh();
            mainFrame.showPanel("QUIZ_LIST");
        });
        header.add(backBtn, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        // Quiz selector
        JPanel selectorPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        selectorPanel.setBackground(new Color(245, 245, 250));
        selectorPanel.add(new JLabel("Select Quiz:"));
        quizSelector = new JComboBox<>();
        quizSelector.setFont(new Font("SansSerif", Font.PLAIN, 14));
        quizSelector.setPreferredSize(new Dimension(300, 30));
        quizSelector.addActionListener(e -> loadRankings());
        selectorPanel.add(quizSelector);
        add(selectorPanel, BorderLayout.BEFORE_FIRST_LINE);

        // Need to use a wrapper to place both header and selector at top
        JPanel topWrapper = new JPanel(new BorderLayout());
        topWrapper.add(header, BorderLayout.NORTH);
        topWrapper.add(selectorPanel, BorderLayout.SOUTH);
        add(topWrapper, BorderLayout.NORTH);

        // Rank table
        String[] columns = {"Rank", "Student Name", "Score", "Total Points", "Percentage"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        rankTable = new JTable(tableModel);
        rankTable.setFont(new Font("SansSerif", Font.PLAIN, 14));
        rankTable.setRowHeight(32);
        rankTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 14));
        rankTable.getTableHeader().setBackground(new Color(230, 230, 240));

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < 5; i++) {
            rankTable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        rankTable.getColumnModel().getColumn(0).setPreferredWidth(60);
        rankTable.getColumnModel().getColumn(1).setPreferredWidth(200);
        rankTable.getColumnModel().getColumn(2).setPreferredWidth(80);
        rankTable.getColumnModel().getColumn(3).setPreferredWidth(100);
        rankTable.getColumnModel().getColumn(4).setPreferredWidth(100);

        JScrollPane scrollPane = new JScrollPane(rankTable);
        scrollPane.setBorder(new EmptyBorder(10, 20, 20, 20));
        add(scrollPane, BorderLayout.CENTER);
    }

    public void refresh() {
        quizzes = quizService.getAllQuizzes();
        quizSelector.removeAllItems();
        quizSelector.addItem("-- Overall Rankings --");
        for (Quiz q : quizzes) {
            quizSelector.addItem(q.getTitle());
        }
        loadRankings();
    }

    private void loadRankings() {
        int selectedIdx = quizSelector.getSelectedIndex();
        List<RankingService.RankEntry> entries;

        if (selectedIdx <= 0) {
            entries = rankingService.getOverallRankings();
        } else {
            Quiz selectedQuiz = quizzes.get(selectedIdx - 1);
            entries = rankingService.getRankingsForQuiz(selectedQuiz.getId());
        }

        tableModel.setRowCount(0);
        if (entries.isEmpty()) {
            tableModel.addRow(new Object[]{"", "No rankings available yet", "", "", ""});
            return;
        }

        for (RankingService.RankEntry entry : entries) {
            String rankDisplay;
            if (entry.rank == 1) rankDisplay = "1st";
            else if (entry.rank == 2) rankDisplay = "2nd";
            else if (entry.rank == 3) rankDisplay = "3rd";
            else rankDisplay = entry.rank + "th";

            tableModel.addRow(new Object[]{
                    rankDisplay,
                    entry.studentName,
                    entry.score,
                    entry.totalPoints,
                    String.format("%.1f%%", entry.percentage)
            });
        }

        // Highlight current student's row
        String currentName = mainFrame.getCurrentStudent() != null
                ? mainFrame.getCurrentStudent().getDisplayName() : "";
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            if (currentName.equals(tableModel.getValueAt(i, 1))) {
                rankTable.setRowSelectionInterval(i, i);
                break;
            }
        }
    }
}
