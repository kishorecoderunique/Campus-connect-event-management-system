
import java.sql.*;
import java.time.LocalDate;

public class RegistrationService {

    // ==========================================
    // REGISTER STUDENT FOR EVENT
    // ==========================================

    public void registerForEvent(int studentId, int eventId) {

        String eventSql =
            "SELECT event_date, max_participants " +
            "FROM events WHERE event_id = ? FOR UPDATE";

        String duplicateSql =
            "SELECT registration_id FROM registrations " +
            "WHERE student_id = ? AND event_id = ?";

        String countSql =
            "SELECT COUNT(*) FROM registrations WHERE event_id = ?";

        String insertSql =
            "INSERT INTO registrations " +
            "(student_id, event_id, registration_date, status) " +
            "VALUES (?, ?, CURDATE(), 'Registered')";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {

                // STEP 1: Check whether event exists
                Date eventDate;
                int maxParticipants;

                try (PreparedStatement ps =
                        con.prepareStatement(eventSql)) {

                    ps.setInt(1, eventId);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (!rs.next()) {

                            System.out.println(
                                "Registration Failed: Event not found!"
                            );

                            con.rollback();
                            return;
                        }

                        eventDate = rs.getDate("event_date");
                        maxParticipants =
                            rs.getInt("max_participants");
                    }
                }

                // STEP 2: Check whether event date has passed
                LocalDate today = LocalDate.now();

                if (eventDate == null ||
                    eventDate.toLocalDate().isBefore(today)) {

                    System.out.println(
                        "Registration Failed: This event has already passed!"
                    );

                    con.rollback();
                    return;
                }

                // STEP 3: Check duplicate registration
                try (PreparedStatement ps =
                        con.prepareStatement(duplicateSql)) {

                    ps.setInt(1, studentId);
                    ps.setInt(2, eventId);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (rs.next()) {

                            System.out.println(
                                "Registration Failed: " +
                                "You have already registered for this event!"
                            );

                            con.rollback();
                            return;
                        }
                    }
                }

                // STEP 4: Count registered students
                int registeredStudents = 0;

                try (PreparedStatement ps =
                        con.prepareStatement(countSql)) {

                    ps.setInt(1, eventId);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (rs.next()) {
                            registeredStudents = rs.getInt(1);
                        }
                    }
                }

                // STEP 5: Check available seats
                if (registeredStudents >= maxParticipants) {

                    System.out.println(
                        "Registration Failed: Event is fully booked!"
                    );

                    con.rollback();
                    return;
                }

                // STEP 6: Insert registration
                try (PreparedStatement ps =
                        con.prepareStatement(insertSql)) {

                    ps.setInt(1, studentId);
                    ps.setInt(2, eventId);

                    int result = ps.executeUpdate();

                    if (result > 0) {

                        con.commit();

                        System.out.println(
                            "Registration Successful!"
                        );

                        System.out.println(
                            "Student ID: " + studentId
                        );

                        System.out.println(
                            "Event ID: " + eventId
                        );

                    } else {

                        con.rollback();

                        System.out.println(
                            "Registration Failed!"
                        );
                    }
                }

            } catch (SQLException e) {

                con.rollback();

                System.out.println(
                    "Registration Error: " + e.getMessage()
                );

            } finally {

                con.setAutoCommit(true);
            }

        } catch (SQLException e) {

            System.out.println(
                "Database Error: " + e.getMessage()
            );
        }
    }

    // ==========================================
    // VIEW STUDENT'S REGISTERED EVENTS
    // ==========================================

    public void viewRegisteredEvents(int studentId) {

        String sql =
            "SELECT r.registration_id, e.event_id, " +
            "e.event_name, e.category, e.event_date, " +
            "e.venue, r.registration_date, r.status " +
            "FROM registrations r " +
            "JOIN events e ON r.event_id = e.event_id " +
            "WHERE r.student_id = ? " +
            "ORDER BY r.registration_date DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            try (ResultSet rs = ps.executeQuery()) {

                System.out.println("\n===== MY REGISTRATIONS =====");

                boolean found = false;

                while (rs.next()) {

                    found = true;

                    System.out.println(
                        "Registration ID: " +
                        rs.getInt("registration_id")
                    );

                    System.out.println(
                        "Event ID: " +
                        rs.getInt("event_id")
                    );

                    System.out.println(
                        "Event Name: " +
                        rs.getString("event_name")
                    );

                    System.out.println(
                        "Category: " +
                        rs.getString("category")
                    );

                    System.out.println(
                        "Event Date: " +
                        rs.getDate("event_date")
                    );

                    System.out.println(
                        "Venue: " +
                        rs.getString("venue")
                    );

                    System.out.println(
                        "Registration Date: " +
                        rs.getDate("registration_date")
                    );

                    System.out.println(
                        "Status: " +
                        rs.getString("status")
                    );

                    System.out.println("--------------------------");
                }

                if (!found) {
                    System.out.println(
                        "No registrations found!"
                    );
                }
            }

        } catch (SQLException e) {

            System.out.println(
                "Error Viewing Registrations: " + e.getMessage()
            );
        }
    }

    // ==========================================
    // VIEW ALL REGISTRATIONS - ADMIN
    // ==========================================

    public void viewAllRegistrations() {

        String sql =
            "SELECT r.registration_id, s.name, s.email, " +
            "e.event_name, r.registration_date, r.status " +
            "FROM registrations r " +
            "JOIN students s ON r.student_id = s.student_id " +
            "JOIN events e ON r.event_id = e.event_id " +
            "ORDER BY r.registration_date DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n===== ALL REGISTRATIONS =====");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println(
                    "Registration ID: " +
                    rs.getInt("registration_id")
                );

                System.out.println(
                    "Student Name: " +
                    rs.getString("name")
                );

                System.out.println(
                    "Email: " +
                    rs.getString("email")
                );

                System.out.println(
                    "Event Name: " +
                    rs.getString("event_name")
                );

                System.out.println(
                    "Registration Date: " +
                    rs.getDate("registration_date")
                );

                System.out.println(
                    "Status: " +
                    rs.getString("status")
                );

                System.out.println("--------------------------");
            }

            if (!found) {
                System.out.println(
                    "No registrations available!"
                );
            }

        } catch (SQLException e) {

            System.out.println(
                "Error Viewing All Registrations: " +
                e.getMessage()
            );
        }
    }
}
