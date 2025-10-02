import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class ManageDonationsPanel extends JPanel {
    private DonationDAO donationDAO;

    public ManageDonationsPanel(Connection con) {
        this.donationDAO = new DonationDAO(con);
        setLayout(new BorderLayout());

        // Input Panel for Adding Donations
        JPanel inputPanel = new JPanel(new GridLayout(5, 2));
        JTextField donorIdField = new JTextField();
        JTextField amountField = new JTextField();
        JTextField dateField = new JTextField();
        JTextField paymentModeField = new JTextField();
        JButton addDonationButton = new JButton("Add Donation");

        inputPanel.add(new JLabel("Donor ID:"));
        inputPanel.add(donorIdField);
        inputPanel.add(new JLabel("Amount:"));
        inputPanel.add(amountField);
        inputPanel.add(new JLabel("Date (YYYY-MM-DD):"));
        inputPanel.add(dateField);
        inputPanel.add(new JLabel("Payment Mode:"));
        inputPanel.add(paymentModeField);
        inputPanel.add(new JLabel(""));
        inputPanel.add(addDonationButton);

        add(inputPanel, BorderLayout.NORTH);
        inputPanel.setBackground(new Color(27 ,209,98));
        inputPanel.setOpaque(true);
        new JPanel().setBackground(new Color(27 ,209,98));
        new JPanel().setOpaque(true);
        // Table for Viewing Donations
        JTable donationTable = new JTable(new DonationTableModel(donationDAO));
        add(new JScrollPane(donationTable), BorderLayout.CENTER);

        // Add Donation Action
        addDonationButton.addActionListener(e -> {
            String date =  dateField.getText();
            String pay = paymentModeField.getText();
            if (!(date.isEmpty()) && !(pay.isEmpty())) {
                try {
                    Donation donation = new Donation(
                            0,Integer.parseInt(donorIdField.getText()),Double.parseDouble(amountField.getText()),date,pay
                    );
                    if (donationDAO.addDonation(donation)) {
                        JOptionPane.showMessageDialog(this, "Donation added successfully!");
                        donationTable.setModel(new DonationTableModel(donationDAO));
                        donorIdField.setText("");
                        amountField.setText("");
                        dateField.setText("");
                        paymentModeField.setText("");
                    } else {
                        JOptionPane.showMessageDialog(this, "Failed to add donation.");
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
                }
            }else{
                JOptionPane.showMessageDialog(this, "Empty Text Field(s).");
            }
        });
    }
}
