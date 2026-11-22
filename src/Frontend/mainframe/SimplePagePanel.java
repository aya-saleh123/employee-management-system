package src.Frontend.mainframe;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class SimplePagePanel extends JPanel {

    public SimplePagePanel(
            String title,
            String subtitle,
            String message) {

        setLayout(new BorderLayout());
        setBackground(Theme.background());

        setBorder(
                new EmptyBorder(38, 42, 38, 42)
        );

        JPanel content = new JPanel();

        content.setOpaque(false);
        content.setLayout(
                new BoxLayout(content, BoxLayout.Y_AXIS)
        );

        JLabel heading = new JLabel(title);

        heading.setFont(
                new Font("SansSerif", Font.BOLD, 28)
        );

        heading.setForeground(Theme.text());

        JLabel description = new JLabel(subtitle);

        description.setFont(
                new Font("SansSerif", Font.PLAIN, 14)
        );

        description.setForeground(Theme.muted());

        JPanel messagePanel = new JPanel(
                new BorderLayout()
        );

        messagePanel.setBackground(Theme.surface());

        messagePanel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                Theme.border()
                        ),
                        new EmptyBorder(22, 22, 22, 22)
                )
        );

        messagePanel.setMaximumSize(
                new Dimension(850, 100)
        );

        JLabel messageLabel = new JLabel(message);

        messageLabel.setFont(
                new Font("SansSerif", Font.PLAIN, 13)
        );

        messageLabel.setForeground(Theme.muted());

        messagePanel.add(
                messageLabel,
                BorderLayout.CENTER
        );

        messagePanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        content.add(heading);
        content.add(Box.createVerticalStrut(8));
        content.add(description);
        content.add(Box.createVerticalStrut(30));
        content.add(messagePanel);

        add(content, BorderLayout.NORTH);
    }
}