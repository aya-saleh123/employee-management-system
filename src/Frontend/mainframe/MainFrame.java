package src.Frontend.mainframe;

import javax.swing.*;
import java.awt.*;

import src.Frontend.loginframe.LoginFrame;
import src.Frontend.settingspanel.SettingsPanel;
import src.Frontend.dashboardpanel.DashboardPanel;
import src.Frontend.employeetablepanel.EmployeeTablePanel;
import src.Frontend.employeetablepanel.EmployeeFormPanel;
import src.Frontend.departmentpanel.DepartmentPanel;
import src.Frontend.settingspanel.SettingsPanel;

public class MainFrame extends JFrame {

    private final String username;

    private String currentPage = "Dashboard";

    private JPanel pageHost;
    private CardLayout pageLayout;

    public MainFrame(String username) {

        this.username = username;

        setTitle("Employee Management System");

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setSize(1280, 800);

        setMinimumSize(
                new Dimension(1050, 680)
        );

        setLocationRelativeTo(null);

        rebuildShell();
    }

    private void rebuildShell() {

        JPanel shell =
                new JPanel(new BorderLayout());

        shell.setBackground(Theme.background());

        SidebarPanel sidebar = new SidebarPanel(
                currentPage,
                this::navigateTo,
                this::toggleTheme,
                this::logout
        );

        pageLayout = new CardLayout();

        pageHost = new JPanel(pageLayout);

        pageHost.setBackground(
                Theme.background()
        );

        addPages();

        shell.add(sidebar, BorderLayout.WEST);
        shell.add(pageHost, BorderLayout.CENTER);

        setContentPane(shell);

        pageLayout.show(
                pageHost,
                currentPage
        );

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
                new EmployeeFormPanel(),
                "Add Employee"
        );

        pageHost.add(
                new EmployeeTablePanel(
                        this::navigateTo
                ),
                "View Employees"
        );

       pageHost.add(
        new DepartmentPanel(),
        "Departments"
);

          pageHost.add(
                new SettingsPanel(
                        username,
                        this::setTheme,
                        this::logout
                ),
                "Settings"
        );
    }

    public void navigateTo(String page) {

        currentPage = page;

        rebuildShell();
    }
        private void setTheme(boolean dark) {

        if (Theme.dark != dark) {

            Theme.dark = dark;

            rebuildShell();
        }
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