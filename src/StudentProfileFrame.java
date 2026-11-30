
import javax.swing.*;

import java.awt.*;
import java.sql.*;

public class StudentProfileFrame extends JFrame {

    private int studentId;

    private final Color BG = new Color(9, 9, 12);
    private final Color PANEL = new Color(27, 27, 32);
    private final Color RED = new Color(181, 18, 38);
    private final Color BRIGHT_RED = new Color(235, 35, 55);
    private final Color WHITE = Color.WHITE;
    private final Color MUTED = new Color(170, 170, 180);

    private JTextField nameField;
    private JTextField departmentField;
    private JTextField emailField;

    private JLabel idLabel;

    public StudentProfileFrame(int studentId) {

        this.studentId = studentId;

        setTitle("EVENTIFY | My Profile");
        setSize(750, 650);
        setMinimumSize(new Dimension(650, 550));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(BG);

        // ================= HEADER =================

        JPanel header = new JPanel(new BorderLayout());

        header.setBackground(new Color(15, 15, 19));

        header.setBorder(
            BorderFactory.createEmptyBorder(
                22, 30, 22, 30
            )
        );

        JLabel title = new JLabel(
            "EVENTIFY  /  MY PROFILE"
        );

        title.setFont(
            new Font("Arial", Font.BOLD, 23)
        );

        title.setForeground(WHITE);

        JButton backButton = createButton(
            "Back",
            new Color(65, 25, 32)
        );

        backButton.addActionListener(e -> dispose());

        header.add(title, BorderLayout.WEST);
        header.add(backButton, BorderLayout.EAST);

        // ================= PROFILE CONTENT =================

        JPanel center = new JPanel(new GridBagLayout());
        center.setBackground(BG);

        JPanel profileCard = new JPanel();

        profileCard.setPreferredSize(
            new Dimension(510, 475)
        );

        profileCard.setBackground(PANEL);

        profileCard.setLayout(
            new BoxLayout(
                profileCard,
                BoxLayout.Y_AXIS
            )
        );

        profileCard.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(125, 25, 40), 2
                ),
                BorderFactory.createEmptyBorder(
                    25, 35, 25, 35
                )
            )
        );

        // PROFILE HEADING

        JLabel icon = new JLabel("✦");
        icon.setFont(new Font("Arial", Font.BOLD, 35));
        icon.setForeground(BRIGHT_RED);
        icon.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel heading = new JLabel(
            "STUDENT PROFILE"
        );

        heading.setFont(
            new Font("Arial", Font.BOLD, 25)
        );

        heading.setForeground(WHITE);

        heading.setAlignmentX(
            Component.CENTER_ALIGNMENT
        );

        JLabel subtitle = new JLabel(
            "Manage your personal information"
        );

        subtitle.setFont(
            new Font("Arial", Font.PLAIN, 12)
        );

        subtitle.setForeground(MUTED);

        subtitle.setAlignmentX(
            Component.CENTER_ALIGNMENT
        );

        profileCard.add(icon);
        profileCard.add(Box.createVerticalStrut(5));
        profileCard.add(heading);
        profileCard.add(Box.createVerticalStrut(5));
        profileCard.add(subtitle);

        profileCard.add(
            Box.createVerticalStrut(25)
        );

        // STUDENT ID

        idLabel = new JLabel(
            "Student ID: " + studentId
        );

        idLabel.setFont(
            new Font("Arial", Font.BOLD, 15)
        );

        idLabel.setForeground(BRIGHT_RED);

        idLabel.setAlignmentX(
            Component.LEFT_ALIGNMENT
        );

        profileCard.add(idLabel);

        profileCard.add(
            Box.createVerticalStrut(20)
        );

        // NAME FIELD

        nameField = createTextField();

        addField(
            profileCard,
            "FULL NAME",
            nameField
        );

        // DEPARTMENT FIELD

        departmentField = createTextField();

        addField(
            profileCard,
            "DEPARTMENT",
            departmentField
        );

        // EMAIL FIELD

        emailField = createTextField();

        addField(
            profileCard,
            "EMAIL ADDRESS",
            emailField
        );

        profileCard.add(
            Box.createVerticalStrut(20)
        );

        // BUTTONS

        JPanel buttonPanel = new JPanel(
            new GridLayout(1, 2, 15, 0)
        );

        buttonPanel.setOpaque(false);

        buttonPanel.setMaximumSize(
            new Dimension(440, 45)
        );

        JButton saveButton = createButton(
            "SAVE CHANGES",
            RED
        );

        JButton refreshButton = createButton(
            "REFRESH",
            new Color(55, 55, 65)
        );

        saveButton.addActionListener(
            e -> updateProfile()
        );

        refreshButton.addActionListener(
            e -> loadProfile()
        );

        buttonPanel.add(saveButton);
        buttonPanel.add(refreshButton);

        profileCard.add(buttonPanel);

        center.add(profileCard);

        main.add(header, BorderLayout.NORTH);
        main.add(center, BorderLayout.CENTER);

        add(main);

        loadProfile();

        setVisible(true);
    }

    // ================= TEXT FIELD =================

    private JTextField createTextField() {

        JTextField field = new JTextField();

        field.setFont(
            new Font("Arial", Font.PLAIN, 14)
        );

        field.setForeground(WHITE);

        field.setBackground(
            new Color(17, 17, 22)
        );

        field.setCaretColor(BRIGHT_RED);

        field.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(90, 35, 45)
                ),
                BorderFactory.createEmptyBorder(
                    10, 12, 10, 12
                )
            )
        );

        field.setMaximumSize(
            new Dimension(440, 42)
        );

        return field;
    }

    // ================= FIELD LABEL =================

    private void addField(
        JPanel panel,
        String labelText,
        JTextField field
    ) {

        JLabel label = new JLabel(labelText);

        label.setFont(
            new Font("Arial", Font.BOLD, 11)
        );

        label.setForeground(BRIGHT_RED);

        label.setAlignmentX(
            Component.LEFT_ALIGNMENT
        );

        field.setAlignmentX(
            Component.LEFT_ALIGNMENT
        );

        panel.add(label);

        panel.add(
            Box.createVerticalStrut(7)
        );

        panel.add(field);

        panel.add(
            Box.createVerticalStrut(15)
        );
    }

    // ================= BUTTON DESIGN =================

    private JButton createButton(
        String text,
        Color color
    ) {

        JButton button = new JButton(text);

        button.setFont(
            new Font("Arial", Font.BOLD, 12)
        );

        button.setForeground(WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);

        button.setBorder(
            BorderFactory.createEmptyBorder(
                12, 15, 12, 15
            )
        );

        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        button.addMouseListener(
            new java.awt.event.MouseAdapter() {

                public void mouseEntered(
                    java.awt.event.MouseEvent e
                ) {
                    button.setBackground(BRIGHT_RED);
                }

                public void mouseExited(
                    java.awt.event.MouseEvent e
                ) {
                    button.setBackground(color);
                }
            }
        );

        return button;
    }

    // ================= LOAD PROFILE =================

    private void loadProfile() {

        String sql =
            "SELECT student_id, name, department, email " +
            "FROM students WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                 con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    idLabel.setText(
                        "Student ID: " +
                        rs.getInt("student_id")
                    );

                    nameField.setText(
                        rs.getString("name")
                    );

                    departmentField.setText(
                        rs.getString("department")
                    );

                    emailField.setText(
                        rs.getString("email")
                    );

                } else {

                    JOptionPane.showMessageDialog(
                        this,
                        "Student profile not found!"
                    );
                }
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                this,
                "Error loading profile: " + e.getMessage()
            );
        }
    }

    // ================= UPDATE PROFILE =================

    private void updateProfile() {

        String name = nameField.getText().trim();

        String department =
            departmentField.getText().trim();

        String email =
            emailField.getText().trim();

        if (name.isEmpty() ||
            department.isEmpty() ||
            email.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Please fill in all fields!"
            );

            return;
        }

        if (!email.matches(
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
        )) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter a valid email address!"
            );

            return;
        }

        String sql =
            "UPDATE students SET name = ?, " +
            "department = ?, email = ? " +
            "WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                 con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, department);
            ps.setString(3, email);
            ps.setInt(4, studentId);

            int result = ps.executeUpdate();

            if (result > 0) {

                JOptionPane.showMessageDialog(
                    this,
                    "Profile updated successfully!"
                );

                loadProfile();

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Profile update failed!"
                );
            }

        } catch (SQLIntegrityConstraintViolationException e) {

            JOptionPane.showMessageDialog(
                this,
                "This email address is already used by another student!"
            );

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                this,
                "Database Error: " + e.getMessage()
            );
        }
    }
}
