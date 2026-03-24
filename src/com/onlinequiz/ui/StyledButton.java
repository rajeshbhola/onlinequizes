package com.onlinequiz.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class StyledButton extends JButton {
    private Color baseColor;
    private Color hoverColor;
    private Color pressColor;
    private Color currentBg;

    public StyledButton(String text, Color bg) {
        super(text);
        this.baseColor = bg;
        this.hoverColor = bg.brighter();
        this.pressColor = bg.darker();
        this.currentBg = bg;

        setFont(new Font("SansSerif", Font.BOLD, 14));
        setForeground(Color.WHITE);
        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setOpaque(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        setBorder(BorderFactory.createEmptyBorder(10, 28, 10, 28));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                currentBg = hoverColor;
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                currentBg = baseColor;
                repaint();
            }

            @Override
            public void mousePressed(MouseEvent e) {
                currentBg = pressColor;
                repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                currentBg = hoverColor;
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(isEnabled() ? currentBg : Color.GRAY);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
        g2.dispose();
        super.paintComponent(g);
    }
}
