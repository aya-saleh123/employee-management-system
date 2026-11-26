package src.Frontend.employeetablepanel;

import javax.swing.JButton;
import javax.swing.BorderFactory;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import src.Frontend.mainframe.Theme;

/** Button styling used only by EmployeeTablePanel. */
public class EmployeeTableButton extends JButton {

    public EmployeeTableButton(String text, int width, int height) {
        super(text);

        setFont(new Font("Inter", Font.BOLD, 13));
        setForeground(Color.WHITE);
        setBackground(Color.decode("#5B43D6"));

        setPreferredSize(new Dimension(width, height));
        setMinimumSize(new Dimension(width, height));
        setMaximumSize(new Dimension(width, height));

        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setOpaque(false);

        setBorder(BorderFactory.createEmptyBorder(5, 12, 5, 12));
        setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        Color color = getBackground();
        if (getModel().isPressed()) {
            color = color.darker();
        } else if (getModel().isRollover()) {
            color = color.brighter();
        }

        g2.setColor(color);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 18, 18);
        g2.dispose();

        super.paintComponent(g);
    }
}
