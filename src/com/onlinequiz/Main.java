package com.onlinequiz;

import com.onlinequiz.service.QuizService;
import com.onlinequiz.storage.DataStore;
import com.onlinequiz.ui.MainFrame;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Load persisted data
        DataStore.getInstance().loadAll();

        // Seed sample quizzes if none exist
        new QuizService().seedSampleQuizzes();

        // Launch the GUI on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                // Fall back to default look Fand feel
            }

            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}
