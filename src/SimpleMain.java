import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.util.regex.Pattern;
public class SimpleMain extends JFrame {
    String[] categories = {
            "Journal", "Conference", "Patent", "Consultancy",
            "Award", "Achievement", "Faculty", "Student"
    };
    JTextField titleField = new JTextField(12);
    JTextField personField = new JTextField(12);
    JTextField yearField = new JTextField(5);
    JTextField searchField = new JTextField(12);
    JComboBox<String> categoryBox = new JComboBox<>(categories);
    DefaultTableModel model = new DefaultTableModel(
            new String[]{"Category", "Title / Name", "Person", "Year"}, 0
    ) {
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    JTable table = new JTable(model);
    TableRowSorter<DefaultTableModel> sorter =
            new TableRowSorter<>(model);
    JLabel[] countLabels = new JLabel[categories.length];
    ArrayList<String[]> records = new ArrayList<>();
    File dataFile = new File("simple_college_records.txt");
    Color background = new Color(245, 247, 252);
    Color blue = new Color(55, 91, 220);
    public SimpleMain() {
        setTitle("College Research & Achievements Portal");
        setSize(1100, 720);
        setMinimumSize(new Dimension(900, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(background);
        createDashboard();
        createTable();
        createForm();
        loadRecords();
        refreshTable();
        setVisible(true);
    }
    void createDashboard() {
        JPanel dashboard = new JPanel(new GridLayout(2, 4, 12, 12));
        dashboard.setBackground(background);
        dashboard.setBorder(
                BorderFactory.createEmptyBorder(18, 18, 5, 18)
        );
        Color[] colors = {
                new Color(237, 228, 255),
                new Color(224, 240, 255),
                new Color(222, 247, 231),
                new Color(255, 237, 219),
                new Color(255, 226, 233),
                new Color(218, 248, 248),
                new Color(232, 230, 255),
                new Color(224, 239, 255)
        };
        for (int i = 0; i < categories.length; i++) {
            JPanel card = new JPanel(new GridLayout(2, 1, 5, 5));
            card.setBackground(colors[i]);
            card.setBorder(
                    BorderFactory.createEmptyBorder(10, 8, 10, 8)
            );
            JLabel name = new JLabel(
                    categories[i], SwingConstants.CENTER
            );
            name.setFont(new Font("SansSerif", Font.BOLD, 15));
            countLabels[i] = new JLabel("0", SwingConstants.CENTER);
            countLabels[i].setFont(
                    new Font("SansSerif", Font.BOLD, 28)
            );
            countLabels[i].setForeground(blue);
            card.add(name);
            card.add(countLabels[i]);
            dashboard.add(card);
        }
        add(dashboard, BorderLayout.NORTH);
    }
    void createTable() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBackground(background);
        panel.setBorder(
                BorderFactory.createEmptyBorder(5, 18, 8, 18)
        );
        JPanel searchPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 8, 8)
        );
        searchPanel.setBackground(background);
        JButton searchButton = new JButton("Search");
        JButton showAllButton = new JButton("Show All");
        styleButton(searchButton, blue, Color.WHITE);
        styleButton(showAllButton,
                new Color(226, 234, 248), new Color(35, 50, 85));
        searchButton.addActionListener(e -> searchRecords());
        searchField.addActionListener(e -> searchRecords());
        showAllButton.addActionListener(e -> {
            searchField.setText("");
            sorter.setRowFilter(null);
        });
        searchPanel.add(new JLabel("Search records:"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(showAllButton);
        panel.add(searchPanel, BorderLayout.NORTH);
        table.setRowHeight(30);
        table.setFont(new Font("SansSerif", Font.PLAIN, 14));
        table.setSelectionBackground(new Color(220, 232, 255));
        table.setGridColor(new Color(230, 234, 242));
        table.setShowVerticalLines(false);
        table.setRowSorter(sorter);
        table.getTableHeader().setFont(
                new Font("SansSerif", Font.BOLD, 14)
        );
        table.getTableHeader().setBackground(
                new Color(226, 234, 248)
        );
        table.getTableHeader().setReorderingAllowed(false);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        add(panel, BorderLayout.CENTER);
    }
    void createForm() {
        JPanel form = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 8, 12)
        );
        form.setBackground(Color.WHITE);
        form.setBorder(
                BorderFactory.createTitledBorder("Add a New College Record")
        );
        form.add(new JLabel("Category:"));
        form.add(categoryBox);
        form.add(new JLabel("Title / Name:"));
        form.add(titleField);
        form.add(new JLabel("Person:"));
        form.add(personField);
        form.add(new JLabel("Year:"));
        form.add(yearField);
        JButton addButton = new JButton("Add Record");
        JButton deleteButton = new JButton("Delete Selected");
        JButton clearButton = new JButton("Clear Fields");
        styleButton(addButton, blue, Color.WHITE);
        styleButton(deleteButton,
                new Color(220, 65, 80), Color.WHITE);
        styleButton(clearButton,
                new Color(226, 234, 248), new Color(35, 50, 85));
        addButton.addActionListener(e -> addRecord());
        deleteButton.addActionListener(e -> deleteRecord());
        clearButton.addActionListener(e -> clearFields());
        form.add(addButton);
        form.add(deleteButton);
        form.add(clearButton);
        add(form, BorderLayout.SOUTH);
    }
    void addRecord() {
        String category = (String) categoryBox.getSelectedItem();
        String title = titleField.getText().trim();
        String person = personField.getText().trim();
        String year = yearField.getText().trim();
        if (title.isEmpty() || person.isEmpty() || year.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this, "Please fill in all fields."
            );
            return;
        }
        try {
            int y = Integer.parseInt(year);

            if (y < 1900 || y > 2100) {
                JOptionPane.showMessageDialog(
                        this, "Enter a year between 1900 and 2100."
                );
                return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    this, "Year must be a number."
            );
            return;
        }
        records.add(new String[]{category, title, person, year});
        saveRecords();
        refreshTable();
        clearFields();
        JOptionPane.showMessageDialog(
                this, "Record added successfully!"
        );
    }
    void deleteRecord() {
        int selected = table.getSelectedRow();
        if (selected == -1) {
            JOptionPane.showMessageDialog(
                    this, "Please select a record."
            );
            return;
        }
        int answer = JOptionPane.showConfirmDialog(
                this,
                "Delete the selected record?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );
        if (answer == JOptionPane.YES_OPTION) {
            int row = table.convertRowIndexToModel(selected);
            records.remove(row);
            saveRecords();
            refreshTable();
        }
    }
    void searchRecords() {
        String text = searchField.getText().trim();
        if (text.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(
                    RowFilter.regexFilter(
                            "(?i)" + Pattern.quote(text)
                    )
            );
        }
    }
    void clearFields() {
        titleField.setText("");
        personField.setText("");
        yearField.setText("");
        categoryBox.setSelectedIndex(0);
        table.clearSelection();
    }
    void refreshTable() {
        model.setRowCount(0);
        int[] counts = new int[categories.length];
        for (String[] record : records) {
            model.addRow(record);
            for (int i = 0; i < categories.length; i++) {
                if (record[0].equals(categories[i])) {
                    counts[i]++;
                    break;
                }
            }
        }
        for (int i = 0; i < categories.length; i++) {
            countLabels[i].setText(String.valueOf(counts[i]));
        }
    }
    void saveRecords() {
        try (PrintWriter out =
                     new PrintWriter(new FileWriter(dataFile))) {
            for (String[] record : records) {
                String[] safeRecord = record.clone();
                for (int i = 0; i < safeRecord.length; i++) {
                    safeRecord[i] = safeRecord[i]
                            .replace("|", "/")
                            .replace("\n", " ");
                }
                out.println(String.join("|", safeRecord));
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(
                    this, "Could not save records."
            );
        }
    }
    void loadRecords() {
        if (!dataFile.exists()) {
            return;
        }
        try (BufferedReader reader =
                     new BufferedReader(new FileReader(dataFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] record = line.split("\\|", -1);
                if (record.length == 4) {
                    records.add(record);
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(
                    this, "Could not load saved records."
            );
        }
    }
    void styleButton(JButton button, Color bg, Color fg) {
        button.setBackground(bg);
        button.setForeground(fg);
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SimpleMain());
    }
}
