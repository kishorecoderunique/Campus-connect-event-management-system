
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.LocalDate;

public class AddEventFrame extends JFrame {

    private final Color BG = new Color(9, 9, 12);
    private final Color SIDEBAR = new Color(15, 15, 19);
    private final Color PANEL = new Color(27, 27, 32);
    private final Color RED = new Color(181, 18, 38);
    private final Color BRIGHT_RED = new Color(235, 35, 55);
    private final Color WHITE = new Color(250, 250, 250);
    private final Color MUTED = new Color(170, 170, 180);

    private JTextField nameField;
    private JTextField categoryField;
    private JTextField dateField;
    private JTextField venueField;
    private JTextField seatsField;

    private final Runnable onSuccess;

    public AddEventFrame(Runnable onSuccess) {

        this.onSuccess = onSuccess;

        setTitle("EVENTIFY | Add New Event");
        setSize(850, 700);
        setMinimumSize(new Dimension(750, 650));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BG);

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(SIDEBAR);
        header.setBorder(new EmptyBorder(22, 30, 22, 30));

        JPanel headingPanel = new JPanel();
        headingPanel.setOpaque(false);
        headingPanel.setLayout(new BoxLayout(headingPanel, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Create New Event");
        title.setFont(new Font("Arial", Font.BOLD, 27));
        title.setForeground(WHITE);

        JLabel subtitle = new JLabel(
            "Add a new event to your college event management system."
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

        // MAIN CONTENT
        JPanel content = new JPanel(new GridBagLayout());
        content.setBackground(BG);
        content.setBorder(new EmptyBorder(25, 35, 25, 35));

        JPanel formCard = new JPanel(new GridBagLayout());
        formCard.setBackground(PANEL);
        formCard.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(85, 30, 42)),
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

        JLabel formTitle = new JLabel("EVENT INFORMATION");
        formTitle.setFont(new Font("Arial", Font.BOLD, 15));
        formTitle.setForeground(BRIGHT_RED);
        formCard.add(formTitle, gbc);

        gbc.gridy++;
        gbc.insets = new Insets(5, 0, 20, 0);

        JLabel formSubtitle = new JLabel(
            "Enter the details below to publish your college event."
        );
        formSubtitle.setFont(new Font("Arial", Font.PLAIN, 11));
        formSubtitle.setForeground(MUTED);
        formCard.add(formSubtitle, gbc);

        nameField = new JTextField();
        categoryField = new JTextField();
        dateField = new JTextField();
        venueField = new JTextField();
        seatsField = new JTextField();

        addField(formCard, gbc, "EVENT NAME", nameField);
        addField(formCard, gbc, "EVENT CATEGORY", categoryField);
        addField(formCard, gbc, "EVENT DATE (YYYY-MM-DD)", dateField);
        addField(formCard, gbc, "VENUE", venueField);
        addField(formCard, gbc, "MAXIMUM PARTICIPANTS", seatsField);

        gbc.gridy++;
        gbc.insets = new Insets(22, 0, 5, 0);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        buttonPanel.setOpaque(false);

        JButton clearButton = new JButton("CLEAR");
        styleButton(clearButton, PANEL, WHITE);

        JButton addButton = new JButton("ADD EVENT");
        styleButton(addButton, RED, WHITE);

        buttonPanel.add(clearButton);
        buttonPanel.add(addButton);

        formCard.add(buttonPanel, gbc);

        GridBagConstraints contentGbc = new GridBagConstraints();
        contentGbc.gridx = 0;
        contentGbc.gridy = 0;
        contentGbc.weightx = 1;
        contentGbc.fill = GridBagConstraints.HORIZONTAL;
        content.add(formCard, contentGbc);

        // FOOTER
        JLabel footer = new JLabel(
            "EVENTIFY  |  COLLEGE EVENT MANAGEMENT SYSTEM"
        );
        footer.setFont(new Font("Arial", Font.PLAIN, 10));
        footer.setForeground(MUTED);
        footer.setHorizontalAlignment(SwingConstants.CENTER);
        footer.setBorder(new EmptyBorder(12, 10, 18, 10));

        add(header, BorderLayout.NORTH);
        add(content, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);

        clearButton.addActionListener(e -> clearFields());
        addButton.addActionListener(e -> saveEvent());

        setVisible(true);
    }

    private void addField(
        JPanel panel,
        GridBagConstraints gbc,
        String labelText,
        JTextField field
    ) {

        gbc.gridy++;
        gbc.insets = new Insets(8, 0, 5, 0);

        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Arial", Font.BOLD, 11));
        label.setForeground(MUTED);

        panel.add(label, gbc);

        gbc.gridy++;
        gbc.insets = new Insets(0, 0, 8, 0);

        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setForeground(WHITE);
        field.setCaretColor(BRIGHT_RED);
        field.setBackground(new Color(18, 18, 23));
        field.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(75, 75, 85)),
                new EmptyBorder(11, 12, 11, 12)
            )
        );
        field.setPreferredSize(new Dimension(400, 43));

        panel.add(field, gbc);
    }

    private void styleButton(
        JButton button,
        Color background,
        Color foreground
    ) {

        button.setFont(new Font("Arial", Font.BOLD, 11));
        button.setForeground(foreground);
        button.setBackground(background);
        button.setFocusPainted(false);
        button.setBorder(
            new EmptyBorder(12, 22, 12, 22)
        );
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void clearFields() {
        nameField.setText("");
        categoryField.setText("");
        dateField.setText("");
        venueField.setText("");
        seatsField.setText("");
    }

    private void saveEvent() {

        String name = nameField.getText().trim();
        String category = categoryField.getText().trim();
        String date = dateField.getText().trim();
        String venue = venueField.getText().trim();
        String seatsText = seatsField.getText().trim();

        if (name.isEmpty() || category.isEmpty() ||
            date.isEmpty() || venue.isEmpty() || seatsText.isEmpty()) {

            showMessage("Please fill in all fields.", "Missing Information",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {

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

            Event event = new Event(
                name,
                category,
                date,
                venue,
                seats
            );

            EventService service = new EventService();
            service.addEvent(event);

            showMessage("Event added successfully!",
                "Success", JOptionPane.INFORMATION_MESSAGE);

            if (onSuccess != null) {
                onSuccess.run();
            }

            dispose();

        } catch (NumberFormatException e) {

            showMessage("Maximum participants must be a valid number.",
                "Invalid Input", JOptionPane.WARNING_MESSAGE);

        } catch (java.time.format.DateTimeParseException e) {

            showMessage("Enter the date in YYYY-MM-DD format.",
                "Invalid Date", JOptionPane.WARNING_MESSAGE);

        } catch (Exception e) {

            showMessage("Unable to add event.\n" + e.getMessage(),
                "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showMessage(
        String message,
        String title,
        int type
    ) {
        JOptionPane.showMessageDialog(this, message, title, type);
    }
}
