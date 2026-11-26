
package src.Frontend.departmentpanel;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

import java.awt.*;
import java.util.ArrayList;

import src.Backend.department.DepartmentName;
import src.Backend.employee.Employee;
import src.Backend.employee.EmployeeManager;
import src.Frontend.mainframe.Theme;

public class DepartmentPanel extends JPanel {

    private JTable departmentTable;
    private DefaultTableModel tableModel;

    private JTextField searchField;
    private JLabel recordCount;

    private final String[] columns = {
            "Department ID",
            "Department Name",
            "Description",
            "Employees"
    };

    public DepartmentPanel() {

        setLayout(new BorderLayout(0, 22));
        setBackground(Theme.background());

        setBorder(
                new EmptyBorder(30, 32, 28, 32)
        );

        createHeader();
        createToolbar();
        createTable();
        createFooter();

        refreshTable();
    }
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

    // ================= HEADER =================

    private void createHeader() {

        JPanel header = new JPanel();
        header.setLayout(
                new BoxLayout(header, BoxLayout.Y_AXIS)
        );

        header.setOpaque(false);

        JLabel title = new JLabel("Departments");

        title.setFont(
                new Font("Poppins", Font.BOLD, 24)
        );

        title.setForeground(Theme.text());

        JLabel subtitle = new JLabel(
                "Manage your organization's departments."
        );

        subtitle.setFont(
                new Font("Inter", Font.PLAIN, 13)
        );

        subtitle.setForeground(Theme.muted());

        header.add(title);
        header.add(Box.createVerticalStrut(7));
        header.add(subtitle);

        add(header, BorderLayout.NORTH);
    }

    // ================= TOOLBAR =================

    private void createToolbar() {

        JPanel toolbar = new JPanel(
                new BorderLayout(12, 0)
        );

        toolbar.setOpaque(false);

        searchField = new JTextField();

        searchField.setFont(
                new Font("Inter", Font.PLAIN, 14)
        );

        searchField.setForeground(Theme.text());
        searchField.setBackground(Theme.surface());

        searchField.setCaretColor(Theme.text());

        searchField.setPreferredSize(
                new Dimension(300, 40)
        );

        searchField.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                Theme.border()
                        ),
                        new EmptyBorder(0, 12, 0, 12)
                )
        );

        searchField.putClientProperty(
                "JTextField.placeholderText",
                "Search departments..."
        );

        searchField.getDocument().addDocumentListener(
                new javax.swing.event.DocumentListener() {

                    public void insertUpdate(
                            javax.swing.event.DocumentEvent e) {
                        filterDepartments();
                    }

                    public void removeUpdate(
                            javax.swing.event.DocumentEvent e) {
                        filterDepartments();
                    }

                    public void changedUpdate(
                            javax.swing.event.DocumentEvent e) {
                        filterDepartments();
                    }
                }
        );

        JButton addButton = createButton(
                "+  Add Department",
                Theme.PRIMARY,
                Color.WHITE
        );

        addButton.addActionListener(
                e -> showAddDepartmentMessage()
        );

        toolbar.add(searchField, BorderLayout.CENTER);
        toolbar.add(addButton, BorderLayout.EAST);

        // Place toolbar between header and table.
        JPanel top = new JPanel(new BorderLayout(0, 22));
        top.setOpaque(false);

        top.add(toolbar, BorderLayout.SOUTH);

        add(top, BorderLayout.CENTER);
    }

    // ================= TABLE =================

    private void createTable() {

        tableModel = new DefaultTableModel(
                columns, 0
        ) {

            @Override
            public boolean isCellEditable(
                    int row, int column) {
                return false;
            }
        };

       
departmentTable = new JTable(tableModel);

departmentTable.setRowHeight(42);
departmentTable.setAutoResizeMode(
        JTable.AUTO_RESIZE_OFF
);

departmentTable.setFont(new Font(
        "Inter", Font.PLAIN, 13
));

departmentTable.setBackground(Theme.surface());
departmentTable.setForeground(Theme.text());

departmentTable.setSelectionMode(
        ListSelectionModel.SINGLE_SELECTION
);

departmentTable.setSelectionBackground(
        selectedRowColor()
);

departmentTable.setSelectionForeground(
        Theme.text()
);

departmentTable.setShowVerticalLines(false);
departmentTable.setShowHorizontalLines(true);

departmentTable.setGridColor(Theme.border());

departmentTable.setFillsViewportHeight(true);

// Header styling

JTableHeader header =
        departmentTable.getTableHeader();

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

// Header renderer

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

// Cell renderer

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
     i < departmentTable.getColumnCount();
     i++) {

    departmentTable.getColumnModel()
            .getColumn(i)
            .setCellRenderer(cellRenderer);
}


        // Column widths

        departmentTable.getColumnModel()
                .getColumn(0).setPreferredWidth(150);

        departmentTable.getColumnModel()
                .getColumn(1).setPreferredWidth(200);

        departmentTable.getColumnModel()
                .getColumn(2).setPreferredWidth(300);

        departmentTable.getColumnModel()
                .getColumn(3).setPreferredWidth(120);

        JScrollPane scrollPane = new JScrollPane(
                departmentTable
        );

        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        Theme.border()
                )
        );

        scrollPane.getViewport().setBackground(
                Theme.surface()
        );

        JPanel tableCard = new JPanel(
                new BorderLayout()
        );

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

        JLabel emptyMessage = new JLabel(
                "No departments found."
        );

        emptyMessage.setFont(
                new Font("Inter", Font.PLAIN, 14)
        );

        emptyMessage.setForeground(Theme.muted());

        JPanel emptyPanel = new JPanel(
                new GridBagLayout()
        );

        emptyPanel.setBackground(Theme.surface());
        emptyPanel.add(emptyMessage);

        // Table and empty-state container

        CardLayout cardLayout = new CardLayout();

        JPanel tableContainer = new JPanel(cardLayout);

        tableContainer.setOpaque(false);

        tableContainer.add(tableCard, "TABLE");
        tableContainer.add(emptyPanel, "EMPTY");

        // Save references for filtering

        this.tableLayout = cardLayout;
        this.tableContainer = tableContainer;

        add(tableContainer, BorderLayout.CENTER);
    }

    private CardLayout tableLayout;
    private JPanel tableContainer;

    // ================= FOOTER =================

    private void createFooter() {

        JPanel footer = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 0, 0)
        );

        footer.setOpaque(false);

        recordCount = new JLabel("0 departments");

        recordCount.setFont(
                new Font("Inter", Font.PLAIN, 13)
        );

        recordCount.setForeground(Theme.muted());

        footer.add(recordCount);

        add(footer, BorderLayout.SOUTH);
    }

    // ================= DATA =================

    public void refreshTable() {

        if (tableModel == null) {
            return;
        }

        filterDepartments();
    }

    private void filterDepartments() {

        if (tableModel == null) {
            return;
        }

        tableModel.setRowCount(0);

        String search = searchField.getText()
                .trim()
                .toLowerCase();

        int count = 0;

        for (DepartmentName department :
                DepartmentName.values()) {

            String name = getDepartmentDisplayName(
                    department
            );

            String description = getDescription(
                    department
            );

            String id = getDepartmentId(
                    department
            );

            boolean matches =
                    name.toLowerCase().contains(search)
                    || description.toLowerCase().contains(search)
                    || id.toLowerCase().contains(search);

            if (!matches) {
                continue;
            }

            int employeeCount =
                    countEmployees(department);

            tableModel.addRow(new Object[] {
                    id,
                    name,
                    description,
                    employeeCount
            });

            count++;
        }

        recordCount.setText(
                count + (count == 1
                        ? " department"
                        : " departments")
        );

        if (count == 0) {

            tableLayout.show(
                    tableContainer, "EMPTY"
            );

        } else {

            tableLayout.show(
                    tableContainer, "TABLE"
            );
        }
    }

    private int countEmployees(
            DepartmentName departmentName) {

        ArrayList<Employee> employees =
                EmployeeManager.getAllEmployees();

        int count = 0;

        if (employees == null) {
            return 0;
        }

        for (Employee employee : employees) {

            if (employee == null ||
                    employee.getDepartment() == null) {
                continue;
            }

            if (employee.getDepartment()
                    .getDepartmentName() == departmentName) {

                count++;
            }
        }

        return count;
    }

    // ================= DEPARTMENT INFORMATION =================

    private String getDepartmentDisplayName(
            DepartmentName department) {

        switch (department) {

            case IT:
                return "IT";

            case HumanResources:
                return "Human Resources";

            case Finance:
                return "Finance";

            case Marketing:
                return "Marketing";

            case Sales:
                return "Sales";

            default:
                return department.name();
        }
    }

    private String getDepartmentId(
            DepartmentName department) {

        switch (department) {

            case IT:
                return "#01-IT";

            case HumanResources:
                return "#02-HR";

            case Finance:
                return "#03-FIN";

            case Marketing:
                return "#04-MKT";

            case Sales:
                return "#05-SAL";

            default:
                return "N/A";
        }
    }

    private String getDescription(
            DepartmentName department) {

        switch (department) {

            case IT:
                return "Technology";

            case HumanResources:
                return "Human Resources";

            case Finance:
                return "Financial operations";

            case Marketing:
                return "Marketing and advertising";

            case Sales:
                return "Sales and customer relations";

            default:
                return "";
        }
    }

    // ================= ADD DEPARTMENT =================

    private void showAddDepartmentMessage() {

        JOptionPane.showMessageDialog(
                this,
                "Departments are currently predefined in "
                        + "DepartmentName.java.\n\n"
                        + "To add a new department, the backend "
                        + "must first support custom departments.",
                "Department Management",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // ================= BUTTON =================

    private JButton createButton(
            String text,
            Color background,
            Color foreground) {

        JButton button = new JButton(text);

        button.setFont(
                new Font("Inter", Font.BOLD, 13)
        );

        button.setForeground(foreground);
        button.setBackground(background);

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(
                Cursor.getPredefinedCursor(
                        Cursor.HAND_CURSOR
                )
        );

        button.setPreferredSize(
                new Dimension(175, 42)
        );

        return button;
    }
    
}

