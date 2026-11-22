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

        setLayout(new BorderLayout());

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
                new GridLayout(2, 2, 16, 16));

        actions.setOpaque(false);

        actions.setMaximumSize(
                new Dimension(900, 260));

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
                        "Search & Update",
                        "Find and edit an employee record.",
                        () -> navigator.accept("Search & Update")));

        actions.add(
                new DashboardActionCard(
                        "Departments",
                        "View and manage departments.",
                        () -> navigator.accept("Departments")));

        content.add(actions);

        content.add(Box.createVerticalStrut(28));

        // WORKSPACE INFORMATION

        JPanel note = new JPanel(new BorderLayout());

        note.setBackground(Theme.subtle());

        note.setBorder(
                new EmptyBorder(17, 19, 17, 19));

        note.setMaximumSize(
                new Dimension(900, 75));

        note.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel noteContent = new JPanel();

        noteContent.setOpaque(false);

        noteContent.setLayout(
                new BoxLayout(noteContent, BoxLayout.Y_AXIS));

        JLabel noteTitle = new JLabel("Your workspace");

        noteTitle.setFont(
                new Font("SansSerif", Font.BOLD, 14));

        noteTitle.setForeground(Theme.text());

        JLabel noteDescription = new JLabel(
                "Use the navigation menu to access employee and department records.");

        noteDescription.setFont(
                new Font("SansSerif", Font.PLAIN, 12));

        noteDescription.setForeground(Theme.muted());

        noteContent.add(noteTitle);
        noteContent.add(Box.createVerticalStrut(5));
        noteContent.add(noteDescription);

        note.add(noteContent, BorderLayout.CENTER);

        content.add(note);

        add(content, BorderLayout.NORTH);
    }
}