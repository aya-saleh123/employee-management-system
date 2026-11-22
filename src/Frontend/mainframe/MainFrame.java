package src.Frontend.mainframe;

import javax.swing.*;
import java.awt.*;

import src.Frontend.loginframe.LoginFrame;
import src.Frontend.dashboardpanel.DashboardPanel;

public class MainFrame extends JFrame {

    private final String username;

    private String currentPage = "Dashboard";

    private JPanel pageHost;
    private CardLayout pageLayout;

    public MainFrame(String username) {

        this.username = username;

        setTitle("Employee Management System");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setSize(1280, 800);
        setMinimumSize(new Dimension(1050, 680));

        setLocationRelativeTo(null);

        rebuildShell();
    }

    private void rebuildShell() {

        JPanel shell = new JPanel(new BorderLayout());

        shell.setBackground(Theme.background());

        // Sidebar
        SidebarPanel sidebar = new SidebarPanel(
                currentPage,
                this::navigateTo,
                this::toggleTheme,
                this::logout
        );

        // Main content
        pageLayout = new CardLayout();

        pageHost = new JPanel(pageLayout);

        pageHost.setBackground(Theme.background());

        addPages();

        shell.add(sidebar, BorderLayout.WEST);
        shell.add(pageHost, BorderLayout.CENTER);

        setContentPane(shell);

        pageLayout.show(pageHost, currentPage);

        revalidate();
        repaint();
    }

    private void addPages() {

        pageHost.add(
                new DashboardPanel(
                        username,
                        this::navigateTo
                ),
                "Dashboard"
        );

        pageHost.add(
                new SimplePagePanel(
                        "Add Employee",
                        "Enter the employee's information to create a new record.",
                        "The employee form will be implemented here."
                ),
                "Add Employee"
        );

        pageHost.add(
                new SimplePagePanel(
                        "View Employees",
                        "Browse and review saved employee records.",
                        "The employee table will be implemented here."
                ),
                "View Employees"
        );

        pageHost.add(
                new SimplePagePanel(
                        "Search & Update",
                        "Find an employee and update their information.",
                        "The search and update form will be implemented here."
                ),
                "Search & Update"
        );

        pageHost.add(
                new SimplePagePanel(
                        "Departments",
                        "Create and manage company departments.",
                        "Department management will be implemented here."
                ),
                "Departments"
        );

        pageHost.add(
                new SimplePagePanel(
                        "Settings",
                        "Manage application preferences.",
                        "Application settings will be implemented here."
                ),
                "Settings"
        );
    }

    public void navigateTo(String page) {

        currentPage = page;

        rebuildShell();
    }

    private void toggleTheme() {

        Theme.dark = !Theme.dark;

        rebuildShell();
    }

    private void logout() {

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to log out?",
                "Confirm log out",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (choice == JOptionPane.YES_OPTION) {

            dispose();

            new LoginFrame().setVisible(true);
        }
    }
}