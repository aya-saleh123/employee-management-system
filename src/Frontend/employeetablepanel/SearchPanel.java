package src.Frontend.employeetablepanel;

import javax.swing.*;
import java.awt.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import src.Backend.department.DepartmentName;
import src.Frontend.mainframe.Theme;

/**
 * Contains the employee search field, department filter, and refresh button.
 * SearchPanel reports changes to EmployeeTablePanel through the supplied callbacks.
 */
public class SearchPanel extends JPanel {

    private final JTextField searchField;
    private final JComboBox<String> departmentFilter;

    public SearchPanel(Runnable onSearchChanged, Runnable onRefresh) {

        super(new FlowLayout(FlowLayout.RIGHT, 8, 0));

        setBackground(Theme.background());

        // Search field

        searchField = new JTextField();

        searchField.setPreferredSize(new Dimension(200, 40));
        searchField.setFont(new Font("Inter", Font.PLAIN, 13));
        searchField.setBackground(Theme.surface());
        searchField.setForeground(Theme.text());
        searchField.setCaretColor(Theme.text());

        searchField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.border()),
                BorderFactory.createEmptyBorder(5, 12, 5, 12)
        ));

        searchField.putClientProperty(
                "JTextField.placeholderText",
                "Search employees..."
        );

        // Department filter

        departmentFilter = new JComboBox<>();

        departmentFilter.addItem("All Departments");

        for (DepartmentName department : DepartmentName.values()) {
            departmentFilter.addItem(department.name());
        }

        departmentFilter.setPreferredSize(new Dimension(155, 40));
        departmentFilter.setFont(new Font("Inter", Font.PLAIN, 12));
        departmentFilter.setBackground(Theme.surface());
        departmentFilter.setForeground(Theme.text());

        // Refresh button

        JButton refreshButton = new EmployeeTableButton(
                "↻ Refresh", 100, 40
        );

        refreshButton.addActionListener(e -> onRefresh.run());

        add(searchField);
        add(departmentFilter);
        add(refreshButton);

        // Search listener

        searchField.getDocument().addDocumentListener(new DocumentListener() {

            private void update() {
                onSearchChanged.run();
            }

            @Override
            public void insertUpdate(DocumentEvent e) {
                update();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                update();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                update();
            }
        });

        // Department listener

        departmentFilter.addActionListener(e -> onSearchChanged.run());
    }

    public String getSearchText() {
        return searchField.getText();
    }

    public String getSelectedDepartment() {
        return (String) departmentFilter.getSelectedItem();
    }
}
