

import javax.swing.table.AbstractTableModel;
import java.util.List;
import java.sql.*;

public class DonorTableModel extends AbstractTableModel {
    private String[] columns = {"ID", "Name", "Email", "Phone", "Address"};
    private List<Donor> donors;

    public DonorTableModel(String n) {
        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/charity_"+n+"", "root", "");
            DonorDAO donorDAO = new DonorDAO(con);
            donors = donorDAO.getAllDonors();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public int getRowCount() {
        return donors == null ? 0 : donors.size();
    }

    @Override
    public int getColumnCount() {
        return columns.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Donor donor = donors.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return donor.getDonorId();
            case 1:
                return donor.getName();
            case 2:
                return donor.getEmail();
            case 3:
                return donor.getPhone();
            case 4:
                return donor.getAddress();
            default:
                return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        return columns[column];
    }
}
