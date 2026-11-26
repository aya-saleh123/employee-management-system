package src.Frontend.mainframe;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.function.Consumer;

public class SidebarPanel extends JPanel {

    public SidebarPanel(
            String currentPage,
            Consumer<String> onNavigate,
            Runnable onThemeToggle,
            Runnable onLogout) {

        setLayout(new BorderLayout());

        setPreferredSize(new Dimension(225, 0));
        setBackground(Theme.sidebar());

        setBorder(
                BorderFactory.createMatteBorder(
                        0, 0, 0, 1, Theme.border()
                )
        );

        buildNavigation(
                currentPage,
                onNavigate
        );

        buildBottomActions(
                onThemeToggle,
                onLogout
        );
    }

    private void buildNavigation(
            String currentPage,
            Consumer<String> onNavigate) {

        JPanel top = new JPanel();

        top.setOpaque(false);
        top.setLayout(
                new BoxLayout(top, BoxLayout.Y_AXIS)
        );

        top.setBorder(
                new EmptyBorder(27, 17, 15, 17)
        );

        JLabel logo = new JLabel("EMS");

        logo.setForeground(Theme.text());
        logo.setFont(
                new Font("SansSerif", Font.BOLD, 23)
        );

        logo.setBorder(
                new EmptyBorder(0, 12, 27, 0)
        );

        top.add(logo);

        String[] items = {
                "Dashboard",
                "Add Employee",
                "View Employees",
                "Departments",
                "Settings"
        };

        String[] symbols = {
                "⌂", "+", "▤", "▦", "⚙"
        };

        for (int i = 0; i < items.length; i++) {

            String page = items[i];

            RoundedNavButton button =
                    new RoundedNavButton(
                            symbols[i] + "    " + page,
                            page.equals(currentPage)
                    );

            button.setAlignmentX(Component.LEFT_ALIGNMENT);

            button.addActionListener(
                    e -> onNavigate.accept(page)
            );

            top.add(button);
            top.add(Box.createVerticalStrut(7));
        }

        add(top, BorderLayout.NORTH);
    }

    private void buildBottomActions(
            Runnable onThemeToggle,
            Runnable onLogout) {

        JPanel bottom = new JPanel();

        bottom.setOpaque(false);
        bottom.setLayout(
                new BoxLayout(bottom, BoxLayout.Y_AXIS)
        );

        bottom.setBorder(
                new EmptyBorder(12, 17, 22, 17)
        );

        JSeparator separator = new JSeparator();

        separator.setForeground(Theme.border());

        bottom.add(separator);
        bottom.add(Box.createVerticalStrut(15));

        RoundedNavButton themeButton =
                new RoundedNavButton(
                        Theme.dark
                                ? "☼    Light mode"
                                : "◐    Dark mode",
                        false
                );

        themeButton.addActionListener(
                e -> onThemeToggle.run()
        );

        bottom.add(themeButton);
        bottom.add(Box.createVerticalStrut(7));

        RoundedNavButton logoutButton =
                new RoundedNavButton(
                        "↪    Log out",
                        false
                );

        logoutButton.addActionListener(
                e -> onLogout.run()
        );

        bottom.add(logoutButton);
        bottom.add(Box.createVerticalStrut(7));

        RoundedNavButton exitButton =
                new RoundedNavButton(
                        "✕    Exit",
                        false
                );

        exitButton.addActionListener(e -> {

            int choice = JOptionPane.showConfirmDialog(
                    SwingUtilities.getWindowAncestor(this),
                    "Are you sure you want to exit?",
                    "Confirm exit",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE
            );

            if (choice == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        bottom.add(exitButton);

        add(bottom, BorderLayout.SOUTH);
    }
}