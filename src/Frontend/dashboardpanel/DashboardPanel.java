package src.Frontend.dashboardpanel;
import src.Frontend.mainframe.Theme;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.function.Consumer;

public class DashboardPanel extends JPanel {

    public DashboardPanel(
            String username,
            Consumer<String> navigator) {

        setBackground(Theme.background());

        setBorder(
                new EmptyBorder(38, 42, 38, 42));

        JPanel content = new JPanel();

        content.setOpaque(false);

        content.setLayout(
                new BoxLayout(content, BoxLayout.Y_AXIS));

        // WELCOME SECTION

        String firstName = username;

        if (username != null && !username.isEmpty()) {

            firstName = username.substring(0, 1).toUpperCase()
                    + username.substring(1);
        }

        JLabel welcome = new JLabel(
                "Welcome back, " + firstName);

        welcome.setFont(
                new Font("SansSerif", Font.BOLD, 29));

        welcome.setForeground(Theme.text());

        JLabel subtitle = new JLabel(
                "Manage employee information and keep your workforce records organized.");

        subtitle.setFont(
                new Font("SansSerif", Font.PLAIN, 14));

        subtitle.setForeground(Theme.muted());

        JLabel date = new JLabel(
                LocalDate.now().format(
                        DateTimeFormatter.ofPattern(
                                "EEEE, dd MMMM yyyy")));

        date.setFont(
                new Font("SansSerif", Font.PLAIN, 12));

        date.setForeground(Theme.muted());

        content.add(welcome);
        content.add(Box.createVerticalStrut(9));
        content.add(subtitle);
        content.add(Box.createVerticalStrut(7));
        content.add(date);

        content.add(Box.createVerticalStrut(42));

        // MANAGEMENT SECTION

        JLabel sectionTitle = new JLabel(
                "Employee management");

        sectionTitle.setFont(
                new Font("SansSerif", Font.BOLD, 18));

        sectionTitle.setForeground(Theme.text());

        JLabel sectionDescription = new JLabel(
                "Choose a task to get started.");

        sectionDescription.setFont(
                new Font("SansSerif", Font.PLAIN, 13));

        sectionDescription.setForeground(Theme.muted());

        content.add(sectionTitle);
        content.add(Box.createVerticalStrut(8));
        content.add(sectionDescription);
        content.add(Box.createVerticalStrut(20));

        // NAVIGATION CARDS

        JPanel actions = new JPanel(
                new GridLayout(1, 3, 16, 16));

        actions.setOpaque(false);

        actions.setMaximumSize(
                new Dimension(900, 170));

        actions.setAlignmentX(Component.LEFT_ALIGNMENT);

        actions.add(
                new DashboardActionCard(
                        "Add Employee",
                        "Create a new employee record.",
                        () -> navigator.accept("Add Employee")));

        actions.add(
                new DashboardActionCard(
                        "View Employees",
                        "Browse the employee directory.",
                        () -> navigator.accept("View Employees")));

        actions.add(
                new DashboardActionCard(
                        "Departments",
                        "View and manage departments.",
                        () -> navigator.accept("Departments")));

        content.add(actions);

        // Center the content vertically (left-aligned horizontally)
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1;
        gbc.weighty = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.CENTER;

        add(content, gbc);

    }
}