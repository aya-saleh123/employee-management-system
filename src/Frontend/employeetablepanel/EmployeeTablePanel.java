package src.Frontend.employeetablepanel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.function.Consumer;

import src.Backend.employee.Employee;
import src.Backend.employee.EmployeeManager;
import src.Backend.employee.FullTimeEmployee;
import src.Backend.employee.PartTimeEmployee;
import src.Frontend.mainframe.Theme;

public class EmployeeTablePanel extends JPanel {

    private JTable employeeTable;
    private DefaultTableModel tableModel;
    private SearchPanel searchPanel;
    private JLabel recordCount;
    private JPanel tableContainer;
    private CardLayout tableLayout;

    private ArrayList<Employee> displayedEmployees;

    private final Consumer<String> navigateTo;

    private Color tableHeaderColor() {
        return Theme.dark
                ? Color.decode("#393052")
                : Color.decode("#A78BFA");
    }

    private Color selectedRowColor() {
        return Theme.dark
                ? Color.decode("#393052")
                : Color.decode("#F1EDFA");
    }

    public EmployeeTablePanel(Consumer<String> navigateTo) {

        this.navigateTo = navigateTo;

        displayedEmployees = new ArrayList<>();

        setLayout(new BorderLayout(0, 16));
        setBackground(Theme.background());

        setBorder(BorderFactory.createEmptyBorder(
                28, 28, 28, 28
        ));

        createHeader();
        createTableSection();
        createFooter();
        refreshTable();
    }

    private void createHeader() {

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Theme.background());

        JPanel titlePanel = new JPanel();

        titlePanel.setLayout(new BoxLayout(
                titlePanel, BoxLayout.Y_AXIS
        ));

        titlePanel.setBackground(Theme.background());

        JLabel title = new JLabel("Employee Records");

        title.setFont(new Font(
                "Poppins", Font.BOLD, 24
        ));

        title.setForeground(Theme.text());

        JLabel description = new JLabel(
                "View and manage employee information."
        );

        description.setFont(new Font(
                "Inter", Font.PLAIN, 13
        ));

        description.setForeground(Theme.muted());

        titlePanel.add(title);
        titlePanel.add(Box.createVerticalStrut(5));
        titlePanel.add(description);

        searchPanel = new SearchPanel(
                this::filterEmployees,
                this::refreshTable
        );

        header.add(titlePanel, BorderLayout.WEST);
        header.add(searchPanel, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);
    }

    private void createTableSection() {

        String[] columns = {
                "ID",
                "Employee Name",
                "Age",
                "Staff Role",
                "Department",
                "Employee Type",
                "Salary"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(
                    int row,
                    int column) {

                return false;
            }
        };

        employeeTable = new JTable(tableModel);

        employeeTable.setRowHeight(42);
        employeeTable.setAutoResizeMode(
                JTable.AUTO_RESIZE_OFF
        );

        int[] columnWidths = {
                65, 155, 60, 135, 145, 125, 115
        };

        for (int i = 0; i < columnWidths.length; i++) {

            employeeTable.getColumnModel()
                    .getColumn(i)
                    .setPreferredWidth(columnWidths[i]);
        }

        employeeTable.setFont(new Font(
                "Inter", Font.PLAIN, 13
        ));

        employeeTable.setBackground(Theme.surface());
        employeeTable.setForeground(Theme.text());

        employeeTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        employeeTable.setSelectionBackground(
                selectedRowColor()
        );

        employeeTable.setSelectionForeground(
                Theme.text()
        );

        employeeTable.setShowVerticalLines(false);
        employeeTable.setShowHorizontalLines(true);

        employeeTable.setGridColor(Theme.border());

        employeeTable.setFillsViewportHeight(true);

        JTableHeader header =
                employeeTable.getTableHeader();

        header.setPreferredSize(
                new Dimension(0, 44)
        );

        header.setFont(new Font(
                "Inter", Font.BOLD, 13
        ));

        header.setBackground(tableHeaderColor());
        header.setForeground(Color.WHITE);

        header.setOpaque(true);
        header.setReorderingAllowed(false);

        DefaultTableCellRenderer headerRenderer =
                new DefaultTableCellRenderer() {

            @Override
            public Component getTableCellRendererComponent(
                    JTable table,
                    Object value,
                    boolean isSelected,
                    boolean hasFocus,
                    int row,
                    int column) {

                JLabel label = (JLabel)
                        super.getTableCellRendererComponent(
                                table,
                                value,
                                isSelected,
                                hasFocus,
                                row,
                                column
                        );

                label.setFont(new Font(
                        "Inter", Font.BOLD, 13
                ));

                label.setForeground(Color.WHITE);
                label.setBackground(tableHeaderColor());
                label.setOpaque(true);

                label.setBorder(
                        BorderFactory.createEmptyBorder(
                                0, 10, 0, 10
                        )
                );

                return label;
            }
        };

        header.setDefaultRenderer(headerRenderer);

        DefaultTableCellRenderer cellRenderer =
                new DefaultTableCellRenderer() {

            @Override
            public Component getTableCellRendererComponent(
                    JTable table,
                    Object value,
                    boolean isSelected,
                    boolean hasFocus,
                    int row,
                    int column) {

                Component component =
                        super.getTableCellRendererComponent(
                                table,
                                value,
                                isSelected,
                                hasFocus,
                                row,
                                column
                        );

                setBorder(
                        BorderFactory.createEmptyBorder(
                                0, 10, 0, 10
                        )
                );

                component.setBackground(
                        isSelected
                                ? selectedRowColor()
                                : Theme.surface()
                );

                component.setForeground(Theme.text());

                return component;
            }
        };

        for (int i = 0;
             i < employeeTable.getColumnCount();
             i++) {

            employeeTable.getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(cellRenderer);
        }

        JScrollPane scrollPane =
                new JScrollPane(employeeTable);

        scrollPane.setBorder(
                BorderFactory.createEmptyBorder()
        );

        scrollPane.getViewport().setBackground(
                Theme.surface()
        );

        JPanel tableCard =
                new JPanel(new BorderLayout());

        tableCard.setBackground(Theme.surface());

        tableCard.setBorder(
                BorderFactory.createLineBorder(
                        Theme.border()
                )
        );

        tableCard.add(
                scrollPane,
                BorderLayout.CENTER
        );

        // Empty state

        JPanel emptyPanel =
                new JPanel(new GridBagLayout());

        emptyPanel.setBackground(Theme.surface());

        JLabel emptyMessage = new JLabel(
                "No employees found. Add your first employee to get started."
        );

        emptyMessage.setFont(new Font(
                "Inter", Font.PLAIN, 14
        ));

        emptyMessage.setForeground(Theme.muted());

        emptyPanel.add(emptyMessage);

        tableLayout = new CardLayout();

        tableContainer =
                new JPanel(tableLayout);

        tableContainer.setBackground(
                Theme.background()
        );

        tableContainer.add(tableCard, "TABLE");
        tableContainer.add(emptyPanel, "EMPTY");

        add(tableContainer, BorderLayout.CENTER);

        employeeTable.addMouseListener(
                new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                if (e.getClickCount() == 2) {
                    showEmployeeDetails();
                }
            }
        });
    }

    private void createFooter() {

        JPanel footer = new JPanel();

        footer.setLayout(new BoxLayout(
                footer, BoxLayout.Y_AXIS
        ));

        footer.setBackground(Theme.background());

        JPanel countPanel = new JPanel(
                new FlowLayout(
                        FlowLayout.RIGHT, 0, 0
                )
        );

        countPanel.setBackground(
                Theme.background()
        );

        recordCount = new JLabel("0 employees");

        recordCount.setFont(new Font(
                "Inter", Font.PLAIN, 13
        ));

        recordCount.setForeground(Theme.muted());

        countPanel.add(recordCount);

        JPanel buttonsPanel =
                new JPanel(new BorderLayout());

        buttonsPanel.setBackground(
                Theme.background()
        );

        JButton deleteButton =
                new EmployeeTableButton(
                        "Delete Selected", 165, 42
                );

        deleteButton.setIcon(
                new EmployeeTableIcons.TrashIcon()
        );

        deleteButton.setIconTextGap(9);

        JButton addButton =
                new EmployeeTableButton(
                        "+  Add Employee", 165, 42
                );

        JButton updateButton =
                new EmployeeTableButton(
                        "Update Selected", 165, 42
                );

        deleteButton.addActionListener(
                e -> deleteSelectedEmployee()
        );

        updateButton.addActionListener(
                e -> updateSelectedEmployee()
        );

        addButton.addActionListener(
                e -> navigateTo.accept("Add Employee")
        );

        JPanel leftButtons = new JPanel(
                new FlowLayout(
                        FlowLayout.LEFT, 10, 0
                )
        );

        leftButtons.setBackground(
                Theme.background()
        );

        leftButtons.add(deleteButton);
        leftButtons.add(updateButton);

        buttonsPanel.add(
                leftButtons,
                BorderLayout.WEST
        );

        buttonsPanel.add(
                addButton,
                BorderLayout.EAST
        );

        footer.add(countPanel);
        footer.add(Box.createVerticalStrut(8));
        footer.add(buttonsPanel);

        add(footer, BorderLayout.SOUTH);
    }

    public void refreshTable() {
        filterEmployees();
    }

    private void filterEmployees() {

        if (tableModel == null || searchPanel == null) {
            return;
        }

        tableModel.setRowCount(0);
        displayedEmployees.clear();

        String searchText =
                searchPanel.getSearchText()
                        .trim()
                        .toLowerCase();

        String selectedDepartment =
                searchPanel.getSelectedDepartment();

        ArrayList<Employee> employees =
                EmployeeManager.getAllEmployees();

        if (employees == null) {
            employees = new ArrayList<>();
        }

        for (Employee employee : employees) {

            if (employee == null ||
                    employee.getDepartment() == null) {

                continue;
            }

            String employeeName =
                    employee.getName() == null
                            ? ""
                            : employee.getName().toLowerCase();

            String position =
                    employee.getPosition() == null
                            ? ""
                            : employee.getPosition().toLowerCase();

            String departmentName =
                    employee.getDepartment()
                            .getDepartmentName()
                            .name();

            String employeeType =
                    employee.getType() == null
                            ? ""
                            : employee.getType()
                                    .toString()
                                    .toLowerCase();

            boolean matchesSearch =
                    String.valueOf(employee.getId())
                            .contains(searchText)
                    || employeeName.contains(searchText)
                    || position.contains(searchText)
                    || departmentName.toLowerCase()
                            .contains(searchText)
                    || String.valueOf(employee.getAge())
                            .contains(searchText)
                    || employeeType.contains(searchText);

            boolean matchesDepartment =
                    selectedDepartment == null
                    || selectedDepartment.equalsIgnoreCase(
                            "All Departments"
                    )
                    || departmentName.equalsIgnoreCase(
                            selectedDepartment
                    );

            if (matchesSearch && matchesDepartment) {

                displayedEmployees.add(employee);

                Object[] row = {
                        employee.getId(),
                        employee.getName(),
                        employee.getAge(),
                        employee.getPosition(),
                        departmentName,
                        employee.getType(),
                        String.format(
                                "%.2f",
                                employee.calculateSalary()
                        )
                };

                tableModel.addRow(row);
            }
        }

        recordCount.setText(
                displayedEmployees.size()
                        + " employees"
        );

        if (displayedEmployees.isEmpty()) {

            tableLayout.show(
                    tableContainer,
                    "EMPTY"
            );

        } else {

            tableLayout.show(
                    tableContainer,
                    "TABLE"
            );
        }
    }

    public Employee getSelectedEmployee() {

        int selectedRow =
                employeeTable.getSelectedRow();

        if (selectedRow == -1) {
            return null;
        }

        int modelRow =
                employeeTable.convertRowIndexToModel(
                        selectedRow
                );

        return displayedEmployees.get(modelRow);
    }

    private void showEmployeeDetails() {

        Employee employee =
                getSelectedEmployee();

        if (employee == null) {
            return;
        }

        StringBuilder details =
                new StringBuilder();

        details.append("Employee ID: ")
                .append(employee.getId())
                .append("\nName: ")
                .append(employee.getName())
                .append("\nAge: ")
                .append(employee.getAge())
                .append("\nPosition: ")
                .append(employee.getPosition())
                .append("\nDepartment: ")
                .append(employee.getDepartment()
                        .getDepartmentName())
                .append("\nEmployee Type: ")
                .append(employee.getType());

        if (employee instanceof FullTimeEmployee) {

            FullTimeEmployee fullTime =
                    (FullTimeEmployee) employee;

            details.append("\nBasic Salary: ")
                    .append(String.format(
                            "%.2f",
                            fullTime.getBasicSalary()
                    ))
                    .append("\nBonus: ")
                    .append(String.format(
                            "%.2f",
                            fullTime.getBonus()
                    ));

        } else if (employee instanceof PartTimeEmployee) {

            PartTimeEmployee partTime =
                    (PartTimeEmployee) employee;

            details.append("\nHourly Pay Rate: ")
                    .append(String.format(
                            "%.2f",
                            partTime.getHourlyPayRate()
                    ))
                    .append("\nHours: ")
                    .append(String.format(
                            "%.2f",
                            partTime.getHours()
                    ));
        }

        details.append("\nTotal Salary: ")
                .append(String.format(
                        "%.2f",
                        employee.calculateSalary()
                ));

        EmployeeTableDialogs.showThemedMessage(
                this,
                "Employee Information",
                details.toString(),
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void updateSelectedEmployee() {

        Employee employee =
                getSelectedEmployee();

        if (employee == null) {

            EmployeeTableDialogs.showThemedMessage(
                    this,
                    "No Employee Selected",
                    "Please select an employee first.",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        Window owner = SwingUtilities.getWindowAncestor(this);

        JDialog dialog = new JDialog(
                owner,
                "Update Employee",
                Dialog.ModalityType.APPLICATION_MODAL
        );

        EmployeeFormPanel updateForm = new EmployeeFormPanel(
                true,
                () -> {
                    dialog.dispose();
                    refreshTable();
                }
        );

        updateForm.loadEmployeeForUpdate(employee);

        dialog.setContentPane(updateForm);
        dialog.setSize(760, 650);
        dialog.setMinimumSize(new Dimension(650, 560));
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private void deleteSelectedEmployee() {

        Employee employee =
                getSelectedEmployee();

        if (employee == null) {

            EmployeeTableDialogs.showThemedMessage(
                    this,
                    "No Employee Selected",
                    "Please select an employee first.",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        boolean confirmed =
                EmployeeTableDialogs.showThemedConfirmation(
                        this,
                        "Confirm Deletion",
                        "Are you sure you want to delete "
                                + employee.getName()
                                + "?\n"
                                + "This action cannot be undone."
                );

        if (!confirmed) {
            return;
        }

        boolean deleted =
                EmployeeManager.deleteEmployee(
                        employee.getId()
                );

        if (deleted) {

            refreshTable();

            EmployeeTableDialogs.showThemedMessage(
                    this,
                    "Success",
                    "Employee deleted successfully.",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } else {

            EmployeeTableDialogs.showThemedMessage(
                    this,
                    "Error",
                    "Could not delete employee.",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}