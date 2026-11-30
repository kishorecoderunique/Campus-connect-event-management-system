
import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DeleteEventFrame extends JFrame {

    private final Color BG = new Color(12, 12, 16);
    private final Color PANEL = new Color(27, 27, 35);
    private final Color RED = new Color(190, 20, 55);
    private final Color TEXT = Color.WHITE;
    private final Color MUTED = new Color(170, 170, 180);

    private JTextField idField;

    public DeleteEventFrame() {

        setTitle("EVENTIFY - Cancel Event");
        setSize(550, 380);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        getContentPane().setBackground(BG);

        // HEADER
        JPanel header = new JPanel(new GridLayout(2, 1, 5, 5));
        header.setBackground(PANEL);

        header.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(
                    0, 0, 2, 0, RED
                ),
                BorderFactory.createEmptyBorder(
                    25, 25, 20, 25
                )
            )
        );

        JLabel title = new JLabel("CANCEL EVENT");
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(TEXT);

        JLabel subtitle = new JLabel(
            "Cancel an event from the EVENTIFY system"
        );

        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(MUTED);

        header.add(title);
        header.add(subtitle);

        // MAIN PANEL
        JPanel main = new JPanel();

        main.setLayout(
            new BoxLayout(main, BoxLayout.Y_AXIS)
        );

        main.setBackground(BG);

        main.setBorder(
            BorderFactory.createEmptyBorder(
                30, 35, 25, 35
            )
        );

        JLabel idLabel = new JLabel("ENTER EVENT ID");

        idLabel.setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        idLabel.setForeground(TEXT);
        idLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        idField = new JTextField();

        idField.setFont(
            new Font("Arial", Font.PLAIN, 16)
        );

        idField.setForeground(TEXT);
        idField.setBackground(PANEL);
        idField.setCaretColor(TEXT);

        idField.setPreferredSize(
            new Dimension(450, 48)
        );

        idField.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 48)
        );

        idField.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(RED, 1),
                BorderFactory.createEmptyBorder(
                    10, 12, 10, 12
                )
            )
        );

        JLabel warning = new JLabel(
            "Cancelled events will not appear in active event lists."
        );

        warning.setFont(
            new Font("Arial", Font.PLAIN, 12)
        );

        warning.setForeground(
            new Color(235, 85, 100)
        );

        warning.setAlignmentX(Component.LEFT_ALIGNMENT);

        // CANCEL EVENT BUTTON
        JButton cancelButton = new JButton("CANCEL EVENT");

        cancelButton.setFont(
            new Font("Arial", Font.BOLD, 15)
        );

        cancelButton.setBackground(RED);
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setFocusPainted(false);

        cancelButton.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        cancelButton.setBorder(
            BorderFactory.createEmptyBorder(
                14, 30, 14, 30
            )
        );

        cancelButton.addActionListener(
            e -> cancelEvent()
        );

        // CLOSE BUTTON
        JButton closeButton = new JButton("CLOSE");

        closeButton.setFont(
            new Font("Arial", Font.BOLD, 13)
        );

        closeButton.setBackground(
            new Color(65, 65, 75)
        );

        closeButton.setForeground(Color.WHITE);
        closeButton.setFocusPainted(false);

        closeButton.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        closeButton.setBorder(
            BorderFactory.createEmptyBorder(
                14, 30, 14, 30
            )
        );

        closeButton.addActionListener(
            e -> dispose()
        );

        JPanel buttons = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 15, 0)
        );

        buttons.setBackground(BG);

        buttons.add(cancelButton);
        buttons.add(closeButton);

        main.add(idLabel);
        main.add(Box.createVerticalStrut(12));
        main.add(idField);
        main.add(Box.createVerticalStrut(12));
        main.add(warning);
        main.add(Box.createVerticalStrut(30));
        main.add(buttons);

        add(header, BorderLayout.NORTH);
        add(main, BorderLayout.CENTER);

        setVisible(true);
    }

    // CANCEL EVENT
    private void cancelEvent() {

        try {

            String input = idField.getText().trim();

            if (input.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please enter Event ID!"
                );

                return;
            }

            int eventId = Integer.parseInt(input);

            if (eventId <= 0) {

                JOptionPane.showMessageDialog(
                    this,
                    "Enter a valid Event ID!"
                );

                return;
            }

            int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to cancel Event ID "
                    + eventId + "?\n\n"
                    + "Existing student registrations will be preserved.",
                "Confirm Event Cancellation",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
            );

            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }

            String query =
                "UPDATE events SET status = 'Cancelled' " +
                "WHERE event_id = ? AND status = 'Active'";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(query)) {

                ps.setInt(1, eventId);

                int rows = ps.executeUpdate();

                if (rows > 0) {

                    JOptionPane.showMessageDialog(
                        this,
                        "Event cancelled successfully!\n\n"
                        + "Student registrations are preserved."
                    );

                    dispose();

                } else {

                    String checkQuery =
                        "SELECT status FROM events WHERE event_id = ?";

                    try (PreparedStatement checkPs =
                             con.prepareStatement(checkQuery)) {

                        checkPs.setInt(1, eventId);

                        try (ResultSet rs = checkPs.executeQuery()) {

                            if (rs.next()) {

                                JOptionPane.showMessageDialog(
                                    this,
                                    "This event is already cancelled!"
                                );

                            } else {

                                JOptionPane.showMessageDialog(
                                    this,
                                    "Event ID not found!"
                                );
                            }
                        }
                    }
                }
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this,
                "Event ID must be a number!"
            );

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                this,
                "Unable to cancel event.\n"
                + e.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Error: " + e.getMessage()
            );
        }
    }
}
