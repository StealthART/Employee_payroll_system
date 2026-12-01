import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.text.NumberFormat;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class PayrollFrame extends JFrame {
    private final ArrayList<Employee> employees = new ArrayList<>();
    private final JTextField nameField = new JTextField(18);
    private final JTextField idField = new JTextField(8);
    private final JTextField baseField = new JTextField(12);
    private final JTextField extraField = new JTextField(12);
    private final JTextField extraTwoField = new JTextField(12);
    private final JTextField extraThreeField = new JTextField(12);
    private final JTextField extraFourField = new JTextField(12);
    private final JComboBox<String> typeBox =
            new JComboBox<>(new String[]{"Full-time", "Part-time", "Manager"});
    private final JLabel extraLabel = new JLabel("Bonus");
    private final JLabel extraTwoLabel = new JLabel("Bonus");
    private final JLabel extraThreeLabel = new JLabel("School allowance");
    private final JLabel extraFourLabel = new JLabel("Rental allowance");
    private final DefaultTableModel tableModel = new DefaultTableModel(
            new Object[]{"ID", "Name", "Type", "Base / Hours", "Extra", "Net Salary"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable table = new JTable(tableModel);
    private final JLabel totalLabel = new JLabel("$0.00");
    private final JLabel countLabel = new JLabel("0 employees");

    public PayrollFrame() {
        super("Employee Payroll");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 620);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(246, 248, 250));

        add(createHeader(), BorderLayout.NORTH);
        add(createForm(), BorderLayout.WEST);
        add(createPayrollPanel(), BorderLayout.CENTER);

        typeBox.addActionListener(event -> updateFieldsForType());
        updateFieldsForType();
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(36, 41, 46));
        header.setBorder(BorderFactory.createEmptyBorder(18, 24, 18, 24));

        JLabel title = new JLabel("Employee Payroll");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 22));

        JLabel subtitle = new JLabel("PAYROLL MANAGEMENT");
        subtitle.setForeground(new Color(174, 183, 192));
        subtitle.setFont(new Font("SansSerif", Font.BOLD, 11));
        header.add(title, BorderLayout.WEST);
        header.add(subtitle, BorderLayout.EAST);
        return header;
    }

    private JPanel createForm() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 0, 1, new Color(216, 222, 228)),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)));

        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(5, 0, 5, 0);

        addFormTitle(form, c, "Add employee");
        addField(form, c, "Name", nameField);
        addField(form, c, "Employee ID", idField);
        addField(form, c, "Employee type", typeBox);
        addField(form, c, "Base salary", baseField);
        addField(form, c, "Bonus", extraField, extraLabel);
        addField(form, c, "Manager bonus", extraTwoField, extraTwoLabel);
        addField(form, c, "School allowance", extraThreeField, extraThreeLabel);
        addField(form, c, "Rental allowance", extraFourField, extraFourLabel);

        JButton addButton = styledButton("Add employee", new Color(46, 164, 79));
        addButton.addActionListener(event -> addEmployee());
        c.gridy++;
        c.insets = new Insets(12, 0, 8, 0);
        form.add(addButton, c);

        JButton clearButton = styledButton("Clear fields", new Color(88, 96, 105));
        clearButton.addActionListener(event -> clearFields());
        c.gridy++;
        c.insets = new Insets(4, 0, 4, 0);
        form.add(clearButton, c);

        c.gridy++;
        c.weighty = 1;
        form.add(new JPanel(), c);
        return form;
    }

    private void addFormTitle(JPanel form, GridBagConstraints c, String text) {
        c.gridy = 0;
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.BOLD, 16));
        label.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        form.add(label, c);
    }

    private void addField(JPanel form, GridBagConstraints c, String labelText, JTextField field) {
        addField(form, c, labelText, field, new JLabel(labelText));
    }

    private void addField(JPanel form, GridBagConstraints c, String labelText,
                           java.awt.Component field) {
        addField(form, c, labelText, field, new JLabel(labelText));
    }

    private void addField(JPanel form, GridBagConstraints c, String labelText,
                           java.awt.Component field, JLabel fieldLabel) {
        c.gridy++;
        JPanel fieldPanel = new JPanel(new BorderLayout(0, 4));
        fieldPanel.setBackground(Color.WHITE);
        fieldLabel.setText(labelText);
        fieldLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
        fieldLabel.setForeground(new Color(36, 41, 46));
        fieldPanel.add(fieldLabel, BorderLayout.NORTH);
        fieldPanel.add(field, BorderLayout.CENTER);
        fieldPanel.setBorder(BorderFactory.createEmptyBorder(2, 0, 2, 0));
        form.add(fieldPanel, c);
    }

    private JPanel createPayrollPanel() {
        JPanel panel = new JPanel(new BorderLayout(12, 12));
        panel.setBackground(new Color(246, 248, 250));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel summary = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        summary.setOpaque(false);
        summary.add(createSummaryCard("Total payroll", totalLabel));
        summary.add(createSummaryCard("Employees", countLabel));
        panel.add(summary, BorderLayout.NORTH);

        table.setRowHeight(32);
        table.setFillsViewportHeight(true);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(216, 222, 228)));
        panel.add(scrollPane, BorderLayout.CENTER);

        JButton removeButton = styledButton("Remove selected", new Color(207, 34, 46));
        removeButton.addActionListener(event -> removeSelected());
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        actions.setOpaque(false);
        actions.add(removeButton);
        panel.add(actions, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createSummaryCard(String label, JLabel value) {
        JPanel card = new JPanel(new BorderLayout(10, 2));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(216, 222, 228)),
                BorderFactory.createEmptyBorder(10, 14, 10, 14)));
        JLabel title = new JLabel(label);
        title.setFont(new Font("SansSerif", Font.PLAIN, 11));
        title.setForeground(new Color(88, 96, 105));
        value.setFont(new Font("SansSerif", Font.BOLD, 16));
        value.setForeground(new Color(36, 41, 46));
        card.add(title, BorderLayout.NORTH);
        card.add(value, BorderLayout.CENTER);
        card.setPreferredSize(new java.awt.Dimension(150, 58));
        return card;
    }

    private JButton styledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("SansSerif", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        button.setHorizontalAlignment(SwingConstants.CENTER);
        return button;
    }

    private void updateFieldsForType() {
        String type = (String) typeBox.getSelectedItem();
        boolean manager = "Manager".equals(type);
        boolean partTime = "Part-time".equals(type);
        boolean fullTime = "Full-time".equals(type);

        if (partTime) {
            extraLabel.setText("Hours");
            extraTwoLabel.setText("Hourly rate");
            extraThreeLabel.setText("Overtime hours");
            extraFourLabel.setText("Overtime rate");
        } else {
            extraLabel.setText(manager ? "Allowance" : "Bonus");
            extraTwoLabel.setText(manager ? "Manager bonus" : "School allowance");
            extraThreeLabel.setText("Rental allowance");
            extraFourLabel.setText("Medical allowance");
        }
        extraTwoField.setEnabled(manager || partTime || fullTime);
        extraThreeField.setEnabled(partTime || fullTime);
        extraFourField.setEnabled(partTime || fullTime);
        baseField.setEnabled(!partTime);
        baseField.setText(partTime ? "0" : baseField.getText());
    }

    private void addEmployee() {
        try {
            String name = nameField.getText().trim();
            int id = Integer.parseInt(idField.getText().trim());
            String type = (String) typeBox.getSelectedItem();
            Employee employee;

            if ("Full-time".equals(type)) {
                employee = new FullTimeEmployee(
                        name, id, parseDouble(baseField.getText(), "Base salary"),
                        parseOptionalDouble(extraField.getText(), "Bonus"),
                        parseOptionalDouble(extraTwoField.getText(), "School allowance"),
                        parseOptionalDouble(extraThreeField.getText(), "Rental allowance"),
                        parseOptionalDouble(extraFourField.getText(), "Medical allowance"));
            } else if ("Part-time".equals(type)) {
                employee = new Part_time_Employee(
                        name, id, Integer.parseInt(extraField.getText().trim()),
                        parseDouble(extraTwoField.getText(), "Hourly rate"),
                        parseOptionalInt(extraThreeField.getText(), "Overtime hours"),
                        parseOptionalDouble(extraFourField.getText(), "Overtime rate"));
            } else {
                employee = new Manager(
                        name, id, parseDouble(baseField.getText(), "Base salary"),
                        parseDouble(extraField.getText(), "Allowance"),
                        parseDouble(extraTwoField.getText(), "Manager bonus"));
            }

            employees.add(employee);
            refreshTable();
            clearFields();
        } catch (NumberFormatException ex) {
            showError("Please enter valid numeric values.");
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());
        }
    }

    private double parseDouble(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new NumberFormatException(fieldName);
        }
        return Double.parseDouble(value.trim());
    }

    private double parseOptionalDouble(String value, String fieldName) {
        return value == null || value.trim().isEmpty()
                ? 0
                : parseDouble(value, fieldName);
    }

    private int parseOptionalInt(String value, String fieldName) {
        return value == null || value.trim().isEmpty()
                ? 0
                : Integer.parseInt(value.trim());
    }

    private void removeSelected() {
        int row = table.getSelectedRow();
        if (row < 0) {
            showError("Select an employee to remove.");
            return;
        }
        employees.remove(row);
        refreshTable();
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        double total = 0;
        NumberFormat currency = NumberFormat.getCurrencyInstance();

        for (Employee employee : employees) {
            String type;
            String baseOrHours;
            String extra;
            if (employee instanceof Manager) {
                Manager manager = (Manager) employee;
                type = "Manager";
                baseOrHours = currency.format(manager.Salary());
                extra = currency.format(manager.ALLOWANCE() + manager.BONUS());
            } else if (employee instanceof Part_time_Employee) {
                Part_time_Employee partTime = (Part_time_Employee) employee;
                type = "Part-time";
                baseOrHours = partTime.Hours_Getter() + " hours";
                extra = currency.format(partTime.Per_Hour_Rate_Getter()) + "/hour";
                if (partTime.Overtime_Hours_Getter() > 0) {
                    extra += " + " + partTime.Overtime_Hours_Getter()
                            + " OT hours x " + currency.format(partTime.Overtime_Rate_Getter());
                }
            } else {
                FullTimeEmployee fullTime = (FullTimeEmployee) employee;
                type = "Full-time";
                baseOrHours = currency.format(fullTime.Salary());
                extra = "Bonus " + currency.format(fullTime.getBonus())
                        + ", School " + currency.format(fullTime.getSchoolAllowance())
                        + ", Rental " + currency.format(fullTime.getRentalAllowance())
                        + ", Medical " + currency.format(fullTime.getMedicalAllowance());
            }
            double salary = employee.CalculateSL();
            total += salary;
            tableModel.addRow(new Object[]{
                    employee.ID(), employee.Name(), type, baseOrHours, extra,
                    currency.format(salary)});
        }
        totalLabel.setText(currency.format(total));
        countLabel.setText(employees.size() + (employees.size() == 1 ? " employee" : " employees"));
    }

    private void clearFields() {
        nameField.setText("");
        idField.setText("");
        baseField.setText("");
        extraField.setText("");
        extraTwoField.setText("");
        extraThreeField.setText("");
        extraFourField.setText("");
        nameField.requestFocus();
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Unable to add employee",
                JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PayrollFrame().setVisible(true));
    }
}
