import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class ResearchHub extends JPanel {

    private static final long serialVersionUID = 1L;

    private static final String DB_URL = "jdbc:mysql://localhost:3306/";
    private static final String DATABASE = "research_portal";
    private static final String USER = System.getenv("DB_USER");
    private static final String PASS = System.getenv("DB_PASSWORD");


    private final CardLayout card = new CardLayout();
    private final JPanel mainPanel = new JPanel(card);
    // Matching the original SRM portal navy, gold and light background palette
    private final Color blue = new Color(18, 38, 92);       // original portal navy
    private final Color darkNavy = new Color(10, 24, 62);   // original portal dark navy
    private final Color gold = new Color(245, 178, 30);    // original portal gold
    private final Color lightBlue = new Color(226, 234, 248);
    private final Color pageBackground = new Color(244, 246, 251);
    private final Color borderColor = new Color(215, 222, 238);

    public ResearchHub() {
        setLayout(new BorderLayout());
        setBackground(pageBackground);
        if (!initDatabase()) {
            add(new JLabel("Database connection failed. Please check MySQL settings.", SwingConstants.CENTER), BorderLayout.CENTER);
            return;
        }
        showDashboard();
    }

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(DB_URL + DATABASE, USER, PASS);
    }

    private boolean initDatabase() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS);
                 Statement statement = connection.createStatement()) {

                statement.executeUpdate("CREATE DATABASE IF NOT EXISTS research_portal");
                statement.executeUpdate("USE research_portal");
                statement.executeUpdate("CREATE TABLE IF NOT EXISTS scholars (scholar_id INT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(100) NOT NULL, register_no VARCHAR(30) UNIQUE NOT NULL, email VARCHAR(100), department VARCHAR(100), specialization VARCHAR(100), admission_year INT)");
                statement.executeUpdate("CREATE TABLE IF NOT EXISTS supervisors (supervisor_id INT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(100) NOT NULL, department VARCHAR(100), email VARCHAR(100))");
                statement.executeUpdate("CREATE TABLE IF NOT EXISTS research (research_id INT AUTO_INCREMENT PRIMARY KEY, scholar_id INT NOT NULL, title VARCHAR(200) NOT NULL, domain VARCHAR(100), description TEXT, supervisor_id INT, FOREIGN KEY (scholar_id) REFERENCES scholars(scholar_id), FOREIGN KEY (supervisor_id) REFERENCES supervisors(supervisor_id))");
                statement.executeUpdate("CREATE TABLE IF NOT EXISTS progress (progress_id INT AUTO_INCREMENT PRIMARY KEY, scholar_id INT NOT NULL, report_date DATE, description TEXT, status VARCHAR(30), FOREIGN KEY (scholar_id) REFERENCES scholars(scholar_id))");

                statement.executeUpdate("INSERT IGNORE INTO supervisors (supervisor_id, name, department, email) VALUES (1, 'Dr. Kumar', 'Computer Science', 'kumar@university.edu')");
                statement.executeUpdate("INSERT IGNORE INTO scholars (scholar_id, name, register_no, email, department, specialization, admission_year) VALUES (1, 'Rahul Kumar', 'RS001', 'rahul@gmail.com', 'Computer Science', 'Artificial Intelligence', 2026)");
                statement.executeUpdate("INSERT INTO research (scholar_id, title, domain, description, supervisor_id) SELECT s.scholar_id, 'AI Based Healthcare System', 'Artificial Intelligence', 'Research on AI in healthcare', v.supervisor_id FROM scholars s JOIN supervisors v ON v.email = 'kumar@university.edu' WHERE s.register_no = 'RS001' AND NOT EXISTS (SELECT 1 FROM research)");
                statement.executeUpdate("INSERT INTO progress (scholar_id, report_date, description, status) SELECT scholar_id, '2026-11-01', 'Initial research completed', 'Approved' FROM scholars WHERE register_no = 'RS001' AND NOT EXISTS (SELECT 1 FROM progress)");
            }
            return true;
        }
        catch (ClassNotFoundException e) {
            showDatabaseError("MySQL Connector/J was not found. Check that the connector JAR is included in the classpath.", e);
        }
        catch (SQLException e) {
            showDatabaseError("Could not connect to MySQL. Check that MySQL Server is running, the root password is correct, and the user has permission to create the database.", e);
        }
        catch (Exception e) {
            showDatabaseError("Database setup failed.", e);
        }
        return false;
    }

    private void showDatabaseError(String message, Exception error) {
        JOptionPane.showMessageDialog(null, message + "\n\nDetails: " + error.getMessage(), "Database Setup Error", JOptionPane.ERROR_MESSAGE);
    }

    private void showDashboard() {
        JPanel root = new JPanel(new BorderLayout());
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(darkNavy);
        top.setBorder(BorderFactory.createMatteBorder(0, 0, 4, 0, gold));
        top.setPreferredSize(new Dimension(0, 65));

        JLabel title = new JLabel("  RESEARCH HUB");
        title.setFont(new Font("Arial", Font.BOLD, 23));
        title.setForeground(Color.WHITE);
        top.add(title, BorderLayout.WEST);

        JLabel subtitle = new JLabel("Research Scholar Management   ");
        subtitle.setForeground(Color.WHITE);
        top.add(subtitle, BorderLayout.EAST);

        String[] menus = {"Dashboard", "Scholar Details", "Research Details", "Supervisor Details", "Progress Reports"};
        JPanel side = new JPanel(new GridLayout(menus.length, 1, 5, 5));
        side.setBackground(blue);
        side.setBorder(BorderFactory.createEmptyBorder(10, 8, 10, 8));
        side.setPreferredSize(new Dimension(210, 0));

        mainPanel.add(dashboardPanel(), "Dashboard");
        mainPanel.add(new ModulePanel("scholars", new String[]{"name", "register_no", "email", "department", "specialization", "admission_year"}, new String[]{"Name", "Register No", "Email", "Department", "Specialization", "Admission Year"}), "Scholar Details");
        mainPanel.add(new ModulePanel("research", new String[]{"scholar_id", "title", "domain", "description", "supervisor_id"}, new String[]{"Scholar ID", "Research Title", "Domain", "Description", "Supervisor ID"}), "Research Details");
        mainPanel.add(new ModulePanel("supervisors", new String[]{"name", "department", "email"}, new String[]{"Name", "Department", "Email"}), "Supervisor Details");
        mainPanel.add(new ModulePanel("progress", new String[]{"scholar_id", "report_date", "description", "status"}, new String[]{"Scholar ID", "Date (YYYY-MM-DD)", "Description", "Status"}), "Progress Reports");

        for (String menu : menus) {
            JButton button = new JButton(menu);
            button.setFont(new Font("Arial", Font.BOLD, 14));
            button.setForeground(blue);
            button.setBackground(lightBlue);
            button.setFocusPainted(false);
            button.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(gold, 1),
                    BorderFactory.createEmptyBorder(10, 12, 10, 8)));
            button.setHorizontalAlignment(SwingConstants.LEFT);
            button.setCursor(new Cursor(Cursor.HAND_CURSOR));
            side.add(button);
            button.addActionListener(event -> {
                for (Component component : side.getComponents()) {
                    if (component instanceof JButton) {
                        ((JButton) component).setBackground(lightBlue);
                        ((JButton) component).setForeground(blue);
                    }
                }
                button.setBackground(gold);
                button.setForeground(darkNavy);
                card.show(mainPanel, menu);
                if (menu.equals("Dashboard")) refreshDashboard();
            });
        }

        root.add(top, BorderLayout.NORTH);
        root.add(side, BorderLayout.WEST);
        root.add(mainPanel, BorderLayout.CENTER);
        root.setPreferredSize(new Dimension(1000, 650));
        add(root, BorderLayout.CENTER);
    }

    private final JLabel[] statisticValues = new JLabel[4];

    private JPanel dashboardPanel() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(pageBackground);
        panel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        JLabel heading = new JLabel("Dashboard Overview");
        heading.setFont(new Font("Arial", Font.BOLD, 25));
        panel.add(heading, BorderLayout.NORTH);

        JPanel cards = new JPanel(new GridLayout(2, 2, 20, 20));
        cards.setBackground(pageBackground);
        String[] labels = {"Total Scholars", "Research Projects", "Supervisors", "Progress Reports"};

        for (int i = 0; i < labels.length; i++) {
            JPanel box = new JPanel(new GridLayout(2, 1));
            box.setBackground(Color.WHITE);
            box.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(borderColor),
                    BorderFactory.createMatteBorder(4, 0, 0, 0, gold)));

            statisticValues[i] = new JLabel("0", SwingConstants.CENTER);
            statisticValues[i].setFont(new Font("Arial", Font.BOLD, 30));
            statisticValues[i].setForeground(blue);

            JLabel label = new JLabel(labels[i], SwingConstants.CENTER);
            label.setFont(new Font("Arial", Font.BOLD, 15));
            box.add(statisticValues[i]);
            box.add(label);
            cards.add(box);
        }

        panel.add(cards, BorderLayout.CENTER);
        JLabel footer = new JLabel("Research Scholar Management System", SwingConstants.CENTER);
        panel.add(footer, BorderLayout.SOUTH);
        refreshDashboard();
        return panel;
    }

    private void refreshDashboard() {
        String[] tables = {"scholars", "research", "supervisors", "progress"};
        for (int i = 0; i < tables.length; i++) {
            try (Connection connection = connect();
                 Statement statement = connection.createStatement();
                 ResultSet result = statement.executeQuery("SELECT COUNT(*) FROM " + tables[i])) {
                if (result.next()) statisticValues[i].setText(String.valueOf(result.getInt(1)));
            }
            catch (SQLException e) {
                statisticValues[i].setText("-");
            }
        }
    }

    private class ModulePanel extends JPanel {

        private static final long serialVersionUID = 1L;
        private final String table;
        private final String[] fields;
        private final String[] labels;
        private final String idColumn;
        private final JTable dataTable;
        private final DefaultTableModel model;

        ModulePanel(String table, String[] fields, String[] labels) {
            this.table = table;
            this.fields = fields;
            this.labels = labels;
            this.idColumn = table.equals("scholars") ? "scholar_id" : table.equals("research") ? "research_id" : table.equals("supervisors") ? "supervisor_id" : "progress_id";

            setLayout(new BorderLayout(10, 10));
            setBackground(pageBackground);
            setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

            JLabel heading = new JLabel(table.toUpperCase() + " MANAGEMENT");
            heading.setFont(new Font("Arial", Font.BOLD, 22));
            heading.setForeground(blue);
            add(heading, BorderLayout.NORTH);

            String[] columns = new String[fields.length + 1];
            columns[0] = "ID";
            System.arraycopy(fields, 0, columns, 1, fields.length);

            model = new DefaultTableModel(columns, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

            dataTable = new JTable(model);
            dataTable.setRowHeight(28);
            dataTable.setFont(new Font("Arial", Font.PLAIN, 13));
            dataTable.setGridColor(borderColor);
            dataTable.setSelectionBackground(new Color(255, 239, 190));
            dataTable.setSelectionForeground(darkNavy);
            dataTable.getTableHeader().setBackground(blue);
            dataTable.getTableHeader().setForeground(Color.WHITE);
            dataTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
            JScrollPane tableScroll = new JScrollPane(dataTable);
            tableScroll.setBorder(BorderFactory.createLineBorder(borderColor));
            add(tableScroll, BorderLayout.CENTER);

            JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
            buttons.setBackground(pageBackground);
            JButton addButton = new JButton("Add");
            JButton updateButton = new JButton("Update");
            JButton deleteButton = new JButton("Delete");
            JButton refreshButton = new JButton("Refresh");
            JButton exportButton = new JButton("Export to CSV");
            buttons.add(addButton);
            buttons.add(updateButton);
            buttons.add(deleteButton);
            buttons.add(refreshButton);
            buttons.add(exportButton);

            JButton reportButton = null;
            if (table.equals("research")) {
                reportButton = new JButton("Generate Research Report");
                buttons.add(reportButton);
            }
            add(buttons, BorderLayout.SOUTH);

            addButton.addActionListener(event -> addRecord());
            updateButton.addActionListener(event -> updateRecord());
            deleteButton.addActionListener(event -> deleteRecord());
            refreshButton.addActionListener(event -> loadData());
            exportButton.addActionListener(event -> exportToCSV());
            if (reportButton != null) {
                reportButton.addActionListener(event -> generateResearchReport());
            }
            loadData();
        }

        private void loadData() {
            model.setRowCount(0);
            String sql = "SELECT * FROM " + table;
            try (Connection connection = connect();
                 Statement statement = connection.createStatement();
                 ResultSet result = statement.executeQuery(sql)) {
                while (result.next()) {
                    Object[] row = new Object[fields.length + 1];
                    row[0] = result.getInt(idColumn);
                    for (int i = 0; i < fields.length; i++) row[i + 1] = result.getObject(fields[i]);
                    model.addRow(row);
                }
            }
            catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Load Error: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        private void addRecord() {
            JTextField[] inputs = createInputs(null);
            int result = JOptionPane.showConfirmDialog(this, createForm(inputs), "Add " + table, JOptionPane.OK_CANCEL_OPTION);
            if (result == JOptionPane.OK_OPTION) saveRecord(inputs, -1);
        }

        private void updateRecord() {
            int row = dataTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Please select a record first.");
                return;
            }
            int id = Integer.parseInt(model.getValueAt(row, 0).toString());
            Object[] values = new Object[fields.length];
            for (int i = 0; i < fields.length; i++) values[i] = model.getValueAt(row, i + 1);
            JTextField[] inputs = createInputs(values);
            int result = JOptionPane.showConfirmDialog(this, createForm(inputs), "Update " + table, JOptionPane.OK_CANCEL_OPTION);
            if (result == JOptionPane.OK_OPTION) saveRecord(inputs, id);
        }

        private JTextField[] createInputs(Object[] values) {
            JTextField[] inputs = new JTextField[fields.length];
            for (int i = 0; i < fields.length; i++) inputs[i] = new JTextField(values == null || values[i] == null ? "" : values[i].toString(), 20);
            return inputs;
        }

        private JPanel createForm(JTextField[] inputs) {
            JPanel form = new JPanel(new GridLayout(fields.length, 2, 6, 6));
            for (int i = 0; i < fields.length; i++) {
                form.add(new JLabel(labels[i]));
                form.add(inputs[i]);
            }
            return form;
        }

        private boolean validForeignKey(String column, String value) throws SQLException {
            if (value.isEmpty() && column.equals("supervisor_id")) return true;

            String referencedTable = column.equals("scholar_id") ? "scholars" : "supervisors";
            String referencedColumn = column.equals("scholar_id") ? "scholar_id" : "supervisor_id";

            try (Connection connection = connect();
                 PreparedStatement check = connection.prepareStatement("SELECT 1 FROM " + referencedTable + " WHERE " + referencedColumn + "=?")) {
                check.setInt(1, Integer.parseInt(value));
                try (ResultSet result = check.executeQuery()) {
                    if (result.next()) return true;
                }
            }

            StringBuilder validIds = new StringBuilder();
            try (Connection connection = connect();
                 Statement statement = connection.createStatement();
                 ResultSet result = statement.executeQuery("SELECT " + referencedColumn + ", name FROM " + referencedTable + " ORDER BY " + referencedColumn)) {
                while (result.next()) {
                    if (validIds.length() > 0) validIds.append(", ");
                    validIds.append(result.getInt(1)).append(" - ").append(result.getString(2));
                }
            }

            String label = column.equals("scholar_id") ? "Scholar" : "Supervisor";
            throw new IllegalArgumentException("Invalid " + label + " ID: " + value + ". Available IDs: " + (validIds.length() == 0 ? "No records found. Add a " + label.toLowerCase() + " first." : validIds));
        }

        private void saveRecord(JTextField[] inputs, int id) {
            try {
                for (int i = 0; i < fields.length; i++) {
                    String value = inputs[i].getText().trim();
                    if (value.isEmpty() && fields[i].equals("supervisor_id")) continue;
                    if (value.isEmpty()) throw new IllegalArgumentException(labels[i] + " cannot be empty.");

                    if (fields[i].equals("scholar_id") || fields[i].equals("supervisor_id")) validForeignKey(fields[i], value);
                    else if (fields[i].equals("admission_year")) Integer.parseInt(value);
                    else if (fields[i].equals("report_date")) Date.valueOf(value);
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, e.getMessage(), "Invalid Input", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String sql;
            if (id == -1) {
                sql = "INSERT INTO " + table + " (" + String.join(",", fields) + ") VALUES (" + String.join(",", Collections.nCopies(fields.length, "?")) + ")";
            }
            else {
                String[] assignments = Arrays.stream(fields).map(field -> field + "=?").toArray(String[]::new);
                sql = "UPDATE " + table + " SET " + String.join(",", assignments) + " WHERE " + idColumn + "=?";
            }

            try (Connection connection = connect();
                 PreparedStatement statement = connection.prepareStatement(sql)) {
                for (int i = 0; i < fields.length; i++) {
                    String value = inputs[i].getText().trim();
                    if (value.isEmpty() && fields[i].equals("supervisor_id")) statement.setNull(i + 1, Types.INTEGER);
                    else if (fields[i].equals("admission_year") || fields[i].equals("scholar_id") || fields[i].equals("supervisor_id")) statement.setInt(i + 1, Integer.parseInt(value));
                    else if (fields[i].equals("report_date")) statement.setDate(i + 1, Date.valueOf(value));
                    else statement.setString(i + 1, value);
                }
                if (id != -1) statement.setInt(fields.length + 1, id);
                statement.executeUpdate();
                JOptionPane.showMessageDialog(this, id == -1 ? "Record added successfully." : "Record updated successfully.");
                loadData();
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Operation failed:\n" + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        private void exportToCSV() {
            if (model.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "There are no records to export.");
                return;
            }

            JFileChooser chooser = new JFileChooser();
            chooser.setDialogTitle("Save " + table + " data");
            chooser.setSelectedFile(new File(table + "_data.csv"));

            if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
                return;
            }

            File file = chooser.getSelectedFile();
            if (!file.getName().toLowerCase().endsWith(".csv")) {
                file = new File(file.getParentFile(), file.getName() + ".csv");
            }

            try (BufferedWriter writer = new BufferedWriter(
                    new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8))) {

                // Write column headings
                for (int column = 0; column < model.getColumnCount(); column++) {
                    if (column > 0) writer.write(",");
                    writer.write(csvValue(model.getColumnName(column)));
                }
                writer.newLine();

                // Write all visible table records
                for (int row = 0; row < model.getRowCount(); row++) {
                    for (int column = 0; column < model.getColumnCount(); column++) {
                        if (column > 0) writer.write(",");
                        Object value = model.getValueAt(row, column);
                        writer.write(csvValue(value == null ? "" : value.toString()));
                    }
                    writer.newLine();
                }

                JOptionPane.showMessageDialog(this,
                        "Data exported successfully!\n\nFile saved at:\n" + file.getAbsolutePath(),
                        "Export Complete", JOptionPane.INFORMATION_MESSAGE);
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Could not export data:\n" + e.getMessage(),
                        "Export Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        private String csvValue(String value) {
            String safe = value.replace("\"", "\"\"");
            return "\"" + safe + "\"";
        }

        // Creates a department-style report grouped by research domain.
        private void generateResearchReport() {
            Map<String, List<String[]>> groupedRecords = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
            int totalProjects = 0;
            int totalScholars = 0;
            int totalSupervisors = 0;

            String sql = "SELECT r.research_id, r.title, r.domain, s.name AS scholar_name, " +
                    "s.register_no, s.department, v.name AS supervisor_name " +
                    "FROM research r JOIN scholars s ON r.scholar_id = s.scholar_id " +
                    "LEFT JOIN supervisors v ON r.supervisor_id = v.supervisor_id " +
                    "ORDER BY r.domain, r.title";

            try (Connection connection = connect();
                 Statement statement = connection.createStatement();
                 ResultSet result = statement.executeQuery(sql)) {

                while (result.next()) {
                    String domain = result.getString("domain");
                    if (domain == null || domain.trim().isEmpty()) domain = "Other Research Areas";

                    String[] record = {
                            result.getString("title"),
                            result.getString("scholar_name"),
                            result.getString("register_no"),
                            result.getString("department"),
                            result.getString("supervisor_name")
                    };
                    groupedRecords.computeIfAbsent(domain, key -> new ArrayList<>()).add(record);
                    totalProjects++;
                }

                try (Statement countStatement = connection.createStatement();
                     ResultSet counts = countStatement.executeQuery(
                             "SELECT COUNT(DISTINCT scholar_id), COUNT(DISTINCT supervisor_id) FROM research")) {
                    if (counts.next()) {
                        totalScholars = counts.getInt(1);
                        totalSupervisors = counts.getInt(2);
                    }
                }
            }
            catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Could not generate report:\n" + e.getMessage(),
                        "Report Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (totalProjects == 0) {
                JOptionPane.showMessageDialog(this, "No research records are available to include in the report.");
                return;
            }

            JFileChooser chooser = new JFileChooser();
            chooser.setDialogTitle("Save Printable Research Report");
            chooser.setSelectedFile(new File("Research_Project_Report.html"));
            if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return;

            File file = chooser.getSelectedFile();
            if (!file.getName().toLowerCase().endsWith(".html")) {
                file = new File(file.getParentFile(), file.getName() + ".html");
            }

            try (BufferedWriter writer = new BufferedWriter(
                    new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8))) {
                writer.write("<!DOCTYPE html><html><head><meta charset='UTF-8'>");
                writer.write("<title>Research Project Report</title>");
                writer.write("<style>");
                writer.write("body{font-family:Arial,sans-serif;margin:35px;color:#222}");
                writer.write(".header{text-align:center;border-bottom:4px solid #f5b21e;padding-bottom:15px}");
                writer.write("h1{color:#12265c;margin-bottom:6px;font-size:24px}");
                writer.write("h2{color:#12265c;background:#e2eaf8;border-left:5px solid #f5b21e;padding:9px;margin-top:28px;font-size:17px}");
                writer.write("table{width:100%;border-collapse:collapse;margin:10px 0 20px}");
                writer.write("th,td{border:1px solid #999;padding:9px;text-align:left;font-size:12px}");
                writer.write("th{background:#12265c;color:white;border-bottom:3px solid #f5b21e} .summary{margin-top:25px;padding:14px;background:#f4f6fb;border:1px solid #d7deee;border-top:4px solid #f5b21e}");
                writer.write(".footer{text-align:center;color:#666;margin-top:35px;font-size:11px}");
                writer.write("@media print{body{margin:15mm}h2{break-after:avoid}tr{break-inside:avoid}button{display:none}}");
                writer.write("</style></head><body>");
                writer.write("<div class='header'><h1>SRM INSTITUTE OF SCIENCE AND TECHNOLOGY</h1>");
                writer.write("<h3>RESEARCH PROJECT REPORT</h3>");
                writer.write("<p>Academic Year 2026–2027</p></div>");
                writer.write("<p><b>Report generated:</b> " + java.time.LocalDate.now() + "</p>");

                for (Map.Entry<String, List<String[]>> entry : groupedRecords.entrySet()) {
                    writer.write("<h2>Research Domain: " + htmlEscape(entry.getKey()) + "</h2>");
                    writer.write("<table><tr><th>Project Title</th><th>Scholar Name</th><th>Register No.</th><th>Department</th><th>Supervisor</th></tr>");
                    for (String[] record : entry.getValue()) {
                        writer.write("<tr>");
                        for (String value : record) {
                            writer.write("<td>" + htmlEscape(value == null || value.trim().isEmpty() ? "Not Assigned" : value) + "</td>");
                        }
                        writer.write("</tr>");
                    }
                    writer.write("</table>");
                }

                writer.write("<div class='summary'><h2>Report Summary</h2>");
                writer.write("<p><b>Total Research Projects:</b> " + totalProjects + "</p>");
                writer.write("<p><b>Scholars Involved:</b> " + totalScholars + "</p>");
                writer.write("<p><b>Supervisors Involved:</b> " + totalSupervisors + "</p></div>");
                writer.write("<div class='footer'>Generated by SRM Research Hub</div>");
                writer.write("</body></html>");
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Could not save report:\n" + e.getMessage(),
                        "Report Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int open = JOptionPane.showConfirmDialog(this,
                    "Research report saved successfully!\n\n" + file.getAbsolutePath() +
                            "\n\nOpen it now to print or choose Save as PDF?",
                    "Report Generated", JOptionPane.YES_NO_OPTION);
            if (open == JOptionPane.YES_OPTION && Desktop.isDesktopSupported()) {
                try {
                    Desktop.getDesktop().open(file);
                }
                catch (Exception e) {
                    JOptionPane.showMessageDialog(this, "Report saved. Open this file manually:\n" + file.getAbsolutePath());
                }
            }
        }

        private String htmlEscape(String value) {
            return value.replace("&", "&amp;").replace("<", "&lt;")
                    .replace(">", "&gt;").replace("\"", "&quot;").replace("'", "&#39;");
        }

        private void deleteRecord() {
            int row = dataTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Please select a record first.");
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(this, "Delete the selected record?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
            if (confirm != JOptionPane.YES_OPTION) return;

            int id = Integer.parseInt(model.getValueAt(row, 0).toString());
            try (Connection connection = connect();
                 PreparedStatement statement = connection.prepareStatement("DELETE FROM " + table + " WHERE " + idColumn + "=?")) {
                statement.setInt(1, id);
                statement.executeUpdate();
                JOptionPane.showMessageDialog(this, "Record deleted successfully.");
                loadData();
            }
            catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Cannot delete this record. It may be linked to another record.\n" + e.getMessage(), "Delete Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Research Hub - Research Scholar Management");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(new ResearchHub());
            frame.setSize(1100, 700);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}