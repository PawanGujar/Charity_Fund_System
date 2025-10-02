

import javax.swing.*;
import java.awt.*;

public class Image_Class {
    public void settingimageforlabel(String filename, JLabel labelname, int iw, int ih){
        ImageIcon imageIcon = new ImageIcon("src\\attendence\\university\\Downloaded Icons For Softwares\\"+filename);
        Image image = imageIcon.getImage().getScaledInstance(iw,ih,Image.SCALE_SMOOTH);
        ImageIcon ii = new ImageIcon(image);
        labelname.setIcon(ii);
    }
    public void settingimagebutton(String filename,JButton buttonlabel,int iw,int ih){
        ImageIcon imageIcon = new ImageIcon("src\\attendence\\university\\Downloaded Icons For Softwares\\"+filename);
        Image image = imageIcon.getImage().getScaledInstance(iw,ih,Image.SCALE_SMOOTH);
        ImageIcon ii = new ImageIcon(image);
        buttonlabel.setIcon(ii);
    }
    public void settingimagebuttonfullFilename(String filename,JButton buttonlabel,int iw,int ih){
        ImageIcon imageIcon = new ImageIcon(filename);
        Image image = imageIcon.getImage().getScaledInstance(iw,ih,Image.SCALE_SMOOTH);
        ImageIcon ii = new ImageIcon(image);
        buttonlabel.setIcon(ii);
    }
    public void settingimagecheckbox(String filename,JCheckBox checkBox,int iw,int ih){
        ImageIcon imageIcon = new ImageIcon("src\\attendence\\university\\Downloaded Icons For Softwares\\"+filename);
        Image image = imageIcon.getImage().getScaledInstance(iw,ih,Image.SCALE_SMOOTH);
        ImageIcon ii = new ImageIcon(image);
        checkBox.setIcon(ii);
    }
}
