import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EventDAO {
    private Connection con;

    public EventDAO(Connection con) {
        this.con = con;
    }

    // Add an event
    public boolean addEvent(Event event) throws SQLException {
        String query = "INSERT INTO Events (name, description, date, location) VALUES (?, ?, ?, ?)";
        PreparedStatement pst = con.prepareStatement(query);
        pst.setString(1, event.getName());
        pst.setString(2, event.getDescription());
        pst.setString(3, event.getDate());
        pst.setString(4, event.getLocation());
        return pst.executeUpdate() > 0;
    }

    // Get all events
    public List<Event> getAllEvents() throws SQLException {
        List<Event> events = new ArrayList<>();
        String query = "SELECT * FROM Events";
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery(query);

        while (rs.next()) {
            Event event = new Event(
                rs.getInt("event_id"),
                rs.getString("name"),
                rs.getString("description"),
                rs.getString("date"),
                rs.getString("location")
            );
            events.add(event);
        }
        return events;
    }
}