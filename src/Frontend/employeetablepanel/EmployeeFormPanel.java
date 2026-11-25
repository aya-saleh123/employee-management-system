package src.Frontend.employeetablepanel;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

import src.Backend.employee.*;
import src.Backend.department.*;
import src.Frontend.mainframe.Theme;

public class EmployeeFormPanel extends JPanel {

    private JTextField nameField;
    private JTextField ageField;
    private JTextField positionField;

    private JComboBox<DepartmentName> departmentBox;
    private JComboBox<String> typeBox;

    private JTextField value1Field;
    private JTextField value2Field;

    private JLabel value1Label;
    private JLabel value2Label;

    public EmployeeFormPanel() {

        setLayout(new BorderLayout());
        setBackground(Theme.background());
        setBorder(new EmptyBorder(30, 35, 30, 35));

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Theme.surface());
        form.setBorder(new EmptyBorder(25, 30, 25, 30));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        nameField = new JTextField();
        ageField = new JTextField();
        positionField = new JTextField();

        departmentBox = new JComboBox<>(
            DepartmentName.values()
        );

        typeBox = new JComboBox<>(
            new String[]{"Full-Time", "Part-Time"}
        );

        value1Field = new JTextField();
        value2Field = new JTextField();

        value1Label = new JLabel("Basic Salary:");
        value2Label = new JLabel("Bonus:");

        int row = 0;

        addField(form, gbc, row++, "Employee Name:", nameField);
        addField(form, gbc, row++, "Age:", ageField);
        addField(form, gbc, row++, "Position:", positionField);
        addField(form, gbc, row++, "Department:", departmentBox);
        addField(form, gbc, row++, "Employee Type:", typeBox);
        addField(form, gbc, row++, value1Label, value1Field);
        addField(form, gbc, row++, value2Label, value2Field);

        typeBox.addActionListener(e -> updateSalaryFields());

        JButton saveButton = new JButton("Save Employee");
        JButton clearButton = new JButton("Clear");

        saveButton.addActionListener(e -> saveEmployee());
        clearButton.addActionListener(e -> clearFields());

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttons.setOpaque(false);
        buttons.add(clearButton);
        buttons.add(saveButton);

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 2;

        form.add(buttons, gbc);

        JLabel title = new JLabel("Employee Information");
        title.setFont(new Font("SansSerif", Font.BOLD, 25));
        title.setForeground(Theme.text());

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.setOpaque(false);
        top.add(title);

        add(top, BorderLayout.NORTH);
        add(form, BorderLayout.CENTER);

        updateSalaryFields();
    }

    private void addField(
            JPanel panel,
            GridBagConstraints gbc,
            int row,
            String label,
            JComponent field) {

        addField(panel, gbc, row, new JLabel(label), field);
    }

    private void addField(
            JPanel panel,
            GridBagConstraints gbc,
            int row,
            JLabel label,
            JComponent field) {

        label.setForeground(Theme.text());

        gbc.gridy = row;
        gbc.gridx = 0;
        gbc.gridwidth = 1;
        gbc.weightx = 0.4;

        panel.add(label, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.6;

        field.setPreferredSize(new Dimension(200, 35));

        panel.add(field, gbc);
    }

    private void updateSalaryFields() {

        boolean fullTime =
            typeBox.getSelectedIndex() == 0;

        value1Label.setText(
            fullTime ? "Basic Salary:" : "Hourly Pay Rate:"
        );

        value2Label.setText(
            fullTime ? "Bonus:" : "Working Hours:"
        );

        value1Field.setText("");
        value2Field.setText("");
    }

    private void saveEmployee() {

        try {

            String name = nameField.getText().trim();
            String position = positionField.getText().trim();

            if (name.isEmpty() ||
                !name.matches("[\\p{L} ]+")) {

                throw new IllegalArgumentException(
                    "Enter a valid employee name."
                );
            }

            if (position.isEmpty() ||
                !position.matches("[\\p{L} ]+")) {

                throw new IllegalArgumentException(
                    "Enter a valid position."
                );
            }

            int age = Integer.parseInt(
                ageField.getText().trim()
            );

            if (age <= 0) {
                throw new IllegalArgumentException(
                    "Age must be positive."
                );
            }

            double value1 = Double.parseDouble(
                value1Field.getText().trim()
            );

            double value2 = Double.parseDouble(
                value2Field.getText().trim()
            );

            if (value1 < 0 || value2 < 0) {
                throw new IllegalArgumentException(
                    "Salary values cannot be negative."
                );
            }

            DepartmentName department =
                (DepartmentName) departmentBox.getSelectedItem();

            boolean fullTime =
                typeBox.getSelectedIndex() == 0;

            // ADD NEW EMPLOYEE
            // ID is generated automatically by Backend.

            if (fullTime) {

                new FullTimeEmployee(
                    name,
                    age,
                    position,
                    department,
                    value1,
                    value2
                );

            } else {

                new PartTimeEmployee(
                    name,
                    age,
                    position,
                    department,
                    value1,
                    value2
                );
            }

            JOptionPane.showMessageDialog(
                this,
                "Employee added successfully!"
            );

            clearFields();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter valid numeric values."
            );

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                this,
                e.getMessage(),
                "Validation Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void clearFields() {

        nameField.setText("");
        ageField.setText("");
        positionField.setText("");
        value1Field.setText("");
        value2Field.setText("");

        departmentBox.setSelectedIndex(0);
        typeBox.setSelectedIndex(0);
    }
}