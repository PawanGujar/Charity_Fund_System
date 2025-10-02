
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Signup_Page extends JFrame implements ActionListener {
    JLabel heading, l1, l2;
    JTextField tf1, tf2;
    JButton b1, b2;
    JPanel p1, p2;
    Container pane;
    String n;

    public void signup() {
        setTitle("Sign-Up Page");
        setBounds(400,200,500,250);

        heading = new JLabel("Sign-Up Page");
        heading.setFont(new Login_Page().f1);
        l1 = new JLabel("UserName :");
        l1.setFont(new Login_Page().f2);
        l2 = new JLabel("Password :");
        l2.setFont(new Login_Page().f2);

        tf1 = new JTextField();
        tf1.setFont(new Login_Page().f2);
        tf2 = new JTextField();
        tf2.setFont(new Login_Page().f2);

        b1 = new JButton("Submit");
        b1.setFocusable(false);
        b1.setFont(new Login_Page().f2);
        new Image_Class().settingimagebuttonfullFilename(
                "src\\attendence\\university\\Downloaded Icons For Softwares\\submit-document-icon.png", b1, 30, 30);
        b2 = new JButton("Back");
        b2.setFocusable(false);
        b2.setFont(new Login_Page().f2);
        new Image_Class().settingimagebuttonfullFilename(
                "src\\attendence\\university\\Downloaded Icons For Softwares\\Log-Out-icon.png", b2, 25, 20);

        b1.addActionListener(this);
        b2.addActionListener(this);

        p1 = new JPanel(new FlowLayout());
        p1.add(heading);
        p1.setBorder(BorderFactory.createLineBorder(new Color(0xD3157DF3, true), 3, true));
        p1.setBackground(new Color(135, 167, 252, 242));

        p2 = new JPanel(new GridLayout(3, 2, 10, 10));
        p2.add(l1);
        p2.add(tf1);
        p2.add(l2);
        p2.add(tf2);
        p2.add(b2);
        p2.add(b1);

        pane = getContentPane();
        pane.setLayout(new BorderLayout());
        pane.add(p1, BorderLayout.NORTH);
        pane.add(p2, BorderLayout.CENTER);
        setResizable(false);

        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                int answer = JOptionPane.showConfirmDialog(null, "Back?", "Question",
                        JOptionPane.YES_NO_OPTION);
                if (answer == JOptionPane.YES_OPTION) {
                    Login_Page ls = new Login_Page();
                    ls.loginPage(n);
                } else {
                    removeWindowListener((WindowListener) e);
                }
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1) {
            String uname = tf1.getText();
            String upass = tf2.getText();
            n = uname.replace(" ", "_");
            PreparedStatement statement;
            Connection con;
            if (tf1.getText().isEmpty() && tf2.getText().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please Fill out all fields!");
                this.setVisible(true);
            } else {

                try {
                    con = DriverManager.getConnection("jdbc:mysql://localhost:3306/", "root", "");
                    statement = con.prepareStatement("SHOW DATABASES;");
                    String createdatabase = "CREATE DATABASE charity_" + n + ";";
                    statement.executeUpdate(createdatabase);
                    statement.executeUpdate("USE charity_"+n+";");
                    
                    con = DriverManager.getConnection("jdbc:mysql://localhost:3306/charity_"+n+"", "root", "");

                    String adminQuery = "CREATE TABLE admin_" + n + "(name varchar(20),password varchar(30));";

                    String donorQuery = "CREATE TABLE Donors "
                            + "(donor_id INT AUTO_INCREMENT PRIMARY KEY,"
                            + "name VARCHAR(100) NOT NULL,"
                            + "email VARCHAR(100) UNIQUE NOT NULL,"
                            + "phone VARCHAR(15),"
                            + "address TEXT"
                            + ");";

                    String donationQuery = " CREATE TABLE Donations ("
                            + "donation_id INT AUTO_INCREMENT PRIMARY KEY,"
                            + "donor_id INT NOT NULL,"
                            + "amount DECIMAL(10, 2) NOT NULL CHECK (amount > 0),"
                            + "date DATE NOT NULL,"
                            + "mode_of_payment VARCHAR(50) NOT NULL,"
                            + "FOREIGN KEY (donor_id) REFERENCES Donors(donor_id) ON DELETE CASCADE"
                            + ")";

                    String eventQuery = "CREATE TABLE Events ("
                            + "event_id INT AUTO_INCREMENT PRIMARY KEY,"
                            + "name VARCHAR(100) NOT NULL,"
                            + "description TEXT,"
                            + "date DATE NOT NULL,"
                            + "location VARCHAR(255) NOT NULL"
                            + ");";

                    String eventRegQuery = "CREATE TABLE Event_Registrations ("
                            + "registration_id INT AUTO_INCREMENT PRIMARY KEY,"
                            + "event_id INT NOT NULL,"
                            + "donor_id INT NOT NULL,"
                            + "registration_date DATE NOT NULL,"
                            + "FOREIGN KEY (event_id) REFERENCES Events(event_id) ON DELETE CASCADE,"
                            + "FOREIGN KEY (donor_id) REFERENCES Donors(donor_id) ON DELETE CASCADE"
                            + ");";

                    statement.executeUpdate(adminQuery);
                    statement.executeUpdate(donorQuery);
                    statement.executeUpdate(donationQuery);
                    statement.executeUpdate(eventQuery);
                    statement.executeUpdate(eventRegQuery);

                    String q2 = "INSERT INTO admin_" + n + "(name,password)VALUES('" + uname + "','" + upass+"');";
                    int insert = statement.executeUpdate(q2);
                    if (insert == 1) {
                        JOptionPane.showMessageDialog(null, "Successfully Signed up,Now You can Login..");
                    } else {
                        JOptionPane.showMessageDialog(null, "Please Insert Data Carefully!!!");
                    }
                    this.setVisible(false);
                    Login_Page ls = new Login_Page();
                    ls.loginPage(n);
                    ls.setVisible(true);
                } catch (Exception ee) {
                    ee.printStackTrace();
                }
            }

        }
        if (e.getSource() == b2) {
            this.setVisible(false);
            Login_Page ls = new Login_Page();
            ls.loginPage(n);
            ls.setVisible(true);
        }
    }
}
