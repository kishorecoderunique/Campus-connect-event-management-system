
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import javax.swing.RowFilter;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


public class EventTableFrame extends JFrame {

    // BLACK AND CRIMSON THEME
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
    private JComboBox<String> categoryFilter;

    private JLabel totalEventsLabel;
    private JLabel showingLabel;

    public EventTableFrame() {

        setTitle("EVENTIFY | View Events");
        setSize(1150, 700);
        setMinimumSize(new Dimension(950, 600));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BG);

        // ================= HEADER =================

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(SIDEBAR);
        header.setBorder(
            BorderFactory.createEmptyBorder(22, 30, 22, 30)
        );

        JPanel headingPanel = new JPanel();
        headingPanel.setOpaque(false);
        headingPanel.setLayout(
            new BoxLayout(headingPanel, BoxLayout.Y_AXIS)
        );

        JLabel title = new JLabel("Event Management");
        title.setFont(new Font("Arial", Font.BOLD, 27));
        title.setForeground(WHITE);

        JLabel subtitle = new JLabel(
            "View and manage all college events."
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

        // ================= MAIN CONTENT =================

        JPanel main = new JPanel(new BorderLayout(15, 20));
        main.setBackground(BG);
        main.setBorder(
            BorderFactory.createEmptyBorder(25, 30, 25, 30)
        );

        // ================= STATISTICS CARD =================

        JPanel statsCard = new JPanel(new BorderLayout());
        statsCard.setBackground(PANEL);
        statsCard.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(
                    1, 3, 1, 1, RED
                ),
                BorderFactory.createEmptyBorder(15, 20, 15, 20)
            )
        );

        JLabel statsTitle = new JLabel("TOTAL EVENTS");
        statsTitle.setFont(new Font("Arial", Font.BOLD, 11));
        statsTitle.setForeground(MUTED);

        totalEventsLabel = new JLabel("0");
        totalEventsLabel.setFont(
            new Font("Arial", Font.BOLD, 30)
        );
        totalEventsLabel.setForeground(BRIGHT_RED);

        JPanel statsText = new JPanel();
        statsText.setOpaque(false);
        statsText.setLayout(
            new BoxLayout(statsText, BoxLayout.Y_AXIS)
        );

        statsText.add(statsTitle);
        statsText.add(Box.createVerticalStrut(5));
        statsText.add(totalEventsLabel);

        statsCard.add(statsText, BorderLayout.WEST);
        statsCard.setPreferredSize(new Dimension(200, 90));

        // ================= SEARCH AND FILTER =================

        JPanel filterPanel = new JPanel(new BorderLayout(12, 10));
        filterPanel.setOpaque(false);

        JPanel searchPanel = new JPanel(new BorderLayout(8, 5));
        searchPanel.setOpaque(false);

        JLabel searchLabel = new JLabel("SEARCH EVENTS");
        searchLabel.setFont(new Font("Arial", Font.BOLD, 11));
        searchLabel.setForeground(MUTED);

        searchField = new JTextField();
        styleInput(searchField);
        searchField.setToolTipText("Search by event name or venue");

        searchPanel.add(searchLabel, BorderLayout.NORTH);
        searchPanel.add(searchField, BorderLayout.CENTER);

        JPanel categoryPanel = new JPanel(new BorderLayout(8, 5));
        categoryPanel.setOpaque(false);

        JLabel categoryLabel = new JLabel("FILTER BY CATEGORY");
        categoryLabel.setFont(new Font("Arial", Font.BOLD, 11));
        categoryLabel.setForeground(MUTED);

        categoryFilter = new JComboBox<>();
        categoryFilter.setFont(new Font("Arial", Font.PLAIN, 13));
        categoryFilter.setForeground(WHITE);
        categoryFilter.setBackground(PANEL);
        categoryFilter.setFocusable(false);

        categoryPanel.add(categoryLabel, BorderLayout.NORTH);
        categoryPanel.add(categoryFilter, BorderLayout.CENTER);

        JPanel filters = new JPanel(new GridLayout(1, 2, 15, 0));
        filters.setOpaque(false);
        filters.add(searchPanel);
        filters.add(categoryPanel);

        // ================= TABLE =================

        String[] columns = {
            "Event ID",
            "Event Name",
            "Category",
            "Event Date",
            "Venue",
            "Max Participants"
        };

        model = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);

        table.setRowHeight(42);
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

        showingLabel = new JLabel("Showing 0 events");
        showingLabel.setFont(
            new Font("Arial", Font.PLAIN, 11)
        );
        showingLabel.setForeground(MUTED);

        JButton refreshButton = new JButton("REFRESH");
        styleButton(refreshButton);

        tableFooter.add(showingLabel, BorderLayout.WEST);
        tableFooter.add(refreshButton, BorderLayout.EAST);

        // ================= CONTENT LAYOUT =================

        JPanel topContent = new JPanel();
        topContent.setOpaque(false);
        topContent.setLayout(
            new BoxLayout(topContent, BoxLayout.Y_AXIS)
        );

        statsCard.setAlignmentX(Component.LEFT_ALIGNMENT);
        filters.setAlignmentX(Component.LEFT_ALIGNMENT);

        topContent.add(statsCard);
        topContent.add(Box.createVerticalStrut(22));
        topContent.add(filters);

        JPanel tablePanel = new JPanel(new BorderLayout(0, 10));
        tablePanel.setOpaque(false);

        JLabel tableTitle = new JLabel("ALL EVENTS");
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

        // ================= ACTIONS =================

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

        categoryFilter.addActionListener(
            e -> applyFilters()
        );

        refreshButton.addActionListener(e -> loadEvents());

        // LOAD DATABASE EVENTS
        loadEvents();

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
                BorderFactory.createEmptyBorder(
                    10, 12, 10, 12
                )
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
            BorderFactory.createEmptyBorder(
                12, 22, 12, 22
            )
        );

        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );
    }

    // ================= LOAD EVENTS =================

    private void loadEvents() {

        model.setRowCount(0);

        String query =
            "SELECT * FROM events ORDER BY event_id";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                Object[] row = {
                    rs.getInt("event_id"),
                    rs.getString("event_name"),
                    rs.getString("category"),
                    rs.getDate("event_date"),
                    rs.getString("venue"),
                    rs.getInt("max_participants")
                };

                model.addRow(row);
            }

            updateCategoryFilter();

            totalEventsLabel.setText(
                String.valueOf(model.getRowCount())
            );

            applyFilters();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Unable to load events:\n" + e.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ================= CATEGORY FILTER =================

    private void updateCategoryFilter() {

        String selected = (String) categoryFilter.getSelectedItem();

        categoryFilter.removeAllItems();
        categoryFilter.addItem("All Categories");

        for (int i = 0; i < model.getRowCount(); i++) {

            String category = model.getValueAt(i, 2).toString();

            boolean exists = false;

            for (int j = 1; j < categoryFilter.getItemCount(); j++) {

                if (categoryFilter.getItemAt(j).equalsIgnoreCase(category)) {
                    exists = true;
                    break;
                }
            }

            if (!exists) {
                categoryFilter.addItem(category);
            }
        }

        if (selected != null) {
            categoryFilter.setSelectedItem(selected);

            if (categoryFilter.getSelectedIndex() == -1) {
                categoryFilter.setSelectedIndex(0);
            }
        }
    }

    // ================= SEARCH AND FILTER =================

    private void applyFilters() {

        String search = searchField.getText().trim();
        String category = (String) categoryFilter.getSelectedItem();

        RowFilter<DefaultTableModel, Integer> filter =
            new RowFilter<DefaultTableModel, Integer>() {

                @Override
                public boolean include(
                    Entry<? extends DefaultTableModel,
                    ? extends Integer> entry
                ) {

                    String name = entry.getStringValue(1);
                    String venue = entry.getStringValue(4);
                    String eventCategory = entry.getStringValue(2);

                    boolean matchesSearch =
                        name.toLowerCase().contains(search.toLowerCase()) ||
                        venue.toLowerCase().contains(search.toLowerCase());

                    boolean matchesCategory =
                        category == null ||
                        category.equals("All Categories") ||
                        eventCategory.equalsIgnoreCase(category);

                    return matchesSearch && matchesCategory;
                }
            };

        sorter.setRowFilter(filter);

        showingLabel.setText(
            "Showing " + table.getRowCount() +
            " of " + model.getRowCount() + " events"
        );
    }
}
