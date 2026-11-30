
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AdminService {

    public boolean login(String username, String password) {

        String sql =
            "SELECT admin_id FROM admins " +
            "WHERE username = ? " +
            "AND password_hash = SHA2(?, 256)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    System.out.println(
                        "\nAdmin Login Successful!"
                    );

                    System.out.println(
                        "Welcome, " + username
                    );

                    return true;
                }
            }

        } catch (Exception e) {

            System.out.println(
                "Admin Login Error: " + e.getMessage()
            );
        }

        System.out.println(
            "\nInvalid Admin Username or Password!"
        );

        return false;
    }
}
