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

    private int selectedEmployeeId = -1;

    private final boolean updateMode;
    private final Runnable onUpdateSuccess;

    public EmployeeFormPanel() {
        this(false, null);
    }

    public EmployeeFormPanel(boolean updateMode) {
        this(updateMode, null);
    }

    public EmployeeFormPanel(
            boolean updateMode,
            Runnable onUpdateSuccess) {

        this.updateMode = updateMode;
        this.onUpdateSuccess = onUpdateSuccess;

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

        addField(form, gbc, row++,
                "Employee Name:", nameField);

        addField(form, gbc, row++,
                "Age:", ageField);

        addField(form, gbc, row++,
                "Position:", positionField);

        addField(form, gbc, row++,
                "Department:", departmentBox);

        addField(form, gbc, row++,
                "Employee Type:", typeBox);

        addField(form, gbc, row++,
                value1Label, value1Field);

        addField(form, gbc, row++,
                value2Label, value2Field);

        typeBox.addActionListener(
                e -> updateSalaryFields()
        );

        JButton saveButton =
                new JButton("Save Employee");

        JButton updateButton =
                new JButton("Update Employee");

        JButton clearButton =
                new JButton("Clear");

        saveButton.setVisible(!updateMode);
        updateButton.setVisible(updateMode);

        saveButton.addActionListener(
                e -> saveEmployee(false)
        );

        updateButton.addActionListener(
                e -> saveEmployee(true)
        );

        clearButton.addActionListener(
                e -> clearFields()
        );

        JPanel buttons =
                new JPanel(new FlowLayout(FlowLayout.RIGHT));

        buttons.setOpaque(false);

        buttons.add(clearButton);
        buttons.add(saveButton);
        buttons.add(updateButton);

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 2;

        form.add(buttons, gbc);

        JLabel title = new JLabel(
                updateMode
                        ? "Update Employee Information"
                        : "Employee Information"
        );

        title.setFont(
                new Font("SansSerif", Font.BOLD, 25)
        );

        title.setForeground(Theme.text());

        JPanel top =
                new JPanel(new FlowLayout(FlowLayout.LEFT));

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

        addField(
                panel,
                gbc,
                row,
                new JLabel(label),
                field
        );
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

        field.setPreferredSize(
                new Dimension(200, 35)
        );

        panel.add(field, gbc);
    }

    private void updateSalaryFields() {

        boolean fullTime =
                typeBox.getSelectedIndex() == 0;

        value1Label.setText(
                fullTime
                        ? "Basic Salary:"
                        : "Hourly Pay Rate:"
        );

        value2Label.setText(
                fullTime
                        ? "Bonus:"
                        : "Working Hours:"
        );

        value1Field.setText("");
        value2Field.setText("");
    }

    public void loadEmployeeForUpdate(Employee employee) {

        if (employee == null) {
            return;
        }

        selectedEmployeeId = employee.getId();

        nameField.setText(employee.getName());

        ageField.setText(
                String.valueOf(employee.getAge())
        );

        positionField.setText(
                employee.getPosition()
        );

        departmentBox.setSelectedItem(
                employee.getDepartment().getDepartmentName()
        );

        boolean fullTime =
                employee instanceof FullTimeEmployee;

        typeBox.setSelectedIndex(
                fullTime ? 0 : 1
        );

        if (fullTime) {

            FullTimeEmployee fullTimeEmployee =
                    (FullTimeEmployee) employee;

            value1Field.setText(
                    String.valueOf(
                            fullTimeEmployee.getBasicSalary()
                    )
            );

            value2Field.setText(
                    String.valueOf(
                            fullTimeEmployee.getBonus()
                    )
            );

        } else if (employee instanceof PartTimeEmployee) {

            PartTimeEmployee partTimeEmployee =
                    (PartTimeEmployee) employee;

            value1Field.setText(
                    String.valueOf(
                            partTimeEmployee.getHourlyPayRate()
                    )
            );

            value2Field.setText(
                    String.valueOf(
                            partTimeEmployee.getHours()
                    )
            );
        }
    }

    private void saveEmployee(boolean update) {

        try {

            String name = validateTextField(
                    nameField.getText(), "Name"
            );

            String position = validateTextField(
                    positionField.getText(), "Position"
            );

            nameField.setText(name);
            positionField.setText(position);

            int age = Integer.parseInt(
                    ageField.getText().trim()
            );

            if (age < 16 || age > 60) {
                throw new IllegalArgumentException(
                        "Age must be between 16 and 60."
                );
            }

            double value1 = Double.parseDouble(
                    value1Field.getText().trim()
            );

            double value2 = Double.parseDouble(
                    value2Field.getText().trim()
            );

            boolean fullTime =
                    typeBox.getSelectedIndex() == 0;

            if (!Double.isFinite(value1)
                    || value1 <= 0
                    || value1 > 1_000_000) {

                throw new IllegalArgumentException(
                        (fullTime
                                ? "Basic salary"
                                : "Hourly rate")
                        + " must be greater than 0 and at most 1,000,000."
                );
            }

            if (!Double.isFinite(value2)) {
                throw new IllegalArgumentException(
                        "Please enter a valid numeric value."
                );
            }

            if (fullTime
                    && (value2 < 0
                    || value2 > 1_000_000)) {

                throw new IllegalArgumentException(
                        "Bonus must be between 0 and 1,000,000."
                );
            }

            if (!fullTime
                    && (value2 <= 0
                    || value2 > 24)) {

                throw new IllegalArgumentException(
                        "Working hours must be greater than 0 and at most 24."
                );
            }

            DepartmentName department =
                    (DepartmentName)
                            departmentBox.getSelectedItem();

            if (update) {

                if (selectedEmployeeId == -1) {
                    throw new IllegalArgumentException(
                            "Please select an employee from View Employees first."
                    );
                }

                Employee existing =
                        EmployeeManager.searchById(
                                selectedEmployeeId
                        );

                if (existing == null) {
                    throw new IllegalArgumentException(
                            "Employee ID not found."
                    );
                }

                if (fullTime !=
                        (existing instanceof FullTimeEmployee)) {

                    throw new IllegalArgumentException(
                            "Employee type cannot be changed during update."
                    );
                }

                boolean updated =
                        EmployeeManager.updateEmployee(
                                selectedEmployeeId,
                                name,
                                age,
                                position,
                                department,
                                value1,
                                value2
                        );

                if (!updated) {
                    throw new IllegalArgumentException(
                            "Could not update employee. Check the entered data."
                    );
                }

                JOptionPane.showMessageDialog(
                        this,
                        "Employee updated successfully!"
                );

                clearFields();

                if (onUpdateSuccess != null) {
                    onUpdateSuccess.run();
                }

            } else {

                // Backend generates the ID automatically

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
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter valid numeric values.",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE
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

    private String validateTextField(
            String text,
            String fieldName) {

        if (text == null) {
            throw new IllegalArgumentException(
                    fieldName + " cannot be empty."
            );
        }

        text = text.trim().replaceAll("\\s+", " ");

        if (text.isEmpty()) {
            throw new IllegalArgumentException(
                    fieldName + " cannot be empty."
            );
        }

        if (text.length() > 50) {
            throw new IllegalArgumentException(
                    fieldName + " must not exceed 50 characters."
            );
        }

        if (!text.matches("[\\p{L} ]+")) {
            throw new IllegalArgumentException(
                    fieldName + " must contain letters and spaces only."
            );
        }

        return text;
    }

    private void clearFields() {

        selectedEmployeeId = -1;

        nameField.setText("");
        ageField.setText("");
        positionField.setText("");
        value1Field.setText("");
        value2Field.setText("");

        departmentBox.setSelectedIndex(0);
        typeBox.setSelectedIndex(0);
    }
}