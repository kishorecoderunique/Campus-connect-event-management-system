
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.sql.*;

public class MyRegistrationsFrame extends JFrame {

    private final Color BG = new Color(12, 12, 16);
    private final Color PANEL = new Color(27, 27, 35);
    private final Color CARD = new Color(32, 32, 40);
    private final Color RED = new Color(190, 20, 55);
    private final Color TEXT = Color.WHITE;
    private final Color MUTED = new Color(170, 170, 180);
    private final Color BORDER = new Color(55, 55, 65);

    private int studentId;

    private DefaultTableModel model;
    private JTable table;
    private JLabel countValue;
    private JTextField searchField;
    private TableRowSorter<DefaultTableModel> sorter;

    public MyRegistrationsFrame(int studentId) {

        this.studentId = studentId;

        setTitle("EVENTIFY - My Registrations");
        setSize(1100, 650);
        setMinimumSize(new Dimension(850, 500));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        getContentPane().setBackground(BG);

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(PANEL);
        header.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 2, 0, RED),
            BorderFactory.createEmptyBorder(20, 25, 20, 25)
        ));

        JPanel heading = new JPanel(new GridLayout(2, 1, 0, 5));
        heading.setOpaque(false);

        JLabel title = new JLabel("MY REGISTRATIONS");
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setForeground(TEXT);

        JLabel subtitle = new JLabel(
            "View all the events you have registered for"
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(MUTED);

        heading.add(title);
        heading.add(subtitle);

        JButton refreshButton = createButton("REFRESH", RED);
        refreshButton.addActionListener(e -> {
            searchField.setText("");
            loadRegistrations();
        });

        header.add(heading, BorderLayout.WEST);
        header.add(refreshButton, BorderLayout.EAST);

        // MAIN PANEL
        JPanel main = new JPanel(new BorderLayout(18, 18));
        main.setBackground(BG);
        main.setBorder(BorderFactory.createEmptyBorder(22, 25, 22, 25));

        // REGISTRATION COUNT CARD
        JPanel countCard = new JPanel(new BorderLayout(15, 0));
        countCard.setBackground(CARD);
        countCard.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 4, 0, 0, RED),
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                BorderFactory.createEmptyBorder(17, 20, 17, 20)
            )
        ));

        JPanel countText = new JPanel(new GridLayout(2, 1, 0, 7));
        countText.setOpaque(false);

        JLabel countTitle = new JLabel("TOTAL REGISTRATIONS");
        countTitle.setFont(new Font("Arial", Font.BOLD, 13));
        countTitle.setForeground(MUTED);

        countValue = new JLabel("0");
        countValue.setFont(new Font("Arial", Font.BOLD, 32));
        countValue.setForeground(TEXT);

        countText.add(countTitle);
        countText.add(countValue);

        JLabel icon = new JLabel("MY EVENTS");
        icon.setFont(new Font("Arial", Font.BOLD, 15));
        icon.setForeground(RED);

        countCard.add(countText, BorderLayout.CENTER);
        countCard.add(icon, BorderLayout.EAST);

        main.add(countCard, BorderLayout.NORTH);

        // TABLE PANEL
        JPanel tablePanel = new JPanel(new BorderLayout(0, 15));
        tablePanel.setBackground(PANEL);
        tablePanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER),
            BorderFactory.createEmptyBorder(18, 18, 18, 18)
        ));

        // TABLE HEADING
        JLabel tableTitle = new JLabel("REGISTERED EVENTS");
        tableTitle.setFont(new Font("Arial", Font.BOLD, 17));
        tableTitle.setForeground(TEXT);

        // SEARCH FIELD
        searchField = new JTextField();
        searchField.setPreferredSize(new Dimension(240, 38));
        searchField.setFont(new Font("Arial", Font.PLAIN, 13));
        searchField.setForeground(TEXT);
        searchField.setBackground(CARD);
        searchField.setCaretColor(TEXT);
        searchField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));

        searchField.setToolTipText("Search by event name");

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        topPanel.add(tableTitle, BorderLayout.WEST);
        topPanel.add(searchField, BorderLayout.EAST);

        // TABLE
        String[] columns = {
            "Registration ID",
            "Event Name",
            "Category",
            "Event Date",
            "Venue",
            "Status"
        };

        model = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        styleTable();

        sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        searchField.getDocument().addDocumentListener(
            new javax.swing.event.DocumentListener() {

                public void insertUpdate(
                    javax.swing.event.DocumentEvent e
                ) {
                    filterTable();
                }

                public void removeUpdate(
                    javax.swing.event.DocumentEvent e
                ) {
                    filterTable();
                }

                public void changedUpdate(
                    javax.swing.event.DocumentEvent e
                ) {
                    filterTable();
                }
            }
        );

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(BORDER));
        scrollPane.getViewport().setBackground(CARD);

        tablePanel.add(topPanel, BorderLayout.NORTH);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        main.add(tablePanel, BorderLayout.CENTER);

        // FOOTER
        JLabel footer = new JLabel(
            "  EVENTIFY  |  Your registered college events"
        );
        footer.setFont(new Font("Arial", Font.PLAIN, 11));
        footer.setForeground(MUTED);
        footer.setBorder(BorderFactory.createEmptyBorder(5, 5, 0, 5));

        main.add(footer, BorderLayout.SOUTH);

        add(header, BorderLayout.NORTH);
        add(main, BorderLayout.CENTER);

        loadRegistrations();

        setVisible(true);
    }

    // BUTTON DESIGN
    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(
            BorderFactory.createEmptyBorder(12, 22, 12, 22)
        );

        return button;
    }

    // TABLE DESIGN
    private void styleTable() {

        table.setRowHeight(42);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setForeground(TEXT);
        table.setBackground(CARD);
        table.setGridColor(BORDER);
        table.setSelectionBackground(new Color(105, 20, 42));
        table.setSelectionForeground(Color.WHITE);
        table.setShowVerticalLines(false);
        table.setIntercellSpacing(new Dimension(0, 1));

        table.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 13)
        );

        table.getTableHeader().setBackground(RED);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setPreferredSize(
            new Dimension(0, 43)
        );

        table.getTableHeader().setReorderingAllowed(false);

        DefaultTableCellRenderer renderer =
            new DefaultTableCellRenderer() {

                @Override
                public Component getTableCellRendererComponent(
                    JTable table,
                    Object value,
                    boolean selected,
                    boolean focus,
                    int row,
                    int column
                ) {

                    Component c = super.getTableCellRendererComponent(
                        table, value, selected, focus, row, column
                    );

                    if (!selected) {
                        c.setBackground(
                            row % 2 == 0 ? CARD : PANEL
                        );

                        c.setForeground(TEXT);
                    }

                    setBorder(
                        BorderFactory.createEmptyBorder(0, 10, 0, 8)
                    );

                    return c;
                }
            };

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel()
                 .getColumn(i)
                 .setCellRenderer(renderer);
        }
    }

    // SEARCH FILTER
    private void filterTable() {

        String search = searchField.getText().trim();

        if (search.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(
                RowFilter.regexFilter(
                    "(?i)" + java.util.regex.Pattern.quote(search),
                    1
                )
            );
        }
    }

    // LOAD STUDENT REGISTRATIONS
    private void loadRegistrations() {

        model.setRowCount(0);

        String sql =
            "SELECT r.registration_id, e.event_name, e.category, " +
            "e.event_date, e.venue, r.status " +
            "FROM registrations r " +
            "JOIN events e ON r.event_id = e.event_id " +
            "WHERE r.student_id = ? " +
            "ORDER BY r.registration_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    model.addRow(new Object[] {
                        rs.getInt("registration_id"),
                        rs.getString("event_name"),
                        rs.getString("category"),
                        rs.getDate("event_date"),
                        rs.getString("venue"),
                        rs.getString("status")
                    });
                }
            }

            countValue.setText(
                String.valueOf(model.getRowCount())
            );

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                this,
                "Unable to load registrations:\n" + e.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
