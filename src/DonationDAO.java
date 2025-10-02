import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DonationDAO {
    private Connection con;

    public DonationDAO(Connection con) {
        this.con = con;
    }

    // Add a donation
    public boolean addDonation(Donation donation) throws SQLException {
        String query = "INSERT INTO Donations (donor_id, amount, date, mode_of_payment) VALUES (?, ?, ?, ?)";
        PreparedStatement pst = con.prepareStatement(query);
        pst.setInt(1, donation.getDonorId());
        pst.setDouble(2, donation.getAmount());
        pst.setString(3, donation.getDate());
        pst.setString(4, donation.getModeOfPayment());
        return pst.executeUpdate() > 0;
    }

    // Get all donations
    public List<Donation> getAllDonations() throws SQLException {
        List<Donation> donations = new ArrayList<>();
        String query = "SELECT * FROM Donations";
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery(query);

        while (rs.next()) {
            Donation donation = new Donation(
                rs.getInt("donation_id"),
                rs.getInt("donor_id"),
                rs.getDouble("amount"),
                rs.getString("date"),
                rs.getString("mode_of_payment")
            );
            donations.add(donation);
        }
        return donations;
    }
}