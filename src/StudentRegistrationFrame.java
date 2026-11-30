
import javax.swing.*;
import java.awt.*;

public class StudentRegistrationFrame extends JFrame {

    public StudentRegistrationFrame() {

        setTitle("Student Registration");
        setSize(500, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(10, 1, 10, 10));
        panel.setBorder(
            BorderFactory.createEmptyBorder(30, 40, 30, 40)
        );
        panel.setBackground(new Color(255, 247, 238));

        JLabel title = new JLabel(
            "STUDENT REGISTRATION",
            JLabel.CENTER
        );
        title.setFont(new Font("Arial", Font.BOLD, 22));

        JTextField nameField = new JTextField();
        JTextField departmentField = new JTextField();
        JTextField emailField = new JTextField();
        JPasswordField passwordField = new JPasswordField();

        JButton registerButton = new JButton("Register");
        JButton clearButton = new JButton("Clear");

        registerButton.setBackground(new Color(220, 100, 20));
        registerButton.setForeground(Color.WHITE);

        panel.add(title);
        panel.add(new JLabel("Full Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Department:"));
        panel.add(departmentField);
        panel.add(new JLabel("Email:"));
        panel.add(emailField);
        panel.add(new JLabel("Password:"));
        panel.add(passwordField);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(255, 247, 238));
        buttonPanel.add(registerButton);
        buttonPanel.add(clearButton);

        add(panel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        registerButton.addActionListener(e -> {

            String name = nameField.getText().trim();
            String department = departmentField.getText().trim();
            String email = emailField.getText().trim();
            String password =
                new String(passwordField.getPassword());

            if (name.isEmpty() || department.isEmpty()
                    || email.isEmpty() || password.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please fill all fields!"
                );
                return;
            }

            Student student = new Student(
                name, department, email, password
            );

            StudentService service = new StudentService();

            if (service.registerStudent(student)) {

    JOptionPane.showMessageDialog(
        this,
        "Student Registered Successfully!"
    );

    dispose();

} else {

    JOptionPane.showMessageDialog(
        this,
        "Registration Failed! Check the email or database."
    );
}
        });

        clearButton.addActionListener(e -> {
            nameField.setText("");
            departmentField.setText("");
            emailField.setText("");
            passwordField.setText("");
        });

        setVisible(true);
    }
}
