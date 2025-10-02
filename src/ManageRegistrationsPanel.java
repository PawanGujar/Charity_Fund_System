import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class ManageRegistrationsPanel extends JPanel {
    private EventRegistrationDAO registrationDAO;

    public ManageRegistrationsPanel(Connection con) {
        this.registrationDAO = new EventRegistrationDAO(con);
        setLayout(new BorderLayout());

        // Input Panel for Adding Registrations
        JPanel inputPanel = new JPanel(new GridLayout(4, 2));
        JTextField eventIdField = new JTextField();
        JTextField donorIdField = new JTextField();
        JTextField registrationDateField = new JTextField();
        JButton addRegistrationButton = new JButton("Add Registration");

        inputPanel.add(new JLabel("Event ID:"));
        inputPanel.add(eventIdField);
        inputPanel.add(new JLabel("Donor ID:"));
        inputPanel.add(donorIdField);
        inputPanel.add(new JLabel("Registration Date (YYYY-MM-DD):"));
        inputPanel.add(registrationDateField);
        inputPanel.add(new JLabel(""));
        inputPanel.add(addRegistrationButton);

        add(inputPanel, BorderLayout.NORTH);
        inputPanel.setBackground(new Color(255, 185 ,0));
        inputPanel.setOpaque(true);

        // Table for Viewing Registrations
        JTable registrationTable = new JTable(new EventRegistrationTableModel(registrationDAO));
        add(new JScrollPane(registrationTable), BorderLayout.CENTER);

        // Add Registration Action
        addRegistrationButton.addActionListener(e -> {
            String reg = registrationDateField.getText();
            if (!(reg.isEmpty())) {
                try {
                    EventRegistration registration = new EventRegistration(
                            0, Integer.parseInt(eventIdField.getText()), Integer.parseInt(donorIdField.getText()), reg);
                    if (registrationDAO.registerDonorForEvent(registration)) {
                        JOptionPane.showMessageDialog(this, "Registration added successfully!");
                        registrationTable.setModel(new EventRegistrationTableModel(registrationDAO));
                        eventIdField.setText("");
                        donorIdField.setText("");
                        registrationDateField.setText("");
                    } else {
                        JOptionPane.showMessageDialog(this, "Failed to add registration.");
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
                }
            } else {
                JOptionPane.showMessageDialog(this, "Empty Text Field(s).");
            }

        });
    }
}
