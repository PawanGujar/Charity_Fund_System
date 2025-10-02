

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Login_Page extends JFrame implements ActionListener {
         Container pane;
         JLabel l1,l2,l3;
         JTextField tf1;
         JPasswordField tf2;
         JButton b1,b2;
         JPanel panel1,panel2;
         Font f1 = new Font("SansSerif",Font.BOLD+Font.PLAIN,26);
         Font f2 = new Font("Dialog",Font.BOLD,16);
         String namel;
    public void loginPage(String n){
        setTitle("Login Page");
        setBounds(400,200,500,250);

        namel = n;

        l1 = new JLabel("Login Page");
        l1.setFont(f1);
        l1.setIconTextGap(20);

        new Image_Class().settingimageforlabel("school-book-icon.png", l1,40,40);
        l2 = new JLabel("UserName :");
        l2.setFont(f2);
        l3 = new JLabel("Password :");
        l3.setFont(f2);

        tf1 = new JTextField();
        tf1.setFont(f2);
        tf2 = new JPasswordField();
        tf2.setFont(f2);

        b1 = new JButton("Login");
        b1.setFont(f2);
        b1.setFocusable(false);
        new Image_Class().settingimagebuttonfullFilename("src\\attendence\\university\\Downloaded Icons For " +
                "Softwares\\gdm-login-photo-icon.png", b1,40,40 );
        b2 = new JButton("Sign Up");
        b2.setFont(f2);
        b2.setFocusable(false);
        new Image_Class().settingimagebuttonfullFilename("src\\attendence\\university\\Downloaded Icons For " +
                "Softwares\\signup-icon.png", b2,40,40);

        b1.addActionListener(this);
        b2.addActionListener(this);

        panel1 = new JPanel();
        panel1.setLayout(new FlowLayout());
        panel1.add(l1);

        panel2 = new JPanel();
        panel2.setLayout(new GridLayout(3,2,10,10));
        panel2.add(l2);
        panel2.add(tf1);
        panel2.add(l3);
        panel2.add(tf2);
        panel2.add(b1);
        panel2.add(b2);

        panel1.setBorder(BorderFactory.createLineBorder(new Color(0xD3157DF3, true),3,true));
        panel1.setBackground(new Color(135, 167, 252, 242));

        pane = getContentPane();
        pane.setLayout(new BorderLayout(5,5));
        pane.add(panel1,BorderLayout.NORTH);
        pane.add(panel2,BorderLayout.CENTER);
        setResizable(false);

        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1){
            String uname = tf1.getText();
            @SuppressWarnings("deprecation")
            String upass = tf2.getText();
            PreparedStatement statement;
            Connection con;
            if (!(uname.isEmpty()) || !(upass.isEmpty())) {
                try {
                    con = DriverManager.getConnection("jdbc:mysql://localhost:3306/", "root", "");
                    statement = con.prepareStatement("SHOW DATABASES;");
                    String que = "SHOW DATABASES LIKE 'charity_"+uname.replace(" ", "_")+"';";
                    ResultSet rt = statement.executeQuery(que);
                    if (rt.next()) {
                        try {
                            statement.executeUpdate("USE charity_"+uname.replace(" ", "_")+";");
                            String q = "SELECT * FROM admin_" + uname.replace(" ", "_") + " where password='" + upass + "';";
                            ResultSet a = statement.executeQuery(q);
                            if (a.next()) {
                                this.setVisible(false);
                                CharityAppTabbedGUI catg = new CharityAppTabbedGUI(uname.replace(" ", "_"));
                                catg.setVisible(true);
                            } else {
                                JOptionPane.showMessageDialog(null, "Empty or Wrong Password!Try Again...",
                                        "Warning",
                                        JOptionPane.ERROR_MESSAGE);
                            }
                        } catch (SQLException ex) {
                            ex.printStackTrace();
                        }
                    } else {
                        JOptionPane.showMessageDialog(null,"SignUp! then Login","New User",JOptionPane.INFORMATION_MESSAGE);
                        tf1.setText("");
                        tf2.setText("");
                    }
                } catch (Exception el) {
                    el.printStackTrace();
                }
            } else {
                JOptionPane.showMessageDialog(null, "Empty TextFields!Fill out fields...",
                        "Warning",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
        if (e.getSource() == b2) {
            this.setVisible(false);
            Signup_Page sp = new Signup_Page();
            sp.signup();
            sp.setVisible(true);
        }
    }
}
