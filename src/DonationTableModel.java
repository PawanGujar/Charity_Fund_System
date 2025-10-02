import javax.swing.table.AbstractTableModel;
import java.util.List;

public class DonationTableModel extends AbstractTableModel {

    private String[] columnNames = {"Donation ID", "Donor ID", "Amount", "Date", "Payment Mode"};
    private List<Donation> donations;

    public DonationTableModel(DonationDAO donationDAO) {
        try {
            this.donations = donationDAO.getAllDonations();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public int getRowCount() {
        return donations != null ? donations.size() : 0;
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Donation donation = donations.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return donation.getDonationId();
            case 1:
                return donation.getDonorId();
            case 2:
                return donation.getAmount();
            case 3:
                return donation.getDate();
            case 4:
                return donation.getModeOfPayment();
            default:
                return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }
}
