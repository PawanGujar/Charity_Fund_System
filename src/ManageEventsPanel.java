import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class ManageEventsPanel extends JPanel {
    private EventDAO eventDAO;

    public ManageEventsPanel(Connection con) {
        this.eventDAO = new EventDAO(con);
        setLayout(new BorderLayout());

        // Input Panel for Adding Events
        JPanel inputPanel = new JPanel(new GridLayout(5, 2));
        JTextField eventNameField = new JTextField();
        JTextField descriptionField = new JTextField();
        JTextField dateField = new JTextField();
        JTextField locationField = new JTextField();
        JButton addEventButton = new JButton("Add Event");

        inputPanel.add(new JLabel("Event Name:"));
        inputPanel.add(eventNameField);
        inputPanel.add(new JLabel("Description:"));
        inputPanel.add(descriptionField);
        inputPanel.add(new JLabel("Date (YYYY-MM-DD):"));
        inputPanel.add(dateField);
        inputPanel.add(new JLabel("Location:"));
        inputPanel.add(locationField);
        inputPanel.add(new JLabel(""));
        inputPanel.add(addEventButton);

        add(inputPanel, BorderLayout.NORTH);
        inputPanel.setBackground(new Color(238, 137 ,188));
        inputPanel.setOpaque(true);

        // Table for Viewing Events
        JTable eventTable = new JTable(new EventTableModel(eventDAO));
        add(new JScrollPane(eventTable), BorderLayout.CENTER);

        // Add Event Action
        addEventButton.addActionListener(e -> {
            String ev = eventNameField.getText();
            String de = descriptionField.getText();
            String da = dateField.getText();
            String lo = locationField.getText();
            if (!(ev.isEmpty()) && !(de.isEmpty()) && !(da.isEmpty()) && !(lo.isEmpty())) {
                try {
                    Event event = new Event(
                            0, ev, de, da, lo);
                    if (eventDAO.addEvent(event)) {
                        JOptionPane.showMessageDialog(this, "Event added successfully!");
                        eventTable.setModel(new EventTableModel(eventDAO));
                        eventNameField.setText("");
                        descriptionField.setText("");
                        dateField.setText("");
                        locationField.setText("");
                    } else {
                        JOptionPane.showMessageDialog(this, "Failed to add event.");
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
