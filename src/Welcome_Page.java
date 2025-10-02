

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Welcome_Page {
        JWindow window;
        int counter = 1;
        Timer timer;
        Welcome_Page(String welcome){
            JLabel heading = new JLabel(welcome);
            heading.setFont(new Font("SansSerif",Font.BOLD+Font.PLAIN,28));
            JLabel wimage = new JLabel();

            ImageIcon imageIcon = new ImageIcon("src/Resources/charity_pic.jpg");
            Image image = imageIcon.getImage().getScaledInstance(150,150,Image.SCALE_SMOOTH);
            ImageIcon ii = new ImageIcon(image);

            wimage.setIcon(ii);

            JPanel p = new JPanel(new FlowLayout());
            p.setBackground(new Color(0xC9ECA2));
            p.setBorder(BorderFactory.createLineBorder(new Color(255, 255, 255),2,true));
            p.add(heading);

            JPanel p2 = new JPanel(new FlowLayout());
            p2.setBackground(new Color(0xC6C6FC));
            p2.setBorder(BorderFactory.createLineBorder(new Color(255, 255, 255),2,true));
            p2.add(wimage);

            JProgressBar progressBar = new JProgressBar(JProgressBar.HORIZONTAL,0,100);
            progressBar.setForeground(new Color(38, 159, 217));
            progressBar.setBorder(BorderFactory.createLineBorder(new Color(187, 187, 187),1,true));
            progressBar.setString("Loading...");
            progressBar.setStringPainted(true);
            window = new JWindow();
            window.setBounds(400,200,500,250);
            window.setLayout(new BorderLayout());
            window.add(p, BorderLayout.NORTH);
            window.add(p2, BorderLayout.CENTER);
            window.add(progressBar, BorderLayout.SOUTH);
            window.setVisible(true);

            window.addWindowListener(new WindowAdapter() {
                @Override
                public void windowOpened(WindowEvent e) {
                    if (!(timer.isRunning())){
                        timer.start();
                    }else{
                        timer.stop();
                    }
                }
            });

            timer = new Timer(45, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (counter<=100){
                        progressBar.setValue(counter);
                        counter++;
                    }
                }
            });
        }
        public static void main(String[] args) throws InterruptedException {
            Welcome_Page wj = new Welcome_Page("Welcome To Chartiy System");
            Thread.sleep(6000);
            wj.window.setVisible(false);
            Login_Page ls = new Login_Page();
            ls.loginPage(ls.namel);
        }
}
