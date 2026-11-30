
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class EventService {

    // 1. ADD EVENT
    public void addEvent(Event event) {

        String sql = "INSERT INTO events " +
                "(event_name, category, event_date, venue, max_participants) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, event.eventName);
            ps.setString(2, event.category);
            ps.setString(3, event.eventDate);
            ps.setString(4, event.venue);
            ps.setInt(5, event.maxParticipants);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Event Added Successfully!");
            }

        } catch (Exception e) {
            System.out.println("Error while adding event!");
            e.printStackTrace();
        }
    }

    // 2. VIEW EVENTS
    public void viewEvents() {

        String sql = "SELECT * FROM events";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {

            System.out.println("\n--- ALL COLLEGE EVENTS ---");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Event ID: " + rs.getInt("event_id"));
                System.out.println("Event Name: " + rs.getString("event_name"));
                System.out.println("Category: " + rs.getString("category"));
                System.out.println("Date: " + rs.getDate("event_date"));
                System.out.println("Venue: " + rs.getString("venue"));
                System.out.println("Seats: " + rs.getInt("max_participants"));

                System.out.println("-------------------------");
            }

            if (!found) {
                System.out.println("No events found!");
            }

        } catch (Exception e) {
            System.out.println("Error while displaying events!");
            e.printStackTrace();
        }
    }

    // 3. UPDATE EVENT
    public void updateEvent(int eventId, String eventName,
                            String category, String eventDate,
                            String venue, int maxParticipants) {

        String sql = "UPDATE events SET event_name = ?, category = ?, " +
                     "event_date = ?, venue = ?, max_participants = ? " +
                     "WHERE event_id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, eventName);
            ps.setString(2, category);
            ps.setString(3, eventDate);
            ps.setString(4, venue);
            ps.setInt(5, maxParticipants);
            ps.setInt(6, eventId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Event Updated Successfully!");
            } else {
                System.out.println("Event ID Not Found!");
            }

        } catch (Exception e) {
            System.out.println("Error while updating event!");
            e.printStackTrace();
        }
    }


    // 4. DELETE EVENT
    public void deleteEvent(int eventId) {

        String sql = "DELETE FROM events WHERE event_id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, eventId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Event Deleted Successfully!");
            } else {
                System.out.println("Event ID Not Found!");
            }

        } catch (Exception e) {

            System.out.println("Error while deleting event!");
            e.printStackTrace();

        }
    }
}
