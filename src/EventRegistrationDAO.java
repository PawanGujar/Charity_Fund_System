import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EventRegistrationDAO {
    private Connection con;

    public EventRegistrationDAO(Connection con) {
        this.con = con;
    }

    // Register a donor for an event
    public boolean registerDonorForEvent(EventRegistration registration) throws SQLException {
        String query = "INSERT INTO Event_Registrations (event_id, donor_id, registration_date) VALUES (?, ?, ?)";
        PreparedStatement pst = con.prepareStatement(query);
        pst.setInt(1, registration.getEventId());
        pst.setInt(2, registration.getDonorId());
        pst.setString(3, registration.getRegistrationDate());
        return pst.executeUpdate() > 0;
    }

    // Get all registrations
    public List<EventRegistration> getAllRegistrations() throws SQLException {
        List<EventRegistration> registrations = new ArrayList<>();
        String query = "SELECT * FROM Event_Registrations";
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery(query);

        while (rs.next()) {
            EventRegistration registration = new EventRegistration(
                rs.getInt("registration_id"),
                rs.getInt("event_id"),
                rs.getInt("donor_id"),
                rs.getString("registration_date")
            );
            registrations.add(registration);
        }
        return registrations;
    }
}