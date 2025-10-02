
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DonorDAO {
    private Connection con;

    public DonorDAO(Connection con) {
        this.con = con;
    }

    // Add a donor
    public boolean addDonor(Donor donor) throws SQLException {
        String query = "INSERT INTO Donors (name, email, phone, address) VALUES (?, ?, ?, ?)";
        PreparedStatement pst = con.prepareStatement(query);
        pst.setString(1, donor.getName());
        pst.setString(2, donor.getEmail());
        pst.setString(3, donor.getPhone());
        pst.setString(4, donor.getAddress());
        return pst.executeUpdate() > 0;
    }

    // Get all donors
    public List<Donor> getAllDonors() throws SQLException {
        List<Donor> donors = new ArrayList<>();
        String query = "SELECT * FROM Donors";
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery(query);

        while (rs.next()) {
            Donor donor = new Donor(
                rs.getInt("donor_id"),
                rs.getString("name"),
                rs.getString("email"),
                rs.getString("phone"),
                rs.getString("address")
            );
            donors.add(donor);
        }
        return donors;
    }
}
