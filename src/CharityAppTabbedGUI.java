import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.*;

public class CharityAppTabbedGUI extends JFrame {

    public CharityAppTabbedGUI(String n) {
        // Set up the main frame
        setTitle("Charity Management System");
        setBounds(370,100,600, 500);
        JLabel heading = new JLabel("Charity Management System");
        heading.setFont(new Font("SansSerif", Font.BOLD+Font.ITALIC, 20));
        heading.setBackground(new Color(109,97,207));
        heading.setForeground(new Color(255,255,255));
        heading.setOpaque(true);
        // Create Tabbed Pane
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setBackground(new Color(107, 162 ,105));
        tabbedPane.setOpaque(true);
        // Create Database Connection
        Connection con = null;
        try {
                con = DriverManager.getConnection("jdbc:mysql://localhost:3306/charity_"+n+"", "root", "");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Database connection failed: ");
        }
        setLayout(new BorderLayout(5, 5));
        // Add Tabs
        tabbedPane.addTab("Donors", new ManageDonorsPanel(con,n));
        tabbedPane.addTab("Donations", new ManageDonationsPanel(con));
        tabbedPane.addTab("Events", new ManageEventsPanel(con));
        tabbedPane.addTab("Event Registrations", new ManageRegistrationsPanel(con));

        // Add Tabbed Pane to Frame
        add(heading,BorderLayout.NORTH);
        add(tabbedPane,BorderLayout.CENTER);

        // Show the frame
        setVisible(true);
        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                int answer = JOptionPane.showConfirmDialog(null,"Are You sure to Logout?","Warning",
                        JOptionPane.YES_NO_OPTION);
                if (answer == JOptionPane.YES_OPTION) {
                    Login_Page ls = new Login_Page();
                    ls.loginPage(n);
                    ls.setVisible(true);
                }else{
                    removeWindowListener((WindowListener) e);
                }
            }
        });
    }
}
