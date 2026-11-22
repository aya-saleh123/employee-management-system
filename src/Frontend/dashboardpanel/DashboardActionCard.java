package src.Frontend.dashboardpanel;

import src.Frontend.mainframe.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class DashboardActionCard extends JPanel {

    public DashboardActionCard(
            String title,
            String description,
            Runnable action) {

        setLayout(new BorderLayout(10, 0));

        setBackground(Theme.surface());

        setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                Theme.border(), 1
                        ),
                        new EmptyBorder(22, 22, 22, 22)
                )
        );

        // Text section
        JPanel textPanel = new JPanel();

        textPanel.setOpaque(false);

        textPanel.setLayout(
                new BoxLayout(textPanel, BoxLayout.Y_AXIS)
        );

        JLabel titleLabel = new JLabel(title);

        titleLabel.setFont(
                new Font("SansSerif", Font.BOLD, 17)
        );

        titleLabel.setForeground(Theme.text());

        JLabel descriptionLabel = new JLabel(description);

        descriptionLabel.setFont(
                new Font("SansSerif", Font.PLAIN, 13)
        );

        descriptionLabel.setForeground(Theme.muted());

        textPanel.add(titleLabel);
        textPanel.add(Box.createVerticalStrut(9));
        textPanel.add(descriptionLabel);

        // Subtle arrow
        JLabel arrow = new JLabel("→");

        arrow.setFont(
                new Font("SansSerif", Font.PLAIN, 22)
        );

        arrow.setForeground(Theme.PRIMARY);

        add(textPanel, BorderLayout.CENTER);
        add(arrow, BorderLayout.EAST);

        // Interaction
        setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        addMouseListener(new java.awt.event.MouseAdapter() {

            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                action.run();
            }

            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                setBorder(
                        BorderFactory.createCompoundBorder(
                                BorderFactory.createLineBorder(
                                        Theme.PRIMARY, 1
                                ),
                                new EmptyBorder(22, 22, 22, 22)
                        )
                );
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                setBorder(
                        BorderFactory.createCompoundBorder(
                                BorderFactory.createLineBorder(
                                        Theme.border(), 1
                                ),
                                new EmptyBorder(22, 22, 22, 22)
                        )
                );
            }
        });
    }
}