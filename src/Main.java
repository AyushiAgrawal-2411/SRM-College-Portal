
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;

public class Main extends JFrame {

    String[] categories = {
            "Journal", "Conference", "Patent", "Consultancy",
            "Award", "Achievement", "Faculty", "Student"
    };

    JTextField titleField = new JTextField(15);
    JTextField personField = new JTextField(15);
    JTextField yearField = new JTextField(6);
    JTextField searchField = new JTextField(15);

    JComboBox<String> categoryBox =
            new JComboBox<>(categories);

    DefaultTableModel model = new DefaultTableModel(
            new String[]{"Category", "Title / Name", "Person", "Year"}, 0
    ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    JTable table = new JTable(model);
    TableRowSorter<DefaultTableModel> sorter =
            new TableRowSorter<>(model);

    JLabel[] countLabels = new JLabel[categories.length];

    ArrayList<String[]> records = new ArrayList<>();

    File dataFile = new File("college_records.txt");


    public Main() {
        setTitle("College Research & Achievements Portal");
        setSize(1200, 780);
        setMinimumSize(new Dimension(950, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        getContentPane().setBackground(new Color(245, 247, 252));

        createDashboard();
        createForm();
        createTable();
        loadRecords();
        refreshTable();

        setVisible(true);
    }



    void createDashboard() {
        JPanel dashboard = new JPanel(new GridLayout(2, 4, 15, 15));
        dashboard.setBorder(BorderFactory.createEmptyBorder(
                20, 20, 20, 20));
        dashboard.setBackground(new Color(245, 247, 252));

        Color[] cardColors = {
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
            card.setBackground(cardColors[i]);
            card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(
                            new Color(220, 225, 237)),
                    BorderFactory.createEmptyBorder(12, 12, 12, 12)
            ));

            JLabel name = new JLabel(categories[i]);
            name.setFont(new Font("SansSerif", Font.BOLD, 16));
            name.setForeground(new Color(45, 55, 85));
            name.setHorizontalAlignment(SwingConstants.CENTER);

            countLabels[i] = new JLabel("0");
            countLabels[i].setFont(
                    new Font("SansSerif", Font.BOLD, 30));
            countLabels[i].setForeground(new Color(42, 79, 190));
            countLabels[i].setHorizontalAlignment(SwingConstants.CENTER);

            card.add(name);
            card.add(countLabels[i]);
            dashboard.add(card);
        }

        add(dashboard, BorderLayout.NORTH);
    }



    void createForm() {
        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 12));
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(5, 15, 5, 15),
                BorderFactory.createTitledBorder("Add a New College Record")
        ));

        Font labelFont = new Font("SansSerif", Font.PLAIN, 14);

        JLabel categoryLabel = new JLabel("Category:");
        JLabel titleLabel = new JLabel("Title / Name:");
        JLabel personLabel = new JLabel("Person:");
        JLabel yearLabel = new JLabel("Year:");

        categoryLabel.setFont(labelFont);
        titleLabel.setFont(labelFont);
        personLabel.setFont(labelFont);
        yearLabel.setFont(labelFont);

        categoryBox.setFont(labelFont);
        titleField.setFont(labelFont);
        personField.setFont(labelFont);
        yearField.setFont(labelFont);

        titleField.setPreferredSize(new Dimension(150, 30));
        personField.setPreferredSize(new Dimension(150, 30));
        yearField.setPreferredSize(new Dimension(65, 30));
        categoryBox.setPreferredSize(new Dimension(125, 30));

        form.add(categoryLabel);
        form.add(categoryBox);
        form.add(titleLabel);
        form.add(titleField);
        form.add(personLabel);
        form.add(personField);
        form.add(yearLabel);
        form.add(yearField);

        JButton addButton = new JButton("Add Record");
        JButton deleteButton = new JButton("Delete Selected");
        JButton clearButton = new JButton("Clear Fields");

        styleButton(addButton, new Color(55, 91, 220), Color.WHITE);
        styleButton(deleteButton, new Color(220, 65, 80), Color.WHITE);
        styleButton(clearButton, new Color(235, 239, 248),
                new Color(40, 50, 75));

        addButton.addActionListener(e -> addRecord());
        deleteButton.addActionListener(e -> deleteRecord());
        clearButton.addActionListener(e -> clearFields());

        form.add(addButton);
        form.add(deleteButton);
        form.add(clearButton);

        add(form, BorderLayout.SOUTH);
    }


    void createTable() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(5, 15, 15, 15));

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        searchPanel.setBackground(new Color(245, 247, 252));
        searchField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        searchField.setPreferredSize(new Dimension(250, 32));
        searchPanel.add(new JLabel("Search records:"));
        searchPanel.add(searchField);

        JButton searchButton = new JButton("Search");
        JButton showAllButton = new JButton("Show All");
        styleButton(searchButton, new Color(55, 91, 220), Color.WHITE);
        styleButton(showAllButton, new Color(226, 234, 248),
                new Color(35, 50, 85));

        searchButton.addActionListener(e -> searchRecords());
        showAllButton.addActionListener(e -> {
            searchField.setText("");
            sorter.setRowFilter(null);
        });

        searchButton.addActionListener(e -> searchRecords());
        showAllButton.addActionListener(e -> {
            searchField.setText("");
            sorter.setRowFilter(null);
        });

        searchField.addActionListener(e -> searchRecords());

        panel.add(searchPanel, BorderLayout.NORTH);


        table.setRowHeight(32);
        table.setFillsViewportHeight(true);
        table.setRowSorter(sorter);

        table.setFont(new Font("SansSerif", Font.PLAIN, 14));
        table.setForeground(new Color(40, 50, 75));
        table.setBackground(Color.WHITE);
        table.setGridColor(new Color(230, 234, 242));
        table.setShowVerticalLines(false);
        table.setSelectionBackground(new Color(220, 232, 255));
        table.setSelectionForeground(new Color(25, 55, 120));

        table.getTableHeader().setFont(
                new Font("SansSerif", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(226, 234, 248));
        table.getTableHeader().setForeground(new Color(30, 50, 90));
        table.getTableHeader().setPreferredSize(new Dimension(0, 38));
        table.getTableHeader().setReorderingAllowed(false);


        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.add(showAllButton);
        panel.add(bottom, BorderLayout.SOUTH);

        add(panel, BorderLayout.CENTER);
    }

    void addRecord() {
        String category = (String) categoryBox.getSelectedItem();
        String title = titleField.getText().trim();
        String person = personField.getText().trim();
        String year = yearField.getText().trim();

        if (title.isEmpty() || person.isEmpty() || year.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please fill in all fields.");
            return;
        }

        try {
            int y = Integer.parseInt(year);
            if (y < 1900 || y > 2100) {
                JOptionPane.showMessageDialog(this,
                        "Enter a valid year between 1900 and 2100.");
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Year must be a number.");
            return;
        }

        records.add(new String[]{category, title, person, year});
        saveRecords();
        refreshTable();
        clearFields();

        JOptionPane.showMessageDialog(this,
                "Record added successfully!");
    }

    void deleteRecord() {
        int selected = table.getSelectedRow();

        if (selected == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a record from the table.");
            return;
        }

        int answer = JOptionPane.showConfirmDialog(this,
                "Delete the selected record?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);

        if (answer == JOptionPane.YES_OPTION) {
            int modelRow = table.convertRowIndexToModel(selected);
            records.remove(modelRow);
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
                    RowFilter.regexFilter("(?i)" +
                            java.util.regex.Pattern.quote(text))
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
        try (PrintWriter out = new PrintWriter(
                new FileWriter(dataFile))) {
            for (String[] record : records) {
                for (int i = 0; i < record.length; i++) {
                    record[i] = record[i].replace("|", "/")
                            .replace("\n", " ");
                }
                out.println(String.join("|", record));
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                    "Could not save records.");
        }
    }

    void loadRecords() {
        if (!dataFile.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(
                new FileReader(dataFile))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] record = line.split("\\|", -1);

                if (record.length == 4) {
                    records.add(record);
                }
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                    "Could not load saved records.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main());
    }
    void styleButton(JButton button, Color background, Color foreground) {
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setBackground(background);
        button.setForeground(foreground);
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(9, 14, 9, 14));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}
