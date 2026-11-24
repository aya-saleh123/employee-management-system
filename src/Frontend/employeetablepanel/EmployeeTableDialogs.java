package src.Frontend.employeetablepanel;

import javax.swing.*;
import java.awt.*;

import src.Frontend.mainframe.Theme;

/** Builds the themed information and confirmation dialogs for the employee table. */
public final class EmployeeTableDialogs {
    private EmployeeTableDialogs() { }

    private static Color dialogBackground() {
        return Theme.dark ? Color.decode("#25213F") : Color.decode("#FFFFFF");
    }

    // ================= THEMED MESSAGE =================

    public static void showThemedMessage(Component parent, 
            String title,
            String message,
            int messageType) {

        JDialog dialog = createThemedDialog(title, parent);

        JPanel content = createDialogContent();

        JLabel heading = createDialogHeading(title);

        JPanel messagePanel = new JPanel(
                new BorderLayout(14, 0)
        );

        messagePanel.setBackground(dialogBackground());

        JLabel icon = new JLabel(
                new EmployeeTableIcons.MessageIcon(messageType)
        );

        JLabel messageLabel = createMessageLabel(message);

        messagePanel.add(icon, BorderLayout.WEST);
        messagePanel.add(messageLabel, BorderLayout.CENTER);

        JButton okayButton = new EmployeeTableButton(
                "Okay", 100, 38
        );

        JPanel buttonPanel = new JPanel(new FlowLayout(
                FlowLayout.RIGHT, 0, 0
        ));

        buttonPanel.setBackground(dialogBackground());
        buttonPanel.add(okayButton);

        okayButton.addActionListener(e -> dialog.dispose());

        content.add(heading, BorderLayout.NORTH);
        content.add(messagePanel, BorderLayout.CENTER);
        content.add(buttonPanel, BorderLayout.SOUTH);

        dialog.setContentPane(content);
        dialog.setSize(390, 190);
        dialog.setLocationRelativeTo(parent);
        dialog.setVisible(true);
    }

    // ================= THEMED CONFIRMATION =================

    public static boolean showThemedConfirmation(Component parent, 
            String title,
            String message) {

        final boolean[] confirmed = {false};

        JDialog dialog = createThemedDialog(title, parent);

        JPanel content = createDialogContent();

        JLabel heading = createDialogHeading(title);

        JPanel messagePanel = new JPanel(
                new BorderLayout(14, 0)
        );

        messagePanel.setBackground(dialogBackground());

        // Purple warning icon

        JLabel icon = new JLabel(
                new EmployeeTableIcons.MessageIcon(JOptionPane.WARNING_MESSAGE)
        );

        // Plain label: no text box and no border

        JLabel messageLabel = createMessageLabel(message);

        messagePanel.add(icon, BorderLayout.WEST);
        messagePanel.add(messageLabel, BorderLayout.CENTER);

        // Both buttons use Primary Dark

        JButton cancelButton = new EmployeeTableButton(
                "Cancel", 100, 38
        );

        JButton deleteButton = new EmployeeTableButton(
                "Delete", 100, 38
        );

        JPanel buttonPanel = new JPanel(new FlowLayout(
                FlowLayout.RIGHT, 8, 0
        ));

        buttonPanel.setBackground(dialogBackground());

        buttonPanel.add(cancelButton);
        buttonPanel.add(deleteButton);

        cancelButton.addActionListener(
                e -> dialog.dispose()
        );

        deleteButton.addActionListener(e -> {
            confirmed[0] = true;
            dialog.dispose();
        });

        content.add(heading, BorderLayout.NORTH);
        content.add(messagePanel, BorderLayout.CENTER);
        content.add(buttonPanel, BorderLayout.SOUTH);

        dialog.setContentPane(content);
        dialog.setSize(410, 190);
        dialog.setLocationRelativeTo(parent);
        dialog.setVisible(true);

        return confirmed[0];
    }

    // ================= DIALOG HELPERS =================

    private static JDialog createThemedDialog(String title, Component parent) {

        Window owner = SwingUtilities.getWindowAncestor(parent);

        JDialog dialog = new JDialog(
                owner,
                title,
                Dialog.ModalityType.APPLICATION_MODAL
        );

        dialog.setUndecorated(true);

        return dialog;
    }

    private static JPanel createDialogContent() {

        JPanel content = new JPanel(new BorderLayout(0, 18));

        content.setBackground(dialogBackground());

        content.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        Theme.dark
                                ? Color.decode("#5B43D6")
                                : Color.decode("#E7E1F2"),
                        1
                ),
                BorderFactory.createEmptyBorder(
                        20, 22, 18, 22
                )
        ));

        return content;
    }

    private static JLabel createDialogHeading(String title) {

        JLabel heading = new JLabel(title);

        heading.setFont(new Font(
                "Poppins", Font.BOLD, 16
        ));

        heading.setForeground(Theme.text());

        return heading;
    }

    private static JLabel createMessageLabel(String message) {

        JLabel label = new JLabel(
                "<html><div style='width:270px;'>"
                        + message.replace("\n", "<br>")
                        + "</div></html>"
        );

        label.setFont(new Font(
                "Inter", Font.PLAIN, 13
        ));

        label.setForeground(Theme.text());

        return label;
    }

}
