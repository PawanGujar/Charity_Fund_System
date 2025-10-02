
import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class ManageDonorsPanel extends JPanel {
    private DonorDAO donorDAO;

    public ManageDonorsPanel(Connection con,String n) {
        this.donorDAO = new DonorDAO(con);
        setLayout(new BorderLayout());

        // Input Panel for Adding Donors
        JPanel inputPanel = new JPanel(new GridLayout(5, 2));
        JTextField nameField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField phoneField = new JTextField();
        JTextField addressField = new JTextField();
        JButton addDonorButton = new JButton("Add Donor");

        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Email:"));
        inputPanel.add(emailField);
        inputPanel.add(new JLabel("Phone:"));
        inputPanel.add(phoneField);
        inputPanel.add(new JLabel("Address:"));
        inputPanel.add(addressField);
        inputPanel.add(new JLabel(""));
        inputPanel.add(addDonorButton);

        add(inputPanel, BorderLayout.NORTH);
        inputPanel.setBackground(new Color(181, 12, 255));
        inputPanel.setForeground(new Color(255));
        inputPanel.setOpaque(true);
        // Table for Viewing Donors
        JTable donorTable = new JTable(new DonorTableModel(n));
        add(new JScrollPane(donorTable), BorderLayout.CENTER);
        
        // Add Donor Action
        addDonorButton.addActionListener(e -> {
            String na = nameField.getText();
            String ef = emailField.getText();
            String ph = phoneField.getText();
            String ad = addressField.getText();
            if (!(na.isEmpty()) && !(ef.isEmpty()) && !(ph.isEmpty()) && !(ad.isEmpty())) {
                try {
                    Donor donor = new Donor(0, na,ef,ph,ad);
                    if (donorDAO.addDonor(donor)) {
                        JOptionPane.showMessageDialog(this, "Donor added successfully!");
                        donorTable.setModel(new DonorTableModel(n));
                        nameField.setText("");
                        emailField.setText("");
                        phoneField.setText("");
                        addressField.setText("");
                    } else {
                        JOptionPane.showMessageDialog(this, "Failed to add donor.");
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Error: ");
                }
            }else{
                JOptionPane.showMessageDialog(this, "Empty Text Field(s).");
            }
        });
    }
}
