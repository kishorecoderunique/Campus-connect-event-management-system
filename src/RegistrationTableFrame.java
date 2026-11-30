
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

public class RegistrationTableFrame extends JFrame {

    private final Color BG = new Color(9, 9, 12);
    private final Color SIDEBAR = new Color(15, 15, 19);
    private final Color PANEL = new Color(27, 27, 32);
    private final Color RED = new Color(181, 18, 38);
    private final Color BRIGHT_RED = new Color(235, 35, 55);
    private final Color WHITE = new Color(250, 250, 250);
    private final Color MUTED = new Color(170, 170, 180);

    private DefaultTableModel model;
    private JTable table;
    private TableRowSorter<DefaultTableModel> sorter;

    private JTextField searchField;
    private JComboBox<String> statusFilter;

    private JLabel totalRegistrationsLabel;
    private JLabel showingLabel;

    public RegistrationTableFrame() {

        setTitle("EVENTIFY | Registration Management");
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

        JLabel title = new JLabel("Registration Management");
        title.setFont(new Font("Arial", Font.BOLD, 27));
        title.setForeground(WHITE);

        JLabel subtitle = new JLabel(
            "Monitor all student event registrations."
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
        main.setBorder(new EmptyBorder(25, 30, 25, 30));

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

        JLabel statsTitle = new JLabel("TOTAL REGISTRATIONS");
        statsTitle.setFont(new Font("Arial", Font.BOLD, 11));
        statsTitle.setForeground(MUTED);

        totalRegistrationsLabel = new JLabel("0");
        totalRegistrationsLabel.setFont(
            new Font("Arial", Font.BOLD, 30)
        );
        totalRegistrationsLabel.setForeground(BRIGHT_RED);

        JPanel statsText = new JPanel();
        statsText.setOpaque(false);
        statsText.setLayout(
            new BoxLayout(statsText, BoxLayout.Y_AXIS)
        );

        statsText.add(statsTitle);
        statsText.add(Box.createVerticalStrut(5));
        statsText.add(totalRegistrationsLabel);

        statsCard.add(statsText, BorderLayout.WEST);
        statsCard.setPreferredSize(new Dimension(250, 90));

        // ================= SEARCH =================

        JPanel searchPanel = new JPanel(new BorderLayout(8, 5));
        searchPanel.setOpaque(false);

        JLabel searchLabel = new JLabel("SEARCH REGISTRATIONS");
        searchLabel.setFont(new Font("Arial", Font.BOLD, 11));
        searchLabel.setForeground(MUTED);

        searchField = new JTextField();
        styleInput(searchField);

        searchField.setToolTipText(
            "Search by student name, email or event name"
        );

        searchPanel.add(searchLabel, BorderLayout.NORTH);
        searchPanel.add(searchField, BorderLayout.CENTER);

        // ================= STATUS FILTER =================

        JPanel filterPanel = new JPanel(new BorderLayout(8, 5));
        filterPanel.setOpaque(false);

        JLabel filterLabel = new JLabel("FILTER BY STATUS");
        filterLabel.setFont(new Font("Arial", Font.BOLD, 11));
        filterLabel.setForeground(MUTED);

        statusFilter = new JComboBox<>();
        statusFilter.setFont(new Font("Arial", Font.PLAIN, 13));
        statusFilter.setForeground(WHITE);
        statusFilter.setBackground(PANEL);
        statusFilter.setFocusable(false);

        filterPanel.add(filterLabel, BorderLayout.NORTH);
        filterPanel.add(statusFilter, BorderLayout.CENTER);

        JPanel filters = new JPanel(
            new GridLayout(1, 2, 15, 0)
        );
        filters.setOpaque(false);
        filters.add(searchPanel);
        filters.add(filterPanel);

        // ================= TABLE =================

        String[] columns = {
            "Registration ID",
            "Student Name",
            "Email",
            "Event Name",
            "Registration Date",
            "Status"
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

        sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(
            BorderFactory.createLineBorder(
                new Color(75, 30, 42)
            )
        );

        scrollPane.getViewport().setBackground(PANEL);
        scrollPane.getVerticalScrollBar().setUnitIncrement(15);

        // ================= TABLE FOOTER =================

        JPanel tableFooter = new JPanel(new BorderLayout());
        tableFooter.setOpaque(false);

        showingLabel = new JLabel("Showing 0 registrations");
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

        JPanel tablePanel = new JPanel(new BorderLayout(0, 10));
        tablePanel.setOpaque(false);

        JLabel tableTitle = new JLabel("ALL REGISTRATIONS");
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

        statusFilter.addActionListener(
            e -> applyFilters()
        );

        refreshButton.addActionListener(
            e -> loadRegistrations()
        );

        // LOAD DATA
        loadRegistrations();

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

    // ================= LOAD REGISTRATIONS =================

    private void loadRegistrations() {

        model.setRowCount(0);

        String query =
            "SELECT r.registration_id, s.name, s.email, " +
            "e.event_name, r.registration_date, r.status " +
            "FROM registrations r " +
            "JOIN students s ON r.student_id = s.student_id " +
            "JOIN events e ON r.event_id = e.event_id " +
            "ORDER BY r.registration_id";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                Object[] row = {
                    rs.getInt("registration_id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("event_name"),
                    rs.getDate("registration_date"),
                    rs.getString("status")
                };

                model.addRow(row);
            }

            totalRegistrationsLabel.setText(
                String.valueOf(model.getRowCount())
            );

            updateStatusFilter();
            applyFilters();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Unable to load registrations:\n" + e.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ================= STATUS FILTER =================

    private void updateStatusFilter() {

        String selected =
            (String) statusFilter.getSelectedItem();

        statusFilter.removeAllItems();
        statusFilter.addItem("All Statuses");

        for (int i = 0; i < model.getRowCount(); i++) {

            String status =
                String.valueOf(model.getValueAt(i, 5));

            boolean exists = false;

            for (int j = 1; j < statusFilter.getItemCount(); j++) {

                if (statusFilter.getItemAt(j)
                    .equalsIgnoreCase(status)) {

                    exists = true;
                    break;
                }
            }

            if (!exists) {
                statusFilter.addItem(status);
            }
        }

        if (selected != null) {

            statusFilter.setSelectedItem(selected);

            if (statusFilter.getSelectedIndex() == -1) {
                statusFilter.setSelectedIndex(0);
            }
        }
    }

    // ================= SEARCH AND FILTER =================

    private void applyFilters() {

        String search = searchField.getText().trim();

        String status =
            (String) statusFilter.getSelectedItem();

        RowFilter<DefaultTableModel, Integer> filter =
            new RowFilter<DefaultTableModel, Integer>() {

                @Override
                public boolean include(
                    Entry<? extends DefaultTableModel,
                    ? extends Integer> entry
                ) {

                    String studentName = entry.getStringValue(1);
                    String email = entry.getStringValue(2);
                    String eventName = entry.getStringValue(3);
                    String registrationStatus = entry.getStringValue(5);

                    boolean matchesSearch =
                        studentName.toLowerCase().contains(
                            search.toLowerCase()
                        ) ||
                        email.toLowerCase().contains(
                            search.toLowerCase()
                        ) ||
                        eventName.toLowerCase().contains(
                            search.toLowerCase()
                        );

                    boolean matchesStatus =
                        status == null ||
                        status.equals("All Statuses") ||
                        registrationStatus.equalsIgnoreCase(status);

                    return matchesSearch && matchesStatus;
                }
            };

        sorter.setRowFilter(filter);

        showingLabel.setText(
            "Showing " + table.getRowCount() +
            " of " + model.getRowCount() + " registrations"
        );
    }
}
