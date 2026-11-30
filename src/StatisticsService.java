
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StatisticsService {

    // GET TOTAL EVENTS
    public int getTotalEvents() {

        int count = 0;

        String query = "SELECT COUNT(*) FROM events";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                count = rs.getInt(1);
            }

        } catch (SQLException e) {
            System.out.println("Error getting total events: " + e.getMessage());
        }

        return count;
    }

    // GET TOTAL STUDENTS
    public int getTotalStudents() {

        int count = 0;

        String query = "SELECT COUNT(*) FROM students";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                count = rs.getInt(1);
            }

        } catch (SQLException e) {
            System.out.println("Error getting total students: " + e.getMessage());
        }

        return count;
    }

    // GET TOTAL REGISTRATIONS
    public int getTotalRegistrations() {

        int count = 0;

        String query = "SELECT COUNT(*) FROM registrations";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                count = rs.getInt(1);
            }

        } catch (SQLException e) {
            System.out.println("Error getting total registrations: " + e.getMessage());
        }

        return count;
    }

    // DISPLAY ALL STATISTICS IN CONSOLE
    public void viewStatistics() {

        try (Connection con = DBConnection.getConnection()) {

            // TOTAL EVENTS
            String eventQuery = "SELECT COUNT(*) FROM events";

            try (PreparedStatement ps = con.prepareStatement(eventQuery);
                 ResultSet rs = ps.executeQuery()) {

                rs.next();

                System.out.println("\n===== EVENT STATISTICS =====");
                System.out.println("Total Events: " + rs.getInt(1));
            }

            // TOTAL STUDENTS
            String studentQuery = "SELECT COUNT(*) FROM students";

            try (PreparedStatement ps = con.prepareStatement(studentQuery);
                 ResultSet rs = ps.executeQuery()) {

                rs.next();
                System.out.println("Total Students: " + rs.getInt(1));
            }

            // TOTAL REGISTRATIONS
            String registrationQuery =
                "SELECT COUNT(*) FROM registrations";

            try (PreparedStatement ps = con.prepareStatement(registrationQuery);
                 ResultSet rs = ps.executeQuery()) {

                rs.next();
                System.out.println("Total Registrations: " + rs.getInt(1));
            }

            // EVENT SEAT AVAILABILITY
            String seatQuery =
                "SELECT e.event_name, e.max_participants, " +
                "COUNT(r.registration_id) AS registered " +
                "FROM events e " +
                "LEFT JOIN registrations r ON e.event_id = r.event_id " +
                "GROUP BY e.event_id, e.event_name, e.max_participants";

            System.out.println("\n===== EVENT SEAT DETAILS =====");

            try (PreparedStatement ps = con.prepareStatement(seatQuery);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    String eventName = rs.getString("event_name");
                    int totalSeats = rs.getInt("max_participants");
                    int registered = rs.getInt("registered");
                    int available = Math.max(0, totalSeats - registered);

                    System.out.println("\nEvent: " + eventName);
                    System.out.println("Total Seats: " + totalSeats);
                    System.out.println("Registered: " + registered);
                    System.out.println("Available Seats: " + available);
                }
            }

            // MOST POPULAR EVENT
            String popularQuery =
                "SELECT e.event_name, COUNT(r.registration_id) AS total " +
                "FROM events e " +
                "LEFT JOIN registrations r ON e.event_id = r.event_id " +
                "GROUP BY e.event_id, e.event_name " +
                "ORDER BY total DESC LIMIT 1";

            System.out.println("\n===== MOST POPULAR EVENT =====");

            try (PreparedStatement ps = con.prepareStatement(popularQuery);
                 ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    System.out.println("Event: " + rs.getString("event_name"));
                    System.out.println("Registrations: " + rs.getInt("total"));

                } else {
                    System.out.println("No events available!");
                }
            }

        } catch (SQLException e) {

            System.out.println("Unable to Display Statistics!");
            System.out.println(e.getMessage());
        }
    }
}
