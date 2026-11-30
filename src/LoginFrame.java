
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;

public class LoginFrame extends JFrame {

    private final Color BG = new Color(10, 8, 13);
    private final Color PANEL = new Color(22, 16, 22);
    private final Color RED = new Color(205, 20, 55);
    private final Color LIGHT_RED = new Color(255, 65, 85);
    private final Color WHITE = new Color(250, 245, 247);
    private final Color MUTED = new Color(180, 170, 180);

    public LoginFrame() {

        setTitle("EVENTIFY - College Event Management");
        setSize(1320, 743);
        setMinimumSize(new Dimension(1000, 563));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        BackgroundPanel background = new BackgroundPanel();

        setContentPane(background);

        setVisible(true);
    }

    // BACKGROUND IMAGE PANEL
    private class BackgroundPanel extends JPanel {

        private BufferedImage image;

        private JButton adminButton;
        private JButton studentButton;
        private JButton registerButton;

        BackgroundPanel() {

            setLayout(null);

            // LOAD EVENTIFY IMAGE
            try {

                image = ImageIO.read(
                    new File("assets/eventify-login.png")
                );

            } catch (Exception e) {

                System.out.println(
                    "Unable to load EVENTIFY background image: "
                    + e.getMessage()
                );
            }

            // ADMIN LOGIN BUTTON
            adminButton = createInvisibleButton(
                "Admin Login",
                () -> adminLogin()
            );

            // STUDENT LOGIN BUTTON
            studentButton = createInvisibleButton(
                "Student Login",
                () -> studentLogin()
            );

            // STUDENT REGISTRATION BUTTON
            registerButton = createInvisibleButton(
                "Student Registration",
                () -> new StudentRegistrationFrame()
            );

            add(adminButton);
            add(studentButton);
            add(registerButton);
        }

        // CREATE TRANSPARENT BUTTON
        private JButton createInvisibleButton(
            String tooltip,
            Runnable action
        ) {

            JButton button = new JButton();

            button.setOpaque(false);
            button.setContentAreaFilled(false);
            button.setBorderPainted(false);
            button.setFocusPainted(false);

            button.setToolTipText(tooltip);

            button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
            );

            button.addActionListener(e -> action.run());

            return button;
        }

        // POSITION CLICKABLE AREAS
        @Override
        public void doLayout() {

            int w = getWidth();
            int h = getHeight();

            // ADMIN LOGIN
            adminButton.setBounds(
                (int)(w * 0.611),
                (int)(h * 0.296),
                (int)(w * 0.339),
                (int)(h * 0.144)
            );

            // STUDENT LOGIN
            studentButton.setBounds(
                (int)(w * 0.611),
                (int)(h * 0.463),
                (int)(w * 0.339),
                (int)(h * 0.144)
            );

            // STUDENT REGISTRATION
            registerButton.setBounds(
                (int)(w * 0.611),
                (int)(h * 0.629),
                (int)(w * 0.339),
                (int)(h * 0.144)
            );
        }

        // DISPLAY BACKGROUND IMAGE
        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            if (image != null) {

                g2.setRenderingHint(
                    RenderingHints.KEY_INTERPOLATION,
                    RenderingHints.VALUE_INTERPOLATION_BICUBIC
                );

                g2.drawImage(
                    image,
                    0,
                    0,
                    getWidth(),
                    getHeight(),
                    this
                );

            } else {

                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(25, 8, 17),
                    getWidth(), getHeight(), BG
                );

                g2.setPaint(gradient);

                g2.fillRect(
                    0,
                    0,
                    getWidth(),
                    getHeight()
                );
            }

            g2.dispose();
        }
    }

    // ADMIN LOGIN
    private void adminLogin() {

        JTextField usernameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();

        Object[] fields = {
            "Username:", usernameField,
            "Password:", passwordField
        };

        int result = JOptionPane.showConfirmDialog(
            this,
            fields,
            "Admin Login",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {

            String username =
                usernameField.getText().trim();

            String password =
                new String(passwordField.getPassword());

            AdminService admin = new AdminService();

            if (admin.login(username, password)) {

                JOptionPane.showMessageDialog(
                    this,
                    "Admin Login Successful!"
                );

                new AdminDashboardFrame();

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Invalid Username or Password!"
                );
            }
        }
    }

    // STUDENT LOGIN
    private void studentLogin() {

        JTextField emailField = new JTextField();
        JPasswordField passwordField = new JPasswordField();

        Object[] fields = {
            "Email:", emailField,
            "Password:", passwordField
        };

        int result = JOptionPane.showConfirmDialog(
            this,
            fields,
            "Student Login",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {

            String email =
                emailField.getText().trim();

            String password =
                new String(passwordField.getPassword());

            if (email.isEmpty() || password.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please enter Email and Password!"
                );

                return;
            }

            StudentService studentService =
                new StudentService();

            if (studentService.loginStudent(email, password)) {

                int studentId =
                    studentService.getStudentIdByEmail(email);

                if (studentId == -1) {

                    JOptionPane.showMessageDialog(
                        this,
                        "Student ID not found!"
                    );

                    return;
                }

                JOptionPane.showMessageDialog(
                    this,
                    "Student Login Successful!\nWelcome!"
                );

                // CREATE STUDENT DASHBOARD
                StudentDashboardFrame dashboard =
                    new StudentDashboardFrame(
                        studentId,
                        email
                    );

                // SHOW STUDENT DASHBOARD
                dashboard.setVisible(true);

                // CLOSE LOGIN WINDOW
                dispose();

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Invalid Email or Password!"
                );
            }
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {

        SwingUtilities.invokeLater(
            () -> new LoginFrame()
        );
    }
}
