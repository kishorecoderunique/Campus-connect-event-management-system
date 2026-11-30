
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentService {

    // Register Student
    
public boolean registerStudent(Student student) {

    String sql = "INSERT INTO students (name, department, email, password) VALUES (?, ?, ?, ?)";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, student.getName());
        ps.setString(2, student.getDepartment());
        ps.setString(3, student.getEmail());
        ps.setString(4, student.getPassword());

        int result = ps.executeUpdate();

        return result > 0;

    } catch (SQLException e) {

        System.out.println("Registration Error: " + e.getMessage());

        return false;
    }
}

    

    // View All Students
    public void viewStudents() {

        String sql = "SELECT student_id, name, department, email FROM students";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- REGISTERED STUDENTS ---");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Student ID: " + rs.getInt("student_id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Department: " + rs.getString("department"));
                System.out.println("Email: " + rs.getString("email"));

                System.out.println("-------------------------");
            }

            if (!found) {
                System.out.println("No students found!");
            }

        } catch (SQLException e) {

            System.out.println("Unable to View Students!");
            System.out.println(e.getMessage());
        }
    }
     
    
    // Student Login
    
public boolean loginStudent(String email, String password) {

    String sql = "SELECT * FROM students WHERE email = ? AND password = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, email);
        ps.setString(2, password);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            System.out.println("Login Successful!");
            System.out.println("Welcome, " + rs.getString("name"));

            return true;

        } else {

            System.out.println("Invalid Email or Password!");
            return false;
        }

    } catch (SQLException e) {

        System.out.println("Login Failed!");
        System.out.println(e.getMessage());

        return false;
    }
}
     
    // Get Student ID using Email
    public int getStudentIdByEmail(String email) {

        String sql = "SELECT student_id FROM students WHERE email = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("student_id");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return -1;
    }


}
