
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.sql.*;

public class StatisticsFrame extends JFrame {

    private final Color BG = new Color(12, 12, 16);
    private final Color PANEL = new Color(25, 25, 32);
    private final Color CARD = new Color(32, 32, 40);
    private final Color RED = new Color(190, 20, 55);
    private final Color LIGHT_RED = new Color(235, 55, 85);
    private final Color TEXT = new Color(245, 245, 245);
    private final Color MUTED = new Color(165, 165, 175);
    private final Color BORDER = new Color(55, 55, 65);

    private JLabel eventValue;
    private JLabel studentValue;
    private JLabel registrationValue;
    private JLabel popularValue;

    private DefaultTableModel model;
    private JTable table;

    public StatisticsFrame() {

        setTitle("EVENTIFY - Statistics Dashboard");
        setSize(1100, 700);
        setMinimumSize(new Dimension(900, 600));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BG);

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(PANEL);
        header.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 2, 0, RED),
                BorderFactory.createEmptyBorder(18, 25, 18, 25)
            )
        );

        JLabel title = new JLabel("STATISTICS DASHBOARD");
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setForeground(TEXT);

        JLabel subtitle = new JLabel("EVENTIFY  |  Event Analytics & Reports");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitle.setForeground(MUTED);

        JPanel titlePanel = new JPanel(new GridLayout(2, 1, 0, 5));
        titlePanel.setOpaque(false);
        titlePanel.add(title);
        titlePanel.add(subtitle);

        JButton refreshButton = new JButton("REFRESH");
        styleButton(refreshButton);

        refreshButton.addActionListener(e -> loadStatistics());

        header.add(titlePanel, BorderLayout.WEST);
        header.add(refreshButton, BorderLayout.EAST);

        // MAIN PANEL
        JPanel main = new JPanel(new BorderLayout(18, 18));
        main.setBackground(BG);
        main.setBorder(BorderFactory.createEmptyBorder(22, 25, 22, 25));

        // STATISTICS CARDS
        JPanel cards = new JPanel(new GridLayout(1, 3, 18, 18));
        cards.setBackground(BG);

        cards.add(createCard("TOTAL EVENTS", "EVENTS", RED, 1));
        cards.add(createCard("TOTAL STUDENTS", "STUDENTS", new Color(210, 65, 85), 2));
        cards.add(createCard("TOTAL REGISTRATIONS", "REGISTRATIONS", new Color(230, 90, 65), 3));

        main.add(cards, BorderLayout.NORTH);

        // TABLE SECTION
        JPanel tablePanel = new JPanel(new BorderLayout(0, 12));
        tablePanel.setBackground(PANEL);
        tablePanel.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                BorderFactory.createEmptyBorder(18, 18, 18, 18)
            )
        );

        JLabel tableTitle = new JLabel("EVENT SEAT ANALYTICS");
        tableTitle.setFont(new Font("Arial", Font.BOLD, 17));
        tableTitle.setForeground(TEXT);

        JLabel tableSubtitle = new JLabel(
            "Track registrations and available seats for every event"
        );
        tableSubtitle.setFont(new Font("Arial", Font.PLAIN, 12));
        tableSubtitle.setForeground(MUTED);

        JPanel tableHeading = new JPanel(new GridLayout(2, 1, 0, 5));
        tableHeading.setOpaque(false);
        tableHeading.add(tableTitle);
        tableHeading.add(tableSubtitle);

        String[] columns = {
            "Event ID",
            "Event Name",
            "Total Seats",
            "Registered",
            "Available Seats"
        };

        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        styleTable();

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(BORDER));
        scrollPane.getViewport().setBackground(CARD);

        tablePanel.add(tableHeading, BorderLayout.NORTH);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        main.add(tablePanel, BorderLayout.CENTER);

        // MOST POPULAR EVENT PANEL
        JPanel popularPanel = new JPanel(new BorderLayout(15, 0));
        popularPanel.setBackground(CARD);
        popularPanel.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(RED, 1),
                BorderFactory.createEmptyBorder(15, 20, 15, 20)
            )
        );

        JLabel popularTitle = new JLabel("MOST POPULAR EVENT");
        popularTitle.setFont(new Font("Arial", Font.BOLD, 13));
        popularTitle.setForeground(MUTED);

        popularValue = new JLabel("Loading...");
        popularValue.setFont(new Font("Arial", Font.BOLD, 19));
        popularValue.setForeground(LIGHT_RED);

        JPanel popularText = new JPanel(new GridLayout(2, 1, 0, 7));
        popularText.setOpaque(false);
        popularText.add(popularTitle);
        popularText.add(popularValue);

        JLabel trophy = new JLabel("★");
        trophy.setFont(new Font("Arial", Font.BOLD, 35));
        trophy.setForeground(RED);

        popularPanel.add(popularText, BorderLayout.CENTER);
        popularPanel.add(trophy, BorderLayout.EAST);

        main.add(popularPanel, BorderLayout.SOUTH);

        add(header, BorderLayout.NORTH);
        add(main, BorderLayout.CENTER);

        loadStatistics();

        setVisible(true);
    }

    // CREATE STATISTICS CARD
    private JPanel createCard(
        String title,
        String description,
        Color accent,
        int type
    ) {

        JPanel card = new JPanel(new BorderLayout(0, 12));
        card.setBackground(CARD);

        card.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 4, 0, 0, accent),
                BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(BORDER),
                    BorderFactory.createEmptyBorder(18, 18, 18, 18)
                )
            )
        );

        JLabel name = new JLabel(title);
        name.setFont(new Font("Arial", Font.BOLD, 13));
        name.setForeground(MUTED);

        JLabel value = new JLabel("0");
        value.setFont(new Font("Arial", Font.BOLD, 35));
        value.setForeground(TEXT);

        JLabel info = new JLabel(description);
        info.setFont(new Font("Arial", Font.PLAIN, 11));
        info.setForeground(accent);

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);
        bottom.add(value, BorderLayout.CENTER);
        bottom.add(info, BorderLayout.SOUTH);

        card.add(name, BorderLayout.NORTH);
        card.add(bottom, BorderLayout.CENTER);

        if (type == 1) {
            eventValue = value;
        } else if (type == 2) {
            studentValue = value;
        } else {
            registrationValue = value;
        }

        return card;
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
                        BorderFactory.createEmptyBorder(0, 12, 0, 8)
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

    // BUTTON DESIGN
    private void styleButton(JButton button) {

        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setBackground(RED);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(
            BorderFactory.createEmptyBorder(12, 22, 12, 22)
        );
    }

    // LOAD STATISTICS FROM MYSQL
    private void loadStatistics() {

        model.setRowCount(0);

        eventValue.setText("...");
        studentValue.setText("...");
        registrationValue.setText("...");
        popularValue.setText("Loading...");

        String countQuery =
            "SELECT (SELECT COUNT(*) FROM events) AS total_events, " +
            "(SELECT COUNT(*) FROM students) AS total_students, " +
            "(SELECT COUNT(*) FROM registrations) AS total_registrations";

        String seatQuery =
            "SELECT e.event_id, e.event_name, e.max_participants, " +
            "COUNT(r.registration_id) AS registered " +
            "FROM events e " +
            "LEFT JOIN registrations r ON e.event_id = r.event_id " +
            "GROUP BY e.event_id, e.event_name, e.max_participants " +
            "ORDER BY e.event_id";

        String popularQuery =
            "SELECT e.event_name, COUNT(r.registration_id) AS total " +
            "FROM events e " +
            "LEFT JOIN registrations r ON e.event_id = r.event_id " +
            "GROUP BY e.event_id, e.event_name " +
            "ORDER BY total DESC, e.event_id ASC LIMIT 1";

        try (Connection con = DBConnection.getConnection()) {

            // TOTAL COUNTS
            try (
                PreparedStatement ps = con.prepareStatement(countQuery);
                ResultSet rs = ps.executeQuery()
            ) {

                if (rs.next()) {
                    eventValue.setText(
                        String.valueOf(rs.getInt("total_events"))
                    );

                    studentValue.setText(
                        String.valueOf(rs.getInt("total_students"))
                    );

                    registrationValue.setText(
                        String.valueOf(rs.getInt("total_registrations"))
                    );
                }
            }

            // EVENT SEAT DETAILS
            try (
                PreparedStatement ps = con.prepareStatement(seatQuery);
                ResultSet rs = ps.executeQuery()
            ) {

                while (rs.next()) {

                    int totalSeats = rs.getInt("max_participants");
                    int registered = rs.getInt("registered");

                    int available = Math.max(
                        0,
                        totalSeats - registered
                    );

                    Object[] row = {
                        rs.getInt("event_id"),
                        rs.getString("event_name"),
                        totalSeats,
                        registered,
                        available
                    };

                    model.addRow(row);
                }
            }

            // MOST POPULAR EVENT
            try (
                PreparedStatement ps = con.prepareStatement(popularQuery);
                ResultSet rs = ps.executeQuery()
            ) {

                if (rs.next()) {

                    popularValue.setText(
                        rs.getString("event_name") +
                        "  |  " +
                        rs.getInt("total") +
                        " Registrations"
                    );

                } else {
                    popularValue.setText("No events available");
                }
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                this,
                "Unable to load statistics:\n" + e.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE
            );

            popularValue.setText("Unable to load data");
        }
    }
}
