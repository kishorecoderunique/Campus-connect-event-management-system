
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.*;
import java.time.LocalDate;

public class UpdateEventFrame extends JFrame {

    private final Color BG = new Color(9, 9, 12);
    private final Color SIDEBAR = new Color(15, 15, 19);
    private final Color PANEL = new Color(27, 27, 32);
    private final Color RED = new Color(181, 18, 38);
    private final Color BRIGHT_RED = new Color(235, 35, 55);
    private final Color WHITE = new Color(250, 250, 250);
    private final Color MUTED = new Color(170, 170, 180);

    private JTextField idField;
    private JTextField nameField;
    private JTextField categoryField;
    private JTextField dateField;
    private JTextField venueField;
    private JTextField seatsField;

    private JButton loadButton;
    private JButton updateButton;
    private JButton resetButton;

    private boolean eventLoaded = false;

    public UpdateEventFrame() {

        setTitle("EVENTIFY | Update Event");
        setSize(850, 750);
        setMinimumSize(new Dimension(750, 680));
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

        JLabel title = new JLabel("Update Event");
        title.setFont(new Font("Arial", Font.BOLD, 27));
        title.setForeground(WHITE);

        JLabel subtitle = new JLabel(
            "Find an existing event and update its information."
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

        JPanel main = new JPanel(new GridBagLayout());
        main.setBackground(BG);
        main.setBorder(new EmptyBorder(25, 35, 25, 35));

        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(PANEL);
        card.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(85, 30, 42)
                ),
                new EmptyBorder(25, 30, 25, 30)
            )
        );

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(8, 0, 8, 0);

        JLabel sectionTitle = new JLabel("FIND EVENT");
        sectionTitle.setFont(new Font("Arial", Font.BOLD, 15));
        sectionTitle.setForeground(BRIGHT_RED);
        card.add(sectionTitle, gbc);

        gbc.gridy++;
        gbc.insets = new Insets(5, 0, 18, 0);

        JLabel sectionSubtitle = new JLabel(
            "Enter the Event ID to load its current information."
        );
        sectionSubtitle.setFont(new Font("Arial", Font.PLAIN, 11));
        sectionSubtitle.setForeground(MUTED);
        card.add(sectionSubtitle, gbc);

        // EVENT ID
        idField = new JTextField();
        addField(card, gbc, "EVENT ID", idField);

        gbc.gridy++;
        gbc.insets = new Insets(10, 0, 18, 0);

        loadButton = new JButton("LOAD EVENT DETAILS");
        styleButton(loadButton, RED);

        JPanel loadPanel = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 0, 0)
        );
        loadPanel.setOpaque(false);
        loadPanel.add(loadButton);

        card.add(loadPanel, gbc);

        // SECTION DIVIDER
        gbc.gridy++;
        gbc.insets = new Insets(10, 0, 15, 0);

        JSeparator separator = new JSeparator();
        separator.setForeground(new Color(75, 30, 42));
        card.add(separator, gbc);

        gbc.gridy++;
        gbc.insets = new Insets(5, 0, 12, 0);

        JLabel editTitle = new JLabel("EDIT EVENT INFORMATION");
        editTitle.setFont(new Font("Arial", Font.BOLD, 14));
        editTitle.setForeground(BRIGHT_RED);
        card.add(editTitle, gbc);

        // EVENT FIELDS
        nameField = new JTextField();
        categoryField = new JTextField();
        dateField = new JTextField();
        venueField = new JTextField();
        seatsField = new JTextField();

        addField(card, gbc, "EVENT NAME", nameField);
        addField(card, gbc, "EVENT CATEGORY", categoryField);
        addField(card, gbc, "EVENT DATE (YYYY-MM-DD)", dateField);
        addField(card, gbc, "VENUE", venueField);
        addField(card, gbc, "MAXIMUM PARTICIPANTS", seatsField);

        // BUTTONS
        gbc.gridy++;
        gbc.insets = new Insets(20, 0, 5, 0);

        JPanel buttonPanel = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 12, 0)
        );
        buttonPanel.setOpaque(false);

        resetButton = new JButton("RESET");
        styleButton(resetButton, new Color(65, 65, 75));

        updateButton = new JButton("SAVE CHANGES");
        styleButton(updateButton, RED);
        updateButton.setEnabled(false);

        buttonPanel.add(resetButton);
        buttonPanel.add(updateButton);

        card.add(buttonPanel, gbc);

        GridBagConstraints mainGbc = new GridBagConstraints();
        mainGbc.gridx = 0;
        mainGbc.gridy = 0;
        mainGbc.weightx = 1;
        mainGbc.fill = GridBagConstraints.HORIZONTAL;

        main.add(card, mainGbc);

        // ================= FOOTER =================

        JLabel footer = new JLabel(
            "EVENTIFY | COLLEGE EVENT MANAGEMENT SYSTEM"
        );
        footer.setFont(new Font("Arial", Font.PLAIN, 10));
        footer.setForeground(MUTED);
        footer.setHorizontalAlignment(SwingConstants.CENTER);
        footer.setBorder(new EmptyBorder(10, 10, 18, 10));

        add(header, BorderLayout.NORTH);
        add(main, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);

        // ================= ACTIONS =================

        loadButton.addActionListener(e -> loadEvent());

        updateButton.addActionListener(e -> updateEvent());

        resetButton.addActionListener(e -> resetFields());

        setVisible(true);
    }

    // ================= ADD FIELD =================

    private void addField(
        JPanel panel,
        GridBagConstraints gbc,
        String labelText,
        JTextField field
    ) {

        gbc.gridy++;
        gbc.insets = new Insets(7, 0, 5, 0);

        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Arial", Font.BOLD, 11));
        label.setForeground(MUTED);

        panel.add(label, gbc);

        gbc.gridy++;
        gbc.insets = new Insets(0, 0, 7, 0);

        field.setFont(new Font("Arial", Font.PLAIN, 13));
        field.setForeground(WHITE);
        field.setCaretColor(BRIGHT_RED);
        field.setBackground(new Color(18, 18, 23));

        field.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(75, 75, 85)
                ),
                new EmptyBorder(10, 12, 10, 12)
            )
        );

        field.setPreferredSize(new Dimension(400, 40));
        field.setEnabled(false);

        panel.add(field, gbc);
    }

    // ================= BUTTON STYLE =================

    private void styleButton(JButton button, Color color) {

        button.setFont(new Font("Arial", Font.BOLD, 11));
        button.setForeground(WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorder(
            new EmptyBorder(12, 20, 12, 20)
        );
        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );
    }

    // ================= LOAD EVENT =================

    private void loadEvent() {

        String idText = idField.getText().trim();

        if (idText.isEmpty()) {
            showMessage("Please enter an Event ID.",
                "Missing Event ID", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {

            int id = Integer.parseInt(idText);

            if (id <= 0) {
                showMessage("Enter a valid positive Event ID.",
                    "Invalid ID", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String query =
                "SELECT * FROM events WHERE event_id=?";

            try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(query)
            ) {

                ps.setInt(1, id);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        nameField.setText(rs.getString("event_name"));
                        categoryField.setText(rs.getString("category"));
                        dateField.setText(rs.getDate("event_date").toString());
                        venueField.setText(rs.getString("venue"));
                        seatsField.setText(
                            String.valueOf(rs.getInt("max_participants"))
                        );

                        setFieldsEnabled(true);
                        eventLoaded = true;
                        updateButton.setEnabled(true);

                        showMessage("Event details loaded successfully.",
                            "Event Found", JOptionPane.INFORMATION_MESSAGE);

                    } else {

                        eventLoaded = false;
                        updateButton.setEnabled(false);
                        setFieldsEnabled(false);

                        showMessage("Event ID not found.",
                            "Not Found", JOptionPane.WARNING_MESSAGE);
                    }
                }
            }

        } catch (NumberFormatException e) {

            showMessage("Event ID must be a valid number.",
                "Invalid Input", JOptionPane.WARNING_MESSAGE);

        } catch (SQLException e) {

            showMessage("Database Error: " + e.getMessage(),
                "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ================= ENABLE / DISABLE FIELDS =================

    private void setFieldsEnabled(boolean enabled) {

        nameField.setEnabled(enabled);
        categoryField.setEnabled(enabled);
        dateField.setEnabled(enabled);
        venueField.setEnabled(enabled);
        seatsField.setEnabled(enabled);
    }

    // ================= UPDATE EVENT =================

    private void updateEvent() {

        if (!eventLoaded) {
            showMessage("Please load an event first.",
                "Event Not Loaded", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {

            int id = Integer.parseInt(idField.getText().trim());

            String name = nameField.getText().trim();
            String category = categoryField.getText().trim();
            String date = dateField.getText().trim();
            String venue = venueField.getText().trim();
            String seatsText = seatsField.getText().trim();

            if (name.isEmpty() || category.isEmpty() ||
                date.isEmpty() || venue.isEmpty() || seatsText.isEmpty()) {

                showMessage("Please fill in all fields.",
                    "Missing Information", JOptionPane.WARNING_MESSAGE);
                return;
            }

            LocalDate eventDate = LocalDate.parse(date);

            if (eventDate.isBefore(LocalDate.now())) {
                showMessage("Please select today or a future date.",
                    "Invalid Date", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int seats = Integer.parseInt(seatsText);

            if (seats <= 0) {
                showMessage("Maximum participants must be greater than zero.",
                    "Invalid Participants", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String query =
                "UPDATE events SET event_name=?, category=?, " +
                "event_date=?, venue=?, max_participants=? " +
                "WHERE event_id=?";

            try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(query)
            ) {

                ps.setString(1, name);
                ps.setString(2, category);
                ps.setDate(3, Date.valueOf(eventDate));
                ps.setString(4, venue);
                ps.setInt(5, seats);
                ps.setInt(6, id);

                int rows = ps.executeUpdate();

                if (rows > 0) {

                    showMessage("Event updated successfully!",
                        "Success", JOptionPane.INFORMATION_MESSAGE);

                    dispose();

                } else {

                    showMessage("Event ID not found.",
                        "Not Found", JOptionPane.WARNING_MESSAGE);
                }
            }

        } catch (NumberFormatException e) {

            showMessage("Maximum participants must be a valid number.",
                "Invalid Input", JOptionPane.WARNING_MESSAGE);

        } catch (java.time.format.DateTimeParseException e) {

            showMessage("Enter the date in YYYY-MM-DD format.",
                "Invalid Date", JOptionPane.WARNING_MESSAGE);

        } catch (SQLException e) {

            showMessage("Database Error: " + e.getMessage(),
                "Database Error", JOptionPane.ERROR_MESSAGE);

        } catch (Exception e) {

            showMessage("Error: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ================= RESET =================

    private void resetFields() {

        idField.setText("");
        nameField.setText("");
        categoryField.setText("");
        dateField.setText("");
        venueField.setText("");
        seatsField.setText("");

        setFieldsEnabled(false);

        eventLoaded = false;
        updateButton.setEnabled(false);
    }

    // ================= MESSAGE =================

    private void showMessage(
        String message,
        String title,
        int type
    ) {
        JOptionPane.showMessageDialog(this, message, title, type);
    }
}
