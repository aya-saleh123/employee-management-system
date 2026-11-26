package src.Frontend.loginframe;

import src.Frontend.mainframe.MainFrame;
import src.Frontend.mainframe.Theme;
import src.Frontend.mainframe.RoundedButton;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.InputStream;
import javax.imageio.ImageIO;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    private JLabel errorLabel;

    public LoginFrame() {

        setTitle("EMS | Sign in");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setSize(960, 620);

        setMinimumSize(
                new Dimension(800, 540));

        setLocationRelativeTo(null);

        setContentPane(buildContent());
    }

    private JPanel buildContent() {

        JPanel root = new JPanel();

        root.setBackground(Theme.surface());

        // Login area (left) and logo area (right), half and half
        JPanel body = new JPanel(new GridLayout(1, 2, 0, 0));

        body.add(buildLoginPanel());
        body.add(new ArtPanel());

        // Small round red exit button, top-right corner of the page
        ExitButton exitButton = new ExitButton();

        exitButton.addActionListener(e -> confirmExit());

        final int margin = 16;
        final int exitSize = 36;

        root.setLayout(new LayoutManager() {

            @Override
            public void addLayoutComponent(String name, Component comp) { }

            @Override
            public void removeLayoutComponent(Component comp) { }

            @Override
            public Dimension preferredLayoutSize(Container parent) {
                return new Dimension(960, 620);
            }

            @Override
            public Dimension minimumLayoutSize(Container parent) {
                return new Dimension(800, 540);
            }

            @Override
            public void layoutContainer(Container parent) {

                int w = parent.getWidth();
                int h = parent.getHeight();

                body.setBounds(0, 0, w, h);

                exitButton.setBounds(
                        w - margin - exitSize,
                        margin,
                        exitSize, exitSize);
            }
        });

        // First added = painted on top
        root.add(exitButton);
        root.add(body);

        return root;
    }

    // ---------------------------------------------------------
    // LOGIN FORM (LEFT SIDE OF THE CARD)
    // ---------------------------------------------------------

    private JPanel buildLoginPanel() {

        JPanel formSide = new JPanel(
                new GridBagLayout());

        formSide.setBackground(Theme.surface());

        formSide.setBorder(
                new EmptyBorder(30, 50, 30, 50));

        JPanel form = new JPanel();

        form.setOpaque(false);

        form.setLayout(
                new BoxLayout(form, BoxLayout.Y_AXIS));

        JLabel heading = new JLabel(
                "Login", SwingConstants.CENTER);

        heading.setFont(
                new Font("SansSerif", Font.BOLD, 28));

        heading.setForeground(Theme.text());

        stretch(heading);

        JLabel subtitle = new JLabel(
                "Enter your credentials to get in",
                SwingConstants.CENTER);

        subtitle.setFont(
                new Font("SansSerif", Font.PLAIN, 12));

        subtitle.setForeground(Theme.muted());

        stretch(subtitle);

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

        showPassword.setAlignmentX(Component.LEFT_ALIGNMENT);

        char defaultEchoChar = passwordField.getEchoChar();

        showPassword.addActionListener(e -> {
            passwordField.setEchoChar(
                    showPassword.isSelected() ? (char) 0 : defaultEchoChar);
        });

        errorLabel = new JLabel(" ");

        errorLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));

        errorLabel.setForeground(Theme.DANGER);

        errorLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Login button (purple)

        RoundedButton loginButton = new RoundedButton(
                "Login",
                Theme.PRIMARY,
                Color.WHITE);

        loginButton.setAlignmentX(Component.LEFT_ALIGNMENT);

        loginButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));

        loginButton.setPreferredSize(new Dimension(300, 44));

        loginButton.addActionListener(e ->

        authenticate());

        // Assemble form

        form.add(heading);

        form.add(Box.createVerticalStrut(6));

        form.add(subtitle);

        form.add(Box.createVerticalStrut(30));

        form.add(fieldLabel("Username"));

        form.add(Box.createVerticalStrut(7));

        form.add(usernameField);

        form.add(Box.createVerticalStrut(16));

        form.add(fieldLabel("Password"));

        form.add(Box.createVerticalStrut(7));

        form.add(passwordField);

        form.add(Box.createVerticalStrut(8));

        form.add(showPassword);

        form.add(Box.createVerticalStrut(10));

        form.add(errorLabel);

        form.add(Box.createVerticalStrut(8));

        form.add(loginButton);

        form.add(Box.createVerticalStrut(10));

        form.add(Box.createVerticalStrut(18));

        JLabel demo = new JLabel(
                "Demo access: admin / admin123",
                SwingConstants.CENTER);

        demo.setFont(
                new Font("SansSerif", Font.PLAIN, 11));

        demo.setForeground(Theme.muted());

        stretch(demo);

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

    private void confirmExit() {

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to exit?",
                "Exit",
                JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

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

    /** Makes a centered label span the full form width. */
    private void stretch(JLabel label) {

        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        label.setMaximumSize(
                new Dimension(Integer.MAX_VALUE,
                        label.getPreferredSize().height));
    }

    private JLabel fieldLabel(String text) {

        JLabel label = new JLabel(text);

        label.setFont(
                new Font("SansSerif", Font.BOLD, 12));

        label.setForeground(Theme.text());

        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        return label;
    }

    private void styleTextField(JTextField field) {

        field.setFont(
                new Font("SansSerif", Font.PLAIN, 14));

        field.setForeground(Theme.text());

        // Soft filled field, no outline (matches the reference)
        field.setBackground(Theme.subtle());

        field.setCaretColor(Theme.PRIMARY);

        field.setBorder(
                new EmptyBorder(11, 14, 11, 14));

        field.setAlignmentX(Component.LEFT_ALIGNMENT);

        field.setPreferredSize(
                new Dimension(300, 43));

        field.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 43));
    }

    // ---------------------------------------------------------
    // ARTWORK PANEL (RIGHT SIDE OF THE CARD)
    // ---------------------------------------------------------

    private static class ArtPanel extends JPanel {

        private static final String BG_NAME = "login_bg.jpg";

        private final UserIcon userIcon = new UserIcon(170);

        private final BufferedImage background = loadBackground();

        /** Tries the classpath first, then the source folder. */
        private static BufferedImage loadBackground() {

            try (InputStream in =
                    LoginFrame.class.getResourceAsStream(BG_NAME)) {

                if (in != null) {
                    return ImageIO.read(in);
                }

            } catch (Exception ignored) { }

            String[] paths = {
                    "src/Frontend/loginframe/" + BG_NAME,
                    "employee-management-system-main/src/Frontend/loginframe/" + BG_NAME,
                    BG_NAME
            };

            for (String path : paths) {

                try {

                    File file = new File(path);

                    if (file.exists()) {
                        return ImageIO.read(file);
                    }

                } catch (Exception ignored) { }
            }

            return null;
        }

        ArtPanel() {
            setOpaque(true);
            setBackground(Theme.PRIMARY);
        }

        @Override
        protected void paintComponent(Graphics g) {

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setRenderingHint(
                    RenderingHints.KEY_TEXT_ANTIALIASING,
                    RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();

            // Solid purple fallback if the image can't be found
            g2.setColor(Theme.PRIMARY);

            g2.fillRect(0, 0, w, h);

            if (background != null) {

                // "Cover" scaling: fill the panel, crop the overflow
                double scale = Math.max(
                        (double) w / background.getWidth(),
                        (double) h / background.getHeight());

                int drawW = (int) Math.ceil(background.getWidth() * scale);
                int drawH = (int) Math.ceil(background.getHeight() * scale);

                g2.setRenderingHint(
                        RenderingHints.KEY_INTERPOLATION,
                        RenderingHints.VALUE_INTERPOLATION_BICUBIC);

                g2.drawImage(
                        background,
                        (w - drawW) / 2,
                        (h - drawH) / 2,
                        drawW, drawH, null);

                // Soft dark purple tint so the white text stays readable
                g2.setColor(new Color(40, 20, 110, 110));

                g2.fillRect(0, 0, w, h);
            }

            // Stack: logo, avatar, title, tagline - centered vertically
            Font logoFont = new Font("SansSerif", Font.BOLD, 24);
            Font titleFont = new Font("SansSerif", Font.BOLD, 32);
            Font tagFont = new Font("SansSerif", Font.PLAIN, 16);

            int logoH = 24;
            int gap1 = 40;
            int iconH = userIcon.getIconHeight();
            int gap2 = 40;
            int titleLine = 40;
            int gap3 = 20;
            int tagH = 16;

            int total = logoH + gap1 + iconH + gap2
                    + titleLine * 2 + gap3 + tagH;

            int y = Math.max(20, (h - total) / 2);

            int cx = w / 2;

            g2.setColor(Color.WHITE);

            // Logo
            g2.setFont(logoFont);
            drawCentered(g2, "EMS", cx, y + logoH - 4);
            y += logoH + gap1;

            // Avatar
            userIcon.paintIcon(
                    this, g2,
                    cx - userIcon.getIconWidth() / 2, y);
            y += iconH + gap2;

            // Title
            g2.setFont(titleFont);
            drawCentered(g2, "Employee", cx, y + 30);
            drawCentered(g2, "Management System", cx, y + 30 + titleLine);
            y += titleLine * 2 + gap3;

            // Tagline
            g2.setFont(tagFont);
            g2.setColor(new Color(241, 237, 255));
            drawCentered(g2,
                    "Made by Aya, Mariam, Yara and Toka. <3",
                    cx, y + 14);

            g2.dispose();
        }

        private void drawCentered(
                Graphics2D g2, String text, int cx, int baseline) {

            FontMetrics fm = g2.getFontMetrics();

            g2.drawString(
                    text,
                    cx - fm.stringWidth(text) / 2,
                    baseline);
        }
    }

    // ---------------------------------------------------------
    // SMALL ROUND EXIT BUTTON
    // ---------------------------------------------------------

    private static class ExitButton extends JButton {

        ExitButton() {

            setToolTipText("Exit");

            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);

            setCursor(Cursor.getPredefinedCursor(
                    Cursor.HAND_CURSOR));
        }

        @Override
        protected void paintComponent(Graphics g) {

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();

            g2.setColor(getModel().isRollover()
                    ? Theme.DANGER.darker()
                    : Theme.DANGER);

            g2.fillOval(0, 0, w - 1, h - 1);

            // White X
            g2.setColor(Color.WHITE);

            g2.setStroke(new BasicStroke(
                    2f,
                    BasicStroke.CAP_ROUND,
                    BasicStroke.JOIN_ROUND));

            int pad = w * 32 / 100;

            g2.drawLine(pad, pad, w - pad - 1, h - pad - 1);
            g2.drawLine(w - pad - 1, pad, pad, h - pad - 1);

            g2.dispose();
        }
    }

    // ---------------------------------------------------------
    // WHITE "UNKNOWN USER" AVATAR ICON
    // ---------------------------------------------------------

    private static class UserIcon implements Icon {

        private final int size;

        UserIcon(int size) {
            this.size = size;
        }

        @Override
        public int getIconWidth() {
            return size;
        }

        @Override
        public int getIconHeight() {
            return size;
        }

        @Override
        public void paintIcon(Component c, Graphics g, int x, int y) {

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setColor(Color.WHITE);

            g2.setStroke(new BasicStroke(
                    size / 28f,
                    BasicStroke.CAP_ROUND,
                    BasicStroke.JOIN_ROUND));

            // Outer circle
            g2.drawOval(x + 1, y + 1, size - 3, size - 3);

            // Head
            int head = size * 36 / 100;
            g2.fillOval(
                    x + (size - head) / 2,
                    y + size * 20 / 100,
                    head, head);

            // Shoulders, clipped to the circle
            g2.setClip(new Ellipse2D.Float(
                    x + 3, y + 3, size - 6, size - 6));

            int bodyW = size * 64 / 100;
            g2.fillOval(
                    x + (size - bodyW) / 2,
                    y + size * 62 / 100,
                    bodyW, bodyW);

            g2.dispose();
        }
    }
}