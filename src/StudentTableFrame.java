
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import javax.swing.RowFilter;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentTableFrame extends JFrame {

    private final Color BG = new Color(9, 9, 12);
    private final Color SIDEBAR = new Color(15, 15, 19);
    private final Color PANEL = new Color(27, 27, 32);
    private final Color RED = new Color(181, 18, 38);
    private final Color BRIGHT_RED = new Color(235, 35, 55);
    private final Color WHITE = new Color(250, 250, 250);
    private final Color MUTED = new Color(170, 170, 180);

    private JTable table;
    private DefaultTableModel model;
    private TableRowSorter<DefaultTableModel> sorter;

    private JTextField searchField;
    private JComboBox<String> departmentFilter;

    private JLabel totalStudentsLabel;
    private JLabel showingLabel;

    public StudentTableFrame() {

        setTitle("EVENTIFY | Student Management");
        setSize(1200, 700);
        setMinimumSize(new Dimension(950, 600));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BG);

        // ================= HEADER =================

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(SIDEBAR);
        header.setBorder(new EmptyBorder(22, 30, 22, 30));

        JPanel headingPanel = new JPanel();
        headingPanel.setOpaque(false);
        headingPanel.setLayout(
            new BoxLayout(headingPanel, BoxLayout.Y_AXIS)
        );

        JLabel title = new JLabel("Student Management");
        title.setFont(new Font("Arial", Font.BOLD, 27));
        title.setForeground(WHITE);

        JLabel subtitle = new JLabel(
            "View and manage registered college students."
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitle.setForeground(MUTED);

        headingPanel.add(title);
        headingPanel.add(Box.createVerticalStrut(7));
        headingPanel.add(subtitle);

        JLabel logo = new JLabel("EVENTIFY");
        logo.setFont(new Font("Arial", Font.BOLD, 19));
        logo.setForeground(BRIGHT_RED);

        header.add(headingPanel, BorderLayout.WEST);
        header.add(logo, BorderLayout.EAST);

        // ================= MAIN =================

        JPanel main = new JPanel(new BorderLayout(15, 20));
        main.setBackground(BG);
        main.setBorder(
            new EmptyBorder(25, 30, 25, 30)
        );

        // ================= STATISTICS CARD =================

        JPanel statsCard = new JPanel(new BorderLayout());
        statsCard.setBackground(PANEL);

        statsCard.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(
                    1, 3, 1, 1, RED
                ),
                new EmptyBorder(15, 20, 15, 20)
            )
        );

        JLabel statsTitle = new JLabel("TOTAL STUDENTS");
        statsTitle.setFont(new Font("Arial", Font.BOLD, 11));
        statsTitle.setForeground(MUTED);

        totalStudentsLabel = new JLabel("0");
        totalStudentsLabel.setFont(
            new Font("Arial", Font.BOLD, 30)
        );
        totalStudentsLabel.setForeground(BRIGHT_RED);

        JPanel statsText = new JPanel();
        statsText.setOpaque(false);
        statsText.setLayout(
            new BoxLayout(statsText, BoxLayout.Y_AXIS)
        );

        statsText.add(statsTitle);
        statsText.add(Box.createVerticalStrut(5));
        statsText.add(totalStudentsLabel);

        statsCard.add(statsText, BorderLayout.WEST);
        statsCard.setPreferredSize(new Dimension(200, 90));

        // ================= SEARCH =================

        JPanel searchPanel = new JPanel(new BorderLayout(8, 5));
        searchPanel.setOpaque(false);

        JLabel searchLabel = new JLabel("SEARCH STUDENTS");
        searchLabel.setFont(new Font("Arial", Font.BOLD, 11));
        searchLabel.setForeground(MUTED);

        searchField = new JTextField();
        styleInput(searchField);
        searchField.setToolTipText("Search by student name or email");

        searchPanel.add(searchLabel, BorderLayout.NORTH);
        searchPanel.add(searchField, BorderLayout.CENTER);

        // ================= DEPARTMENT FILTER =================

        JPanel filterPanel = new JPanel(new BorderLayout(8, 5));
        filterPanel.setOpaque(false);

        JLabel filterLabel = new JLabel("FILTER BY DEPARTMENT");
        filterLabel.setFont(new Font("Arial", Font.BOLD, 11));
        filterLabel.setForeground(MUTED);

        departmentFilter = new JComboBox<>();
        departmentFilter.setFont(
            new Font("Arial", Font.PLAIN, 13)
        );
        departmentFilter.setForeground(WHITE);
        departmentFilter.setBackground(PANEL);
        departmentFilter.setFocusable(false);

        filterPanel.add(filterLabel, BorderLayout.NORTH);
        filterPanel.add(departmentFilter, BorderLayout.CENTER);

        JPanel filters = new JPanel(
            new GridLayout(1, 2, 15, 0)
        );
        filters.setOpaque(false);
        filters.add(searchPanel);
        filters.add(filterPanel);

        // ================= TABLE =================

        String[] columns = {
            "Student ID",
            "Student Name",
            "Department",
            "Email",
            "Events Registered"
        };

        model = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);

        table.setRowHeight(43);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setForeground(WHITE);
        table.setBackground(PANEL);
        table.setGridColor(new Color(55, 55, 65));

        table.setSelectionBackground(new Color(105, 10, 28));
        table.setSelectionForeground(WHITE);
        table.setShowVerticalLines(false);

        table.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        table.setAutoResizeMode(
            JTable.AUTO_RESIZE_OFF
        );

        table.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 12)
        );

        table.getTableHeader().setBackground(
            new Color(105, 10, 28)
        );

        table.getTableHeader().setForeground(WHITE);
        table.getTableHeader().setPreferredSize(
            new Dimension(0, 45)
        );

        table.getTableHeader().setReorderingAllowed(false);

        table.getColumnModel().getColumn(0).setPreferredWidth(90);
        table.getColumnModel().getColumn(1).setPreferredWidth(190);
        table.getColumnModel().getColumn(2).setPreferredWidth(160);
        table.getColumnModel().getColumn(3).setPreferredWidth(240);
        table.getColumnModel().getColumn(4).setPreferredWidth(350);

        sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(
            BorderFactory.createLineBorder(
                new Color(75, 30, 42)
            )
        );
        scrollPane.getViewport().setBackground(PANEL);
        scrollPane.getHorizontalScrollBar().setUnitIncrement(15);

        // ================= TABLE FOOTER =================

        JPanel tableFooter = new JPanel(new BorderLayout());
        tableFooter.setOpaque(false);

        showingLabel = new JLabel("Showing 0 students");
        showingLabel.setFont(
            new Font("Arial", Font.PLAIN, 11)
        );
        showingLabel.setForeground(MUTED);

        JButton refreshButton = new JButton("REFRESH");
        styleButton(refreshButton);

        tableFooter.add(showingLabel, BorderLayout.WEST);
        tableFooter.add(refreshButton, BorderLayout.EAST);

        // ================= TOP CONTENT =================

        JPanel topContent = new JPanel();
        topContent.setOpaque(false);
        topContent.setLayout(
            new BoxLayout(topContent, BoxLayout.Y_AXIS)
        );

        topContent.add(statsCard);
        topContent.add(Box.createVerticalStrut(22));
        topContent.add(filters);

        // ================= TABLE PANEL =================

        JPanel tablePanel = new JPanel(
            new BorderLayout(0, 10)
        );
        tablePanel.setOpaque(false);

        JLabel tableTitle = new JLabel("REGISTERED STUDENTS");
        tableTitle.setFont(
            new Font("Arial", Font.BOLD, 14)
        );
        tableTitle.setForeground(BRIGHT_RED);

        tablePanel.add(tableTitle, BorderLayout.NORTH);
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        tablePanel.add(tableFooter, BorderLayout.SOUTH);

        main.add(topContent, BorderLayout.NORTH);
        main.add(tablePanel, BorderLayout.CENTER);

        add(header, BorderLayout.NORTH);
        add(main, BorderLayout.CENTER);

        // ================= SEARCH ACTION =================

        searchField.getDocument().addDocumentListener(
            new DocumentListener() {

                public void insertUpdate(DocumentEvent e) {
                    applyFilters();
                }

                public void removeUpdate(DocumentEvent e) {
                    applyFilters();
                }

                public void changedUpdate(DocumentEvent e) {
                    applyFilters();
                }
            }
        );

        departmentFilter.addActionListener(
            e -> applyFilters()
        );

        refreshButton.addActionListener(
            e -> loadStudents()
        );

        // LOAD STUDENTS

        loadStudents();

        setVisible(true);
    }

    // ================= INPUT STYLE =================

    private void styleInput(JTextField field) {

        field.setFont(new Font("Arial", Font.PLAIN, 13));
        field.setForeground(WHITE);
        field.setCaretColor(BRIGHT_RED);
        field.setBackground(PANEL);

        field.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(75, 75, 85)
                ),
                new EmptyBorder(10, 12, 10, 12)
            )
        );

        field.setPreferredSize(new Dimension(250, 42));
    }

    // ================= BUTTON STYLE =================

    private void styleButton(JButton button) {

        button.setFont(new Font("Arial", Font.BOLD, 11));
        button.setForeground(WHITE);
        button.setBackground(RED);
        button.setFocusPainted(false);

        button.setBorder(
            new EmptyBorder(12, 22, 12, 22)
        );

        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );
    }

    // ================= LOAD STUDENTS =================

    private void loadStudents() {

        model.setRowCount(0);

        String sql =
            "SELECT s.student_id, s.name, s.department, s.email, " +
            "GROUP_CONCAT(DISTINCT e.event_name " +
            "ORDER BY e.event_name SEPARATOR ', ') AS events_registered " +
            "FROM students s " +
            "LEFT JOIN registrations r ON s.student_id = r.student_id " +
            "LEFT JOIN events e ON r.event_id = e.event_id " +
            "GROUP BY s.student_id, s.name, s.department, s.email " +
            "ORDER BY s.student_id";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                String events = rs.getString("events_registered");

                if (events == null) {
                    events = "Not Registered";
                }

                model.addRow(new Object[]{
                    rs.getInt("student_id"),
                    rs.getString("name"),
                    rs.getString("department"),
                    rs.getString("email"),
                    events
                });
            }

            totalStudentsLabel.setText(
                String.valueOf(model.getRowCount())
            );

            updateDepartmentFilter();
            applyFilters();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Error loading students:\n" + e.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ================= DEPARTMENT FILTER =================

    private void updateDepartmentFilter() {

        String selected =
            (String) departmentFilter.getSelectedItem();

        departmentFilter.removeAllItems();
        departmentFilter.addItem("All Departments");

        for (int i = 0; i < model.getRowCount(); i++) {

            String department =
                String.valueOf(model.getValueAt(i, 2));

            boolean exists = false;

            for (int j = 1; j < departmentFilter.getItemCount(); j++) {

                if (departmentFilter.getItemAt(j)
                    .equalsIgnoreCase(department)) {

                    exists = true;
                    break;
                }
            }

            if (!exists) {
                departmentFilter.addItem(department);
            }
        }

        if (selected != null) {

            departmentFilter.setSelectedItem(selected);

            if (departmentFilter.getSelectedIndex() == -1) {
                departmentFilter.setSelectedIndex(0);
            }
        }
    }

    // ================= SEARCH AND FILTER =================

    private void applyFilters() {

        String search = searchField.getText().trim();

        String department =
            (String) departmentFilter.getSelectedItem();

        RowFilter<DefaultTableModel, Integer> filter =
            new RowFilter<DefaultTableModel, Integer>() {

                @Override
                public boolean include(
                    Entry<? extends DefaultTableModel,
                    ? extends Integer> entry
                ) {

                    String name = entry.getStringValue(1);
                    String email = entry.getStringValue(3);

                    String studentDepartment =
                        entry.getStringValue(2);

                    boolean matchesSearch =
                        name.toLowerCase().contains(
                            search.toLowerCase()
                        ) ||
                        email.toLowerCase().contains(
                            search.toLowerCase()
                        );

                    boolean matchesDepartment =
                        department == null ||
                        department.equals("All Departments") ||
                        studentDepartment.equalsIgnoreCase(department);

                    return matchesSearch && matchesDepartment;
                }
            };

        sorter.setRowFilter(filter);

        showingLabel.setText(
            "Showing " + table.getRowCount() +
            " of " + model.getRowCount() + " students"
        );
    }
}
