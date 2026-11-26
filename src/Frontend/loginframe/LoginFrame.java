package src.Frontend.loginframe;

import src.Frontend.mainframe.MainFrame;
import src.Frontend.mainframe.Theme;
import src.Frontend.mainframe.RoundedButton;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    private JLabel errorLabel;

    public LoginFrame() {

        setTitle("EMS | Sign in");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setSize(920, 600);

        setMinimumSize(
                new Dimension(760, 520));

        setLocationRelativeTo(null);

        setContentPane(buildContent());
    }

    private JPanel buildContent() {

        JPanel root = new JPanel(
                new GridLayout(1, 2));

        root.setBackground(Theme.background());

        root.add(buildBrandPanel());
        root.add(buildLoginPanel());

        return root;
    }

    // ---------------------------------------------------------
    // LEFT BRAND PANEL
    // ---------------------------------------------------------

    private JPanel buildBrandPanel() {

        JPanel brand = new JPanel();

        brand.setLayout(
                new BoxLayout(brand, BoxLayout.Y_AXIS));

        brand.setBackground(Theme.PRIMARY);

        brand.setBorder(
                new EmptyBorder(65, 40, 55, 40));

        // Logo
        JLabel logo = new JLabel("EMS");

        logo.setFont(
                new Font("SansSerif", Font.BOLD, 24));

        logo.setForeground(Color.WHITE);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Main title
        JLabel title = new JLabel(
                "<html><div style='text-align:center;'>"
                        + "Employee<br>Management System"
                        + "</div></html>");

        title.setFont(
                new Font("SansSerif", Font.BOLD, 34));

        title.setForeground(Color.WHITE);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        title.setMaximumSize(
                new Dimension(470, 100));

        // Tagline
        JLabel tagline = new JLabel(
                "Made by Aya, Mariam, Yara and Toka. <3");

        tagline.setFont(
                new Font("SansSerif", Font.PLAIN, 16));

        tagline.setForeground(
                new Color(241, 237, 255));

        tagline.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Layout
        brand.add(Box.createVerticalGlue());

        brand.add(logo);

        brand.add(Box.createVerticalStrut(100));

        brand.add(title);

        brand.add(Box.createVerticalStrut(22));

        brand.add(tagline);

        brand.add(Box.createVerticalGlue());

        return brand;
    }

    // ---------------------------------------------------------
    // RIGHT LOGIN PANEL
    // ---------------------------------------------------------

    private JPanel buildLoginPanel() {

        JPanel formSide = new JPanel(
                new GridBagLayout());

        formSide.setBackground(Theme.surface());

        formSide.setBorder(
                new EmptyBorder(35, 55, 35, 55));

        JPanel form = new JPanel();

        form.setOpaque(false);

        form.setLayout(
                new BoxLayout(form, BoxLayout.Y_AXIS));

        JLabel heading = new JLabel(
                "Welcome back");

        heading.setFont(
                new Font("SansSerif", Font.BOLD, 29));

        heading.setForeground(Theme.text());

        JLabel subtitle = new JLabel(
                "Sign in to continue");

        subtitle.setFont(
                new Font("SansSerif", Font.PLAIN, 14));

        subtitle.setForeground(Theme.muted());

        // Username

        usernameField = new JTextField();

        styleTextField(usernameField);

        // Password

        passwordField = new JPasswordField();

        styleTextField(passwordField);

        // Show password

        JCheckBox showPassword = new JCheckBox(
                "Show password");

        showPassword.setOpaque(false);

        showPassword.setForeground(Theme.muted());

        showPassword.setFont(
                new Font("SansSerif", Font.PLAIN, 12));

        char defaultEchoChar = passwordField.getEchoChar();

        showPassword.addActionListener(e -> {
            passwordField.setEchoChar(
                    showPassword.isSelected() ? (char) 0 : defaultEchoChar);
        });

        errorLabel = new JLabel(" ");

        errorLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));

        errorLabel.setForeground(Theme.DANGER);

        // Login button

        RoundedButton loginButton = new RoundedButton(
                "Sign in",
                Theme.PRIMARY,
                Color.WHITE);

        loginButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));

        loginButton.setPreferredSize(new Dimension(300, 46));

        loginButton.addActionListener(e ->

        authenticate());

        // Assemble form

        form.add(heading);

        form.add(Box.createVerticalStrut(8));

        form.add(subtitle);

        form.add(Box.createVerticalStrut(35));

        form.add(fieldLabel("Username"));

        form.add(Box.createVerticalStrut(7));

        form.add(usernameField);

        form.add(Box.createVerticalStrut(18));

        form.add(fieldLabel("Password"));

        form.add(Box.createVerticalStrut(7));

        form.add(passwordField);

        form.add(Box.createVerticalStrut(8));

        form.add(showPassword);

        form.add(Box.createVerticalStrut(12));

        form.add(errorLabel);

        form.add(Box.createVerticalStrut(8));

        form.add(loginButton);

        form.add(Box.createVerticalStrut(18));

        JLabel demo = new JLabel(
                "Demo access: admin / admin123");

        demo.setFont(
                new Font("SansSerif", Font.PLAIN, 11));

        demo.setForeground(Theme.muted());

        form.add(demo);

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.CENTER;

        formSide.add(form, gbc);

        getRootPane().setDefaultButton(loginButton);

        return formSide;
    }

    // ---------------------------------------------------------
    // AUTHENTICATION
    // ---------------------------------------------------------

    private void authenticate() {

        String username = usernameField.getText().trim();

        String password = new String(
                passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {

            errorLabel.setText(
                    "Enter both your username and password.");

            return;
        }

        // Temporary demonstration credentials.
        // Replace this with real authentication later.

        if (username.equals("admin")
                && password.equals("admin123")) {

            dispose();

            new MainFrame(username).setVisible(true);

        } else {

            errorLabel.setText(
                    "Incorrect username or password.");

            passwordField.setText("");

            passwordField.requestFocusInWindow();
        }
    }

    // ---------------------------------------------------------
    // REUSABLE LOGIN COMPONENTS
    // ---------------------------------------------------------

    private JLabel fieldLabel(String text) {

        JLabel label = new JLabel(text);

        label.setFont(
                new Font("SansSerif", Font.BOLD, 12));

        label.setForeground(Theme.text());

        return label;
    }

    private void styleTextField(JTextField field) {

        field.setFont(
                new Font("SansSerif", Font.PLAIN, 14));

        field.setForeground(Theme.text());

        field.setBackground(Theme.surface());

        field.setCaretColor(Theme.PRIMARY);

        field.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                Theme.border(), 1),
                        new EmptyBorder(10, 12, 10, 12)));

        field.setPreferredSize(
                new Dimension(300, 43));

        field.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 43));
    }
}