package src.Frontend.settingspanel;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.function.Consumer;

import src.Frontend.mainframe.Theme;

/**
 * Settings page.
 *
 * Sections:
 *  1. Appearance          - Light / Dark segmented switch
 *  2. Account information - username, role, change password
 *  3. Session             - log out
 *
 * Follows the same design language as DepartmentPanel:
 * Poppins 24 heading, Inter body text, 10px cards, 1px borders,
 * 42px buttons, purple as the only dominant colour.
 */
public class SettingsPanel extends JPanel {

    private static final Color SUCCESS = Color.decode("#10B981");
    private static final Color ERROR = Color.decode("#EF4444");

    private static final int CONTENT_WIDTH = 820;

    private final String username;
    private final Consumer<Boolean> onThemeChange;
    private final Runnable onLogout;

    private JLabel statusLabel;
    private Timer statusTimer;

    /**
     * @param username      logged-in user
     * @param onThemeChange called with true for dark, false for light
     * @param onLogout      should show its own confirmation (MainFrame.logout does)
     */
    public SettingsPanel(
            String username,
            Consumer<Boolean> onThemeChange,
            Runnable onLogout) {

        this.username = username == null || username.isEmpty()
                ? "admin" : username;
        this.onThemeChange = onThemeChange;
        this.onLogout = onLogout;

        setLayout(new BorderLayout(0, 22));
        setBackground(Theme.background());
        setBorder(new EmptyBorder(30, 32, 28, 32));

        add(buildHeader(), BorderLayout.NORTH);
        add(buildBody(), BorderLayout.CENTER);
    }

    // ================= HEADER =================

    private JPanel buildHeader() {

        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setOpaque(false);

        JLabel title = new JLabel("Settings");
        title.setFont(new Font("Poppins", Font.BOLD, 24));
        title.setForeground(Theme.text());

        JLabel subtitle = new JLabel(
                "Manage application preferences and your account.");
        subtitle.setFont(new Font("Inter", Font.PLAIN, 13));
        subtitle.setForeground(Theme.muted());

        header.add(title);
        header.add(Box.createVerticalStrut(7));
        header.add(subtitle);

        return header;
    }

    // ================= BODY =================

    private JComponent buildBody() {

        JPanel column = new JPanel();
        column.setOpaque(false);
        column.setLayout(new BoxLayout(column, BoxLayout.Y_AXIS));

        column.add(buildAppearanceCard());
        column.add(Box.createVerticalStrut(18));
        column.add(buildAccountCard());
        column.add(Box.createVerticalStrut(18));
        column.add(buildSessionCard());

        // Keep the column pinned to the top-left instead of stretching.
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setOpaque(false);
        wrapper.add(column, BorderLayout.NORTH);

        JScrollPane scroll = new JScrollPane(
                wrapper,
                ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED,
                ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        scroll.setBorder(null);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        return scroll;
    }

    // ================= APPEARANCE =================

    private JPanel buildAppearanceCard() {

        Card card = new Card();

        card.add(sectionTitle("Appearance"));
        card.add(Box.createVerticalStrut(4));
        card.add(sectionDescription(
                "Choose how the application looks. "
                        + "You can also switch from the bottom of the sidebar."));
        card.add(Box.createVerticalStrut(18));

        JPanel options = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        options.setOpaque(false);
        options.setAlignmentX(Component.LEFT_ALIGNMENT);
        options.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));

        ModeButton light = new ModeButton("\u263C   Light", !Theme.dark);
        ModeButton dark = new ModeButton("\u25D0   Dark", Theme.dark);

        light.addActionListener(e -> {
            if (Theme.dark) {
                onThemeChange.accept(false);
            }
        });

        dark.addActionListener(e -> {
            if (!Theme.dark) {
                onThemeChange.accept(true);
            }
        });

        options.add(light);
        options.add(Box.createHorizontalStrut(10));
        options.add(dark);

        card.add(options);

        return card;
    }

    // ================= ACCOUNT =================

    private JPanel buildAccountCard() {

        Card card = new Card();

        card.add(sectionTitle("Account information"));
        card.add(Box.createVerticalStrut(4));
        card.add(sectionDescription("Details about the signed-in account."));
        card.add(Box.createVerticalStrut(18));

        // Identity row: avatar + name
        JPanel identity = new JPanel(new BorderLayout(14, 0));
        identity.setOpaque(false);
        identity.setAlignmentX(Component.LEFT_ALIGNMENT);
        identity.setMaximumSize(new Dimension(Integer.MAX_VALUE, 56));

        identity.add(new Avatar(username), BorderLayout.WEST);

        JPanel names = new JPanel();
        names.setOpaque(false);
        names.setLayout(new BoxLayout(names, BoxLayout.Y_AXIS));
        names.setBorder(new EmptyBorder(6, 0, 0, 0));

        JLabel name = new JLabel(capitalize(username));
        name.setFont(new Font("Inter", Font.BOLD, 15));
        name.setForeground(Theme.text());

        JLabel role = new JLabel("Administrator");
        role.setFont(new Font("Inter", Font.PLAIN, 13));
        role.setForeground(Theme.muted());

        names.add(name);
        names.add(Box.createVerticalStrut(2));
        names.add(role);

        identity.add(names, BorderLayout.CENTER);

        card.add(identity);
        card.add(Box.createVerticalStrut(16));

        card.add(infoRow("Username", username, null, true));
        card.add(infoRow("Role", "Administrator", null, true));

        ActionButton changePassword = new ActionButton(
                "Change Password", ActionButton.Kind.SECONDARY);
        changePassword.setPreferredSize(new Dimension(160, 42));
        changePassword.addActionListener(e -> showChangePasswordDialog());

        card.add(infoRow("Password", "\u2022\u2022\u2022\u2022\u2022\u2022\u2022\u2022",
                changePassword, false));

        statusLabel = new JLabel(" ");
        statusLabel.setFont(new Font("Inter", Font.PLAIN, 13));
        statusLabel.setForeground(SUCCESS);
        statusLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        card.add(Box.createVerticalStrut(10));
        card.add(statusLabel);

        return card;
    }

    private JPanel infoRow(
            String label,
            String value,
            JComponent trailing,
            boolean divider) {

        JPanel row = new JPanel(new BorderLayout(12, 0));
        row.setOpaque(false);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.setPreferredSize(new Dimension(100, 58));
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 58));

        if (divider) {
            row.setBorder(BorderFactory.createMatteBorder(
                    0, 0, 1, 0, Theme.border()));
        }

        JLabel key = new JLabel(label);
        key.setFont(new Font("Inter", Font.PLAIN, 13));
        key.setForeground(Theme.muted());
        key.setPreferredSize(new Dimension(150, 40));

        JLabel val = new JLabel(value);
        val.setFont(new Font("Inter", Font.PLAIN, 14));
        val.setForeground(Theme.text());

        row.add(key, BorderLayout.WEST);
        row.add(val, BorderLayout.CENTER);

        if (trailing != null) {
            JPanel right = new JPanel(new GridBagLayout());
            right.setOpaque(false);
            right.add(trailing);
            row.add(right, BorderLayout.EAST);
        }

        return row;
    }

    // ================= SESSION =================

    private JPanel buildSessionCard() {

        Card card = new Card();

        card.add(sectionTitle("Session"));
        card.add(Box.createVerticalStrut(4));
        card.add(sectionDescription(
                "Sign out of the application on this device."));
        card.add(Box.createVerticalStrut(18));

        ActionButton logout = new ActionButton(
                "\u21AA   Log Out", ActionButton.Kind.DANGER);
        logout.setPreferredSize(new Dimension(130, 42));
        logout.setAlignmentX(Component.LEFT_ALIGNMENT);
        logout.addActionListener(e -> onLogout.run());

        JPanel holder = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        holder.setOpaque(false);
        holder.setAlignmentX(Component.LEFT_ALIGNMENT);
        holder.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        holder.add(logout);

        card.add(holder);

        return card;
    }

    // ================= CHANGE PASSWORD DIALOG =================

    private void showChangePasswordDialog() {

        Window owner = SwingUtilities.getWindowAncestor(this);

        JDialog dialog = new JDialog(
                owner, "Change Password", Dialog.ModalityType.APPLICATION_MODAL);

        dialog.setResizable(false);

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(Theme.surface());
        content.setBorder(new EmptyBorder(24, 26, 22, 26));

        JLabel heading = new JLabel("Change Password");
        heading.setFont(new Font("Poppins", Font.BOLD, 18));
        heading.setForeground(Theme.text());
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel hint = new JLabel("Use at least 6 characters.");
        hint.setFont(new Font("Inter", Font.PLAIN, 13));
        hint.setForeground(Theme.muted());
        hint.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPasswordField current = passwordField();
        JPasswordField next = passwordField();
        JPasswordField confirm = passwordField();

        JCheckBox show = new JCheckBox("Show passwords");
        show.setOpaque(false);
        show.setFont(new Font("Inter", Font.PLAIN, 12));
        show.setForeground(Theme.muted());
        show.setAlignmentX(Component.LEFT_ALIGNMENT);

        char echo = current.getEchoChar();

        show.addActionListener(e -> {
            char c = show.isSelected() ? (char) 0 : echo;
            current.setEchoChar(c);
            next.setEchoChar(c);
            confirm.setEchoChar(c);
        });

        JLabel error = new JLabel(" ");
        error.setFont(new Font("Inter", Font.PLAIN, 12));
        error.setForeground(ERROR);
        error.setAlignmentX(Component.LEFT_ALIGNMENT);

        ActionButton cancel = new ActionButton(
                "Cancel", ActionButton.Kind.SECONDARY);
        cancel.setPreferredSize(new Dimension(110, 42));
        cancel.addActionListener(e -> dialog.dispose());

        ActionButton save = new ActionButton(
                "Update Password", ActionButton.Kind.PRIMARY);
        save.setPreferredSize(new Dimension(160, 42));

        save.addActionListener(e -> {

            String cur = new String(current.getPassword());
            String nw = new String(next.getPassword());
            String cf = new String(confirm.getPassword());

            String problem = validate(cur, nw, cf);

            if (problem != null) {
                error.setText(problem);
                return;
            }

            AccountStore.changePassword(nw);
            dialog.dispose();
            showStatus("Password updated successfully.");
        });

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttons.setOpaque(false);
        buttons.setAlignmentX(Component.LEFT_ALIGNMENT);
        buttons.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        buttons.add(cancel);
        buttons.add(save);

        content.add(heading);
        content.add(Box.createVerticalStrut(4));
        content.add(hint);
        content.add(Box.createVerticalStrut(20));

        content.add(fieldLabel("Current password"));
        content.add(Box.createVerticalStrut(6));
        content.add(current);
        content.add(Box.createVerticalStrut(14));

        content.add(fieldLabel("New password"));
        content.add(Box.createVerticalStrut(6));
        content.add(next);
        content.add(Box.createVerticalStrut(14));

        content.add(fieldLabel("Confirm new password"));
        content.add(Box.createVerticalStrut(6));
        content.add(confirm);
        content.add(Box.createVerticalStrut(10));

        content.add(show);
        content.add(Box.createVerticalStrut(8));
        content.add(error);
        content.add(Box.createVerticalStrut(12));
        content.add(buttons);

        dialog.setContentPane(content);
        dialog.getRootPane().setDefaultButton(save);
        dialog.setMinimumSize(new Dimension(400, 0));
        dialog.pack();
        dialog.setLocationRelativeTo(owner);

        SwingUtilities.invokeLater(current::requestFocusInWindow);

        dialog.setVisible(true);
    }

    private String validate(String current, String next, String confirm) {

        if (current.isEmpty() || next.isEmpty() || confirm.isEmpty()) {
            return "Please fill in all fields.";
        }

        if (!AccountStore.verify(current)) {
            return "Current password is incorrect.";
        }

        if (next.length() < 6) {
            return "New password must be at least 6 characters.";
        }

        if (next.equals(current)) {
            return "New password must be different from the current one.";
        }

        if (!next.equals(confirm)) {
            return "New passwords do not match.";
        }

        return null;
    }

    private void showStatus(String message) {

        statusLabel.setText(message);

        if (statusTimer != null) {
            statusTimer.stop();
        }

        statusTimer = new Timer(4000, e -> statusLabel.setText(" "));
        statusTimer.setRepeats(false);
        statusTimer.start();
    }

    // ================= SMALL HELPERS =================

    private JLabel sectionTitle(String text) {

        JLabel label = new JLabel(text);
        label.setFont(new Font("Poppins", Font.BOLD, 18));
        label.setForeground(Theme.text());
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private JLabel sectionDescription(String text) {

        JLabel label = new JLabel(text);
        label.setFont(new Font("Inter", Font.PLAIN, 13));
        label.setForeground(Theme.muted());
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private JLabel fieldLabel(String text) {

        JLabel label = new JLabel(text);
        label.setFont(new Font("Inter", Font.BOLD, 13));
        label.setForeground(Theme.text());
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private JPasswordField passwordField() {

        JPasswordField field = new JPasswordField();

        field.setFont(new Font("Inter", Font.PLAIN, 14));
        field.setForeground(Theme.text());
        field.setBackground(Theme.dark ? Theme.DARK_SUBTLE : Theme.surface());
        field.setCaretColor(Theme.PRIMARY);

        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.border()),
                new EmptyBorder(0, 12, 0, 12)));

        field.setPreferredSize(new Dimension(348, 40));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);

        return field;
    }

    private static String capitalize(String text) {

        if (text == null || text.isEmpty()) {
            return "";
        }

        return text.substring(0, 1).toUpperCase() + text.substring(1);
    }

    // ================= CUSTOM COMPONENTS =================

    /** White/dark surface with a 10px radius and a thin border. */
    private static class Card extends JPanel {

        Card() {
            setOpaque(false);
            setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
            setBorder(new EmptyBorder(22, 24, 22, 24));
            setAlignmentX(Component.LEFT_ALIGNMENT);
        }

        @Override
        public Dimension getMaximumSize() {
            return new Dimension(CONTENT_WIDTH, getPreferredSize().height);
        }

        @Override
        protected void paintComponent(Graphics graphics) {

            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            g.setColor(Theme.surface());
            g.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);

            g.setColor(Theme.border());
            g.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);

            g.dispose();
            super.paintComponent(graphics);
        }
    }

    /** Circle with the user's initial. */
    private static class Avatar extends JComponent {

        private final String initial;

        Avatar(String username) {
            this.initial = username.substring(0, 1).toUpperCase();
            setPreferredSize(new Dimension(48, 48));
        }

        @Override
        protected void paintComponent(Graphics graphics) {

            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            g.setRenderingHint(
                    RenderingHints.KEY_TEXT_ANTIALIASING,
                    RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

            g.setColor(Theme.PRIMARY);
            g.fillOval(0, 0, 47, 47);

            g.setColor(Color.WHITE);
            g.setFont(new Font("Inter", Font.BOLD, 19));

            FontMetrics fm = g.getFontMetrics();
            int x = (48 - fm.stringWidth(initial)) / 2;
            int y = (48 - fm.getHeight()) / 2 + fm.getAscent();
            g.drawString(initial, x, y);

            g.dispose();
        }
    }

    /** Light / Dark option. The active mode is filled purple. */
    private static class ModeButton extends JButton {

        private final boolean active;

        ModeButton(String text, boolean active) {

            super(text);
            this.active = active;

            setFont(new Font("Inter", Font.BOLD, 13));
            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setOpaque(false);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setPreferredSize(new Dimension(130, 42));
        }

        @Override
        protected void paintComponent(Graphics graphics) {

            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            if (active) {
                g.setColor(Theme.PRIMARY);
                g.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                setForeground(Color.WHITE);
            } else {
                g.setColor(getModel().isRollover()
                        ? Theme.hover() : Theme.subtle());
                g.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);

                g.setColor(Theme.border());
                g.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 8, 8);
                setForeground(Theme.text());
            }

            g.dispose();
            super.paintComponent(graphics);
        }
    }

    /** Primary / secondary / destructive button, 42px tall, 8px radius. */
    private static class ActionButton extends JButton {

        enum Kind { PRIMARY, SECONDARY, DANGER }

        private final Kind kind;

        ActionButton(String text, Kind kind) {

            super(text);
            this.kind = kind;

            setFont(new Font("Inter", Font.BOLD, 13));
            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setOpaque(false);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setPreferredSize(new Dimension(130, 42));
        }

        @Override
        protected void paintComponent(Graphics graphics) {

            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            boolean hover = getModel().isRollover();
            int w = getWidth();
            int h = getHeight();

            switch (kind) {

                case PRIMARY:
                    g.setColor(hover ? Theme.PRIMARY_HOVER : Theme.PRIMARY);
                    g.fillRoundRect(0, 0, w, h, 8, 8);
                    setForeground(Color.WHITE);
                    break;

                case SECONDARY:
                    g.setColor(hover ? Theme.hover() : Theme.surface());
                    g.fillRoundRect(0, 0, w, h, 8, 8);
                    g.setColor(Theme.border());
                    g.drawRoundRect(0, 0, w - 1, h - 1, 8, 8);
                    setForeground(Theme.text());
                    break;

                case DANGER:
                    if (hover) {
                        g.setColor(Theme.PINK);
                        g.fillRoundRect(0, 0, w, h, 8, 8);
                        setForeground(Color.WHITE);
                    } else {
                        g.setColor(Theme.surface());
                        g.fillRoundRect(0, 0, w, h, 8, 8);
                        g.setColor(Theme.PINK);
                        g.drawRoundRect(0, 0, w - 1, h - 1, 8, 8);
                        setForeground(Theme.PINK);
                    }
                    break;
            }

            g.dispose();
            super.paintComponent(graphics);
        }
    }
}