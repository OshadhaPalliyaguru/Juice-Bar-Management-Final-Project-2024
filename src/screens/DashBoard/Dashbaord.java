/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package screens.DashBoard;

import java.awt.image.BufferedImage;
import java.io.InputStream;
import static java.lang.System.in;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import juicebar_system_v2.classes.db.Dbconnection;
import screens.Manaage_Employee_Screen.Manage_emp;
import screens.Manage_Items.Ice_cream;
import screens.Manage_Items.Juices;
import screens.Manage_Items.Milk_shakes;
import screens.Manage_Items.Smoothies;



import screens.Report.Report;
import screens.login_screen.Login;
import screens.menu.Menu_pos;
import screens.menu.Menu_posv2;
import screens.menu.Menu_posv3;

/**
 *
 * @author User1
 */
public class Dashbaord extends javax.swing.JFrame {

    /**
     * Creates new form Dashbaord
     */
    public Dashbaord() {
        initComponents();
        
        crddetils1();
        crddetils2();
        crddetils3();
        crddetils4();
        crddetils5();
        crddetils6();
        crddetils7();
        
        
         remove ();
        
         countnum1();
         countnum2();
         countnum3();
      
    }
    
    public void remove () {
       sarrow1.setVisible(false);
       sarrow2.setVisible(false);
       sarrow3.setVisible(false);
       sarrow4.setVisible(false);
       sarrow5.setVisible(false);
       sarrow6.setVisible(false);
    }
    
     public void countnum1(){
    String sql = "Select COUNT(*) from  item";
        try {
            Connection con = Dbconnection.Dbconnection();
    
    PreparedStatement ste = con.prepareStatement(sql);
    
    ResultSet rs = ste.executeQuery();
    if(rs.next()){
    String count = rs.getString(1);
    ttleitmes.setText(count);
    }
    } catch (Exception e) {
            System.out.println(e);
        }
    }
    
     public void countnum2(){
    String sql = "Select COUNT(*) from  employee";
        try {
            Connection con = Dbconnection.Dbconnection();
    
    PreparedStatement ste = con.prepareStatement(sql);
    
    ResultSet rs = ste.executeQuery();
    if(rs.next()){
    String count = rs.getString(1);
    ttlemployes.setText(count);
    }
    } catch (Exception e) {
            System.out.println(e);
        }
    }
      public void countnum3(){
    String sql = "Select COUNT(*) from  order_info";
        try {
            Connection con = Dbconnection.Dbconnection();
    
    PreparedStatement ste = con.prepareStatement(sql);
    
    ResultSet rs = ste.executeQuery();
    if(rs.next()){
    String count = rs.getString(1);
    ttlesales.setText(count);
    }
    } catch (Exception e) {
            System.out.println(e);
        }
    }
    
public void crddetils1(){
    String sql = "Select * from employee where empid = 1";
        try {
            Connection con = Dbconnection.Dbconnection();
    
    PreparedStatement ste = con.prepareStatement(sql);
    
    ResultSet rs = ste.executeQuery();
    if(rs.next()){
    String name = rs.getString(1);
    int age = rs.getInt(2);
    String gender = rs.getString(3);
    String idno = rs.getString(4);
    int phoneNumber = rs.getInt(5);
    String Address = rs.getString(6);
    String Email = rs.getString(7);
    InputStream in = rs.getBinaryStream(8);
    String education = rs.getString(9);
    String Designation = rs.getString(10);
    
    
    
    BufferedImage bufferedImage = ImageIO.read(in);
            ImageIcon imageIcon = new ImageIcon(bufferedImage);
            cardname.setIcon(imageIcon);
    
    name_Card1.setText(name);
    designation_Card1.setText(Designation);

   
    
    }
        } catch (Exception e) {
        }
}
public void crddetils2(){
    String sql = "Select * from employee where empid = 2";
        try {
            Connection con = Dbconnection.Dbconnection();
    
    PreparedStatement ste = con.prepareStatement(sql);
    
    ResultSet rs = ste.executeQuery();
    if(rs.next()){
    String name = rs.getString(1);
    int age = rs.getInt(2);
    String gender = rs.getString(3);
    String idno = rs.getString(4);
    int phoneNumber = rs.getInt(5);
    String Address = rs.getString(6);
    String Email = rs.getString(7);
    InputStream in = rs.getBinaryStream(8);
    String education = rs.getString(9);
    String Designation = rs.getString(10);
    
    
    
    BufferedImage bufferedImage = ImageIO.read(in);
            ImageIcon imageIcon = new ImageIcon(bufferedImage);
            cardname1.setIcon(imageIcon);
    
    name_Card2.setText(name);
    designation_Card2.setText(Designation);

   
    
    }
        } catch (Exception e) {
        }
        
}

public void crddetils3(){
    String sql = "Select * from employee where empid = 3";
        try {
            Connection con = Dbconnection.Dbconnection();
    
    PreparedStatement ste = con.prepareStatement(sql);
    
    ResultSet rs = ste.executeQuery();
    if(rs.next()){
    String name = rs.getString(1);
    int age = rs.getInt(2);
    String gender = rs.getString(3);
    String idno = rs.getString(4);
    int phoneNumber = rs.getInt(5);
    String Address = rs.getString(6);
    String Email = rs.getString(7);
    InputStream in = rs.getBinaryStream(8);
    String education = rs.getString(9);
    String Designation = rs.getString(10);
    
    
    
    BufferedImage bufferedImage = ImageIO.read(in);
            ImageIcon imageIcon = new ImageIcon(bufferedImage);
            cardname2.setIcon(imageIcon);
    
    name_Card3.setText(name);
    designation_Card3.setText(Designation);

   
    
    }
        } catch (Exception e) {
        }
        
}

public void crddetils4(){
    String sql = "Select * from employee where empid = 4";
        try {
            Connection con = Dbconnection.Dbconnection();
    
    PreparedStatement ste = con.prepareStatement(sql);
    
    ResultSet rs = ste.executeQuery();
    if(rs.next()){
    String name = rs.getString(1);
    int age = rs.getInt(2);
    String gender = rs.getString(3);
    String idno = rs.getString(4);
    int phoneNumber = rs.getInt(5);
    String Address = rs.getString(6);
    String Email = rs.getString(7);
    InputStream in = rs.getBinaryStream(8);
    String education = rs.getString(9);
    String Designation = rs.getString(10);
    
    
    
    BufferedImage bufferedImage = ImageIO.read(in);
            ImageIcon imageIcon = new ImageIcon(bufferedImage);
            cardname3.setIcon(imageIcon);
    
    name_Card4.setText(name);
    designation_Card4.setText(Designation);

   
    
    }
        } catch (Exception e) {
        }
        
}

public void crddetils5(){
    String sql = "Select * from employee where empid = 5";
        try {
            Connection con = Dbconnection.Dbconnection();
    
    PreparedStatement ste = con.prepareStatement(sql);
    
    ResultSet rs = ste.executeQuery();
    if(rs.next()){
    String name = rs.getString(1);
    int age = rs.getInt(2);
    String gender = rs.getString(3);
    String idno = rs.getString(4);
    int phoneNumber = rs.getInt(5);
    String Address = rs.getString(6);
    String Email = rs.getString(7);
    InputStream in = rs.getBinaryStream(8);
    String education = rs.getString(9);
    String Designation = rs.getString(10);
    
    
    
    BufferedImage bufferedImage = ImageIO.read(in);
            ImageIcon imageIcon = new ImageIcon(bufferedImage);
            cardname4.setIcon(imageIcon);
    
    name_Card5.setText(name);
    designation_Card5.setText(Designation);

   
    
    }
        } catch (Exception e) {
        }
        
}

public void crddetils6(){
    String sql = "Select * from employee where empid = 6";
        try {
            Connection con = Dbconnection.Dbconnection();
    
    PreparedStatement ste = con.prepareStatement(sql);
    
    ResultSet rs = ste.executeQuery();
    if(rs.next()){
    String name = rs.getString(1);
    int age = rs.getInt(2);
    String gender = rs.getString(3);
    String idno = rs.getString(4);
    int phoneNumber = rs.getInt(5);
    String Address = rs.getString(6);
    String Email = rs.getString(7);
    InputStream in = rs.getBinaryStream(8);
    String education = rs.getString(9);
    String Designation = rs.getString(10);
    
    
    
    BufferedImage bufferedImage = ImageIO.read(in);
            ImageIcon imageIcon = new ImageIcon(bufferedImage);
            cardname5.setIcon(imageIcon);
    
    name_Card6.setText(name);
    designation_Card6.setText(Designation);

   
    
    }
        } catch (Exception e) {
        }
        
}

public void crddetils7(){
    String sql = "Select * from employee where empid = 7";
        try {
            Connection con = Dbconnection.Dbconnection();
    
    PreparedStatement ste = con.prepareStatement(sql);
    
    ResultSet rs = ste.executeQuery();
    if(rs.next()){
    String name = rs.getString(1);
    int age = rs.getInt(2);
    String gender = rs.getString(3);
    String idno = rs.getString(4);
    int phoneNumber = rs.getInt(5);
    String Address = rs.getString(6);
    String Email = rs.getString(7);
    InputStream in = rs.getBinaryStream(8);
    String education = rs.getString(9);
    String Designation = rs.getString(10);
    
    
    
    BufferedImage bufferedImage = ImageIO.read(in);
            ImageIcon imageIcon = new ImageIcon(bufferedImage);
            cardname6.setIcon(imageIcon);
    
    name_Card7.setText(name);
    designation_Card7.setText(Designation);

   
    
    }
        } catch (Exception e) {
        }
        
}
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        sarrow2 = new javax.swing.JLabel();
        sarrow3 = new javax.swing.JLabel();
        sarrow4 = new javax.swing.JLabel();
        sarrow5 = new javax.swing.JLabel();
        sarrow6 = new javax.swing.JLabel();
        sarrow1 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton15 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        pannel_Dashboard = new javax.swing.JPanel();
        ttleitmes = new javax.swing.JLabel();
        ttlemployes = new javax.swing.JLabel();
        ttlesales = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        pannel_empdetails = new javax.swing.JPanel();
        cardname = new javax.swing.JLabel();
        cardname1 = new javax.swing.JLabel();
        cardname2 = new javax.swing.JLabel();
        cardname3 = new javax.swing.JLabel();
        cardname4 = new javax.swing.JLabel();
        cardname5 = new javax.swing.JLabel();
        name_Card1 = new javax.swing.JLabel();
        designation_Card1 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        designation_Card2 = new javax.swing.JLabel();
        name_Card2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        name_Card3 = new javax.swing.JLabel();
        designation_Card3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        name_Card4 = new javax.swing.JLabel();
        designation_Card4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        name_Card5 = new javax.swing.JLabel();
        designation_Card5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        name_Card6 = new javax.swing.JLabel();
        designation_Card6 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jButton13 = new javax.swing.JButton();
        pannel_empdetails2 = new javax.swing.JPanel();
        cardname9 = new javax.swing.JLabel();
        cardname10 = new javax.swing.JLabel();
        cardname11 = new javax.swing.JLabel();
        cardname8 = new javax.swing.JLabel();
        cardname7 = new javax.swing.JLabel();
        cardname6 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        name_Card7 = new javax.swing.JLabel();
        designation_Card7 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        name_Card8 = new javax.swing.JLabel();
        designation_Card8 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        name_Card9 = new javax.swing.JLabel();
        designation_Card9 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        name_Card10 = new javax.swing.JLabel();
        designation_Card10 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        name_Card11 = new javax.swing.JLabel();
        designation_Card11 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        name_Card12 = new javax.swing.JLabel();
        designation_Card12 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jButton14 = new javax.swing.JButton();
        pannel_manageemp = new javax.swing.JPanel();
        pannel_manageitems = new javax.swing.JPanel();
        jButton8 = new javax.swing.JButton();
        jLabel18 = new javax.swing.JLabel();
        jButton9 = new javax.swing.JButton();
        jButton10 = new javax.swing.JButton();
        jButton11 = new javax.swing.JButton();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        pannel_paymentrprt = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        sarrow2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/DashBoard/dashboard_assets/Dashboard_buttons/selectedarrow.png"))); // NOI18N
        jPanel1.add(sarrow2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 370, -1, -1));

        sarrow3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/DashBoard/dashboard_assets/Dashboard_buttons/selectedarrow.png"))); // NOI18N
        jPanel1.add(sarrow3, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 450, -1, -1));

        sarrow4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/DashBoard/dashboard_assets/Dashboard_buttons/selectedarrow.png"))); // NOI18N
        jPanel1.add(sarrow4, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 520, -1, -1));

        sarrow5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/DashBoard/dashboard_assets/Dashboard_buttons/selectedarrow.png"))); // NOI18N
        jPanel1.add(sarrow5, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 600, -1, -1));

        sarrow6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/DashBoard/dashboard_assets/Dashboard_buttons/selectedarrow.png"))); // NOI18N
        jPanel1.add(sarrow6, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 680, -1, -1));

        sarrow1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/DashBoard/dashboard_assets/Dashboard_buttons/selectedarrow.png"))); // NOI18N
        jPanel1.add(sarrow1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 300, -1, -1));

        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/DashBoard/dashboard_assets/Dashboard_buttons/empdetailsbtn.png"))); // NOI18N
        jButton1.setBorder(null);
        jButton1.setBorderPainted(false);
        jButton1.setContentAreaFilled(false);
        jButton1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 370, -1, -1));

        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/DashBoard/dashboard_assets/Dashboard_buttons/manageempbtn.png"))); // NOI18N
        jButton2.setBorder(null);
        jButton2.setBorderPainted(false);
        jButton2.setContentAreaFilled(false);
        jButton2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 450, -1, -1));

        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/DashBoard/dashboard_assets/Dashboard_buttons/menuebtn.png"))); // NOI18N
        jButton3.setBorder(null);
        jButton3.setBorderPainted(false);
        jButton3.setContentAreaFilled(false);
        jButton3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 520, -1, -1));

        jButton15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/menu/Menu Buttons/closebutton.png"))); // NOI18N
        jButton15.setBorder(null);
        jButton15.setBorderPainted(false);
        jButton15.setContentAreaFilled(false);
        jButton15.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton15ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton15, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 760, -1, -1));

        jButton4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/DashBoard/dashboard_assets/Dashboard_buttons/manageitemsbtn.png"))); // NOI18N
        jButton4.setBorder(null);
        jButton4.setBorderPainted(false);
        jButton4.setContentAreaFilled(false);
        jButton4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 600, -1, -1));

        jButton5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/DashBoard/dashboard_assets/Dashboard_buttons/payment report.png"))); // NOI18N
        jButton5.setBorder(null);
        jButton5.setBorderPainted(false);
        jButton5.setContentAreaFilled(false);
        jButton5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton5.setSelected(true);
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 680, -1, -1));

        jButton6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/DashBoard/dashboard_assets/Dashboard_buttons/logoutbtn.png"))); // NOI18N
        jButton6.setBorder(null);
        jButton6.setBorderPainted(false);
        jButton6.setContentAreaFilled(false);
        jButton6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 950, -1, -1));

        jButton7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/DashBoard/dashboard_assets/Dashboard_buttons/dashbrdbtn.png"))); // NOI18N
        jButton7.setBorder(null);
        jButton7.setBorderPainted(false);
        jButton7.setContentAreaFilled(false);
        jButton7.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton7.setSelected(true);
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton7, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 300, -1, -1));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setLayout(new java.awt.CardLayout());

        pannel_Dashboard.setBackground(new java.awt.Color(255, 255, 255));
        pannel_Dashboard.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        ttleitmes.setFont(new java.awt.Font("Sylfaen", 1, 70)); // NOI18N
        ttleitmes.setText("00");
        pannel_Dashboard.add(ttleitmes, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 210, 120, 110));

        ttlemployes.setFont(new java.awt.Font("Sylfaen", 1, 70)); // NOI18N
        ttlemployes.setText("00");
        pannel_Dashboard.add(ttlemployes, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 210, 90, 110));

        ttlesales.setFont(new java.awt.Font("Sylfaen", 1, 70)); // NOI18N
        ttlesales.setText("00");
        pannel_Dashboard.add(ttlesales, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 210, -1, 110));

        jLabel23.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/DashBoard/dashboard_assets/Dashboard_Background_Images/dashbrd.png"))); // NOI18N
        pannel_Dashboard.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 130, -1, -1));

        jPanel2.add(pannel_Dashboard, "card10");

        pannel_empdetails.setBackground(new java.awt.Color(255, 255, 255));
        pannel_empdetails.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        pannel_empdetails.add(cardname, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 140, 210, 230));
        pannel_empdetails.add(cardname1, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 140, 210, 230));
        pannel_empdetails.add(cardname2, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 140, 210, 230));
        pannel_empdetails.add(cardname3, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 570, 210, 230));
        pannel_empdetails.add(cardname4, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 570, 210, 230));
        pannel_empdetails.add(cardname5, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 570, 210, 230));

        name_Card1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        name_Card1.setText("Name");
        pannel_empdetails.add(name_Card1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 370, -1, -1));

        designation_Card1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        designation_Card1.setText("Designation");
        pannel_empdetails.add(designation_Card1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 400, -1, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/DashBoard/dashboard_assets/Dashboard_Background_Images/employee lable.png"))); // NOI18N
        pannel_empdetails.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 110, -1, -1));

        jLabel7.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel7.setText("EMPLOYEE DETAILS");
        pannel_empdetails.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, -1, -1));

        jLabel8.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel8.setText("1");
        pannel_empdetails.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(990, 30, -1, -1));

        designation_Card2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        designation_Card2.setText("Designation");
        pannel_empdetails.add(designation_Card2, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 400, -1, -1));

        name_Card2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        name_Card2.setText("Name");
        pannel_empdetails.add(name_Card2, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 370, -1, -1));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/DashBoard/dashboard_assets/Dashboard_Background_Images/employee lable.png"))); // NOI18N
        pannel_empdetails.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 110, -1, -1));

        name_Card3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        name_Card3.setText("Name");
        pannel_empdetails.add(name_Card3, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 370, -1, -1));

        designation_Card3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        designation_Card3.setText("Designation");
        pannel_empdetails.add(designation_Card3, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 400, -1, -1));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/DashBoard/dashboard_assets/Dashboard_Background_Images/employee lable.png"))); // NOI18N
        pannel_empdetails.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 110, -1, -1));

        name_Card4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        name_Card4.setText("Name");
        pannel_empdetails.add(name_Card4, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 800, -1, -1));

        designation_Card4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        designation_Card4.setText("Designation");
        pannel_empdetails.add(designation_Card4, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 830, -1, -1));

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/DashBoard/dashboard_assets/Dashboard_Background_Images/employee lable.png"))); // NOI18N
        pannel_empdetails.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 540, -1, -1));

        name_Card5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        name_Card5.setText("Name");
        pannel_empdetails.add(name_Card5, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 800, -1, -1));

        designation_Card5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        designation_Card5.setText("Designation");
        pannel_empdetails.add(designation_Card5, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 830, -1, -1));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/DashBoard/dashboard_assets/Dashboard_Background_Images/employee lable.png"))); // NOI18N
        pannel_empdetails.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 540, -1, -1));

        name_Card6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        name_Card6.setText("Name");
        pannel_empdetails.add(name_Card6, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 800, -1, -1));

        designation_Card6.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        designation_Card6.setText("Designation");
        pannel_empdetails.add(designation_Card6, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 830, -1, -1));

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/DashBoard/dashboard_assets/Dashboard_Background_Images/employee lable.png"))); // NOI18N
        pannel_empdetails.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 540, -1, -1));

        jButton13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/DashBoard/dashboard_assets/Dashboard_buttons/nextbtn.png"))); // NOI18N
        jButton13.setBorder(null);
        jButton13.setBorderPainted(false);
        jButton13.setContentAreaFilled(false);
        jButton13.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton13ActionPerformed(evt);
            }
        });
        pannel_empdetails.add(jButton13, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 950, -1, -1));

        jPanel2.add(pannel_empdetails, "card9");

        pannel_empdetails2.setBackground(new java.awt.Color(255, 255, 255));
        pannel_empdetails2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        pannel_empdetails2.add(cardname9, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 570, 210, 230));
        pannel_empdetails2.add(cardname10, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 570, 210, 230));
        pannel_empdetails2.add(cardname11, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 570, 210, 230));
        pannel_empdetails2.add(cardname8, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 140, 210, 230));
        pannel_empdetails2.add(cardname7, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 140, 210, 230));
        pannel_empdetails2.add(cardname6, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 140, 210, 230));

        jLabel10.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel10.setText("EMPLOYEE DETAILS");
        pannel_empdetails2.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, -1, -1));

        jLabel11.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel11.setText("2");
        pannel_empdetails2.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(990, 30, -1, -1));

        name_Card7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        name_Card7.setText("Name");
        pannel_empdetails2.add(name_Card7, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 370, -1, -1));

        designation_Card7.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        designation_Card7.setText("Designation");
        pannel_empdetails2.add(designation_Card7, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 400, -1, -1));

        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/DashBoard/dashboard_assets/Dashboard_Background_Images/employee lable.png"))); // NOI18N
        pannel_empdetails2.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 110, -1, -1));

        name_Card8.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        name_Card8.setText("Name");
        pannel_empdetails2.add(name_Card8, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 370, -1, -1));

        designation_Card8.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        designation_Card8.setText("Designation");
        pannel_empdetails2.add(designation_Card8, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 400, -1, -1));

        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/DashBoard/dashboard_assets/Dashboard_Background_Images/employee lable.png"))); // NOI18N
        pannel_empdetails2.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 110, -1, -1));

        name_Card9.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        name_Card9.setText("Name");
        pannel_empdetails2.add(name_Card9, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 370, -1, -1));

        designation_Card9.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        designation_Card9.setText("Designation");
        pannel_empdetails2.add(designation_Card9, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 400, -1, -1));

        jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/DashBoard/dashboard_assets/Dashboard_Background_Images/employee lable.png"))); // NOI18N
        pannel_empdetails2.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 110, -1, -1));

        name_Card10.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        name_Card10.setText("Name");
        pannel_empdetails2.add(name_Card10, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 800, -1, -1));

        designation_Card10.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        designation_Card10.setText("Designation");
        pannel_empdetails2.add(designation_Card10, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 830, -1, -1));

        jLabel15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/DashBoard/dashboard_assets/Dashboard_Background_Images/employee lable.png"))); // NOI18N
        pannel_empdetails2.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 540, -1, -1));

        name_Card11.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        name_Card11.setText("Name");
        pannel_empdetails2.add(name_Card11, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 810, -1, -1));

        designation_Card11.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        designation_Card11.setText("Designation");
        pannel_empdetails2.add(designation_Card11, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 840, -1, -1));

        jLabel16.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/DashBoard/dashboard_assets/Dashboard_Background_Images/employee lable.png"))); // NOI18N
        pannel_empdetails2.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 540, -1, -1));

        name_Card12.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        name_Card12.setText("Name");
        pannel_empdetails2.add(name_Card12, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 800, -1, -1));

        designation_Card12.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        designation_Card12.setText("Designation");
        pannel_empdetails2.add(designation_Card12, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 830, -1, -1));

        jLabel17.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/DashBoard/dashboard_assets/Dashboard_Background_Images/employee lable.png"))); // NOI18N
        pannel_empdetails2.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 540, -1, -1));

        jButton14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/DashBoard/dashboard_assets/Dashboard_buttons/backbtn.png"))); // NOI18N
        jButton14.setBorder(null);
        jButton14.setBorderPainted(false);
        jButton14.setContentAreaFilled(false);
        jButton14.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton14ActionPerformed(evt);
            }
        });
        pannel_empdetails2.add(jButton14, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 950, -1, -1));

        jPanel2.add(pannel_empdetails2, "card8");

        pannel_manageemp.setBackground(new java.awt.Color(255, 255, 255));
        pannel_manageemp.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel2.add(pannel_manageemp, "card7");

        pannel_manageitems.setBackground(new java.awt.Color(255, 255, 255));
        pannel_manageitems.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/DashBoard/dashboard_assets/dashboard_menuitem_images/icecream collection.png"))); // NOI18N
        jButton8.setBorder(null);
        jButton8.setBorderPainted(false);
        jButton8.setContentAreaFilled(false);
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });
        pannel_manageitems.add(jButton8, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 160, -1, -1));

        jLabel18.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel18.setText("MILK SHAKES");
        pannel_manageitems.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 890, -1, -1));

        jButton9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/DashBoard/dashboard_assets/dashboard_menuitem_images/milkshake collection.png"))); // NOI18N
        jButton9.setBorder(null);
        jButton9.setBorderPainted(false);
        jButton9.setContentAreaFilled(false);
        jButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton9ActionPerformed(evt);
            }
        });
        pannel_manageitems.add(jButton9, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 620, -1, -1));

        jButton10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/DashBoard/dashboard_assets/dashboard_menuitem_images/smootheecollection.png"))); // NOI18N
        jButton10.setBorder(null);
        jButton10.setBorderPainted(false);
        jButton10.setContentAreaFilled(false);
        jButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton10ActionPerformed(evt);
            }
        });
        pannel_manageitems.add(jButton10, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 590, -1, -1));

        jButton11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/DashBoard/dashboard_assets/dashboard_menuitem_images/juicescollection.png"))); // NOI18N
        jButton11.setBorder(null);
        jButton11.setBorderPainted(false);
        jButton11.setContentAreaFilled(false);
        jButton11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton11ActionPerformed(evt);
            }
        });
        pannel_manageitems.add(jButton11, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 150, -1, -1));

        jLabel19.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel19.setText("MANAGE ITEMS");
        pannel_manageitems.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 30, -1, -1));

        jLabel20.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel20.setText("JUICES");
        pannel_manageitems.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 450, -1, -1));

        jLabel21.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel21.setText("ICE CREAMS");
        pannel_manageitems.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 450, -1, -1));

        jLabel22.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel22.setText("SMOOTHIES");
        pannel_manageitems.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 890, -1, -1));

        jPanel2.add(pannel_manageitems, "card6");

        pannel_paymentrprt.setBackground(new java.awt.Color(255, 255, 255));
        pannel_paymentrprt.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel2.add(pannel_paymentrprt, "card5");

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 0, 1070, 1020));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/DashBoard/dashboard_assets/Dashboard_Background_Images/dashborard_background.png"))); // NOI18N
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 6, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
      Report rep = new Report();
      rep.setVisible(true);
      this.dispose();
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
       pannel_Dashboard.setVisible(true);
       pannel_empdetails.setVisible(false);
       pannel_empdetails2.setVisible(false);
       pannel_manageemp.setVisible(false);
       pannel_manageitems.setVisible(false);
       pannel_paymentrprt.setVisible(false);
       
       sarrow1.setVisible(true);
       sarrow2.setVisible(false);
       sarrow3.setVisible(false);
       sarrow4.setVisible(false);
       sarrow5.setVisible(false);
       sarrow6.setVisible(false);
       
    }//GEN-LAST:event_jButton7ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
       pannel_Dashboard.setVisible(false);
       pannel_empdetails.setVisible(true);
       pannel_empdetails2.setVisible(false);
       pannel_manageemp.setVisible(false);
       pannel_manageitems.setVisible(false);
       pannel_paymentrprt.setVisible(false);
       sarrow1.setVisible(false);
       sarrow2.setVisible(true);
       sarrow3.setVisible(false);
       sarrow4.setVisible(false);
       sarrow5.setVisible(false);
       sarrow6.setVisible(false);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton13ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton13ActionPerformed
       pannel_Dashboard.setVisible(false);
       pannel_empdetails.setVisible(false);
       pannel_empdetails2.setVisible(true);
       pannel_manageemp.setVisible(false);
       pannel_manageitems.setVisible(false);
       pannel_paymentrprt.setVisible(false);
    }//GEN-LAST:event_jButton13ActionPerformed

    private void jButton14ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton14ActionPerformed
       pannel_Dashboard.setVisible(false);
       pannel_empdetails.setVisible(true);
       pannel_empdetails2.setVisible(false);
       pannel_manageemp.setVisible(false);
       pannel_manageitems.setVisible(false);
       pannel_paymentrprt.setVisible(false);
    }//GEN-LAST:event_jButton14ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
       sarrow1.setVisible(false);
       sarrow2.setVisible(false);
       sarrow3.setVisible(true);
       sarrow4.setVisible(false);
       sarrow5.setVisible(false);
       sarrow6.setVisible(false);       Manage_emp memp = new  Manage_emp();
       memp.setVisible(true);
       this.dispose();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
sarrow1.setVisible(false);
       sarrow2.setVisible(false);
       sarrow3.setVisible(false);
       sarrow4.setVisible(true);
       sarrow5.setVisible(false);
       sarrow6.setVisible(false);Menu_posv3 m2 = new Menu_posv3 ();
m2.setVisible(true);
this.dispose();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton11ActionPerformed
      Juices jui = new  Juices();
      jui.setVisible(true);
      this.dispose();
    }//GEN-LAST:event_jButton11ActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
Ice_cream ice = new Ice_cream();
ice.setVisible(true);
this.dispose();// TODO add your handling code here:
    }//GEN-LAST:event_jButton8ActionPerformed

    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton9ActionPerformed
Smoothies smo = new Smoothies ();
smo.setVisible(true);
this.dispose();// TODO add your handling code here:
    }//GEN-LAST:event_jButton9ActionPerformed

    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton10ActionPerformed
       Milk_shakes mlske = new Milk_shakes();
       mlske.setVisible(true);
this.dispose();// TODO add your handling code here:
    }//GEN-LAST:event_jButton10ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
 pannel_Dashboard.setVisible(false);
       pannel_empdetails.setVisible(false);
       pannel_empdetails2.setVisible(false);
       pannel_manageemp.setVisible(false);
       pannel_manageitems.setVisible(true);
       pannel_paymentrprt.setVisible(false);   
       sarrow1.setVisible(false);
       sarrow2.setVisible(false);
       sarrow3.setVisible(false);
       sarrow4.setVisible(false);
       sarrow5.setVisible(true);
       sarrow6.setVisible(false);
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton15ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton15ActionPerformed

        int response = JOptionPane.showConfirmDialog(null, "Are You Sure To Close The Application?", "Confirm",
            JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (response == JOptionPane.YES_OPTION) {

            System.exit(0);

        }else if (response == JOptionPane.NO_OPTION) {

        }else{}
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton15ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed

 int response = JOptionPane.showConfirmDialog(null, "Are You Sure To LOG OUT ?", "Confirm",
            JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (response == JOptionPane.YES_OPTION) {

            Login logn = new Login();
logn.setVisible(true);
this.dispose();
        }else if (response == JOptionPane.NO_OPTION) {

        }else{}

// TODO add your handling code here:
    }//GEN-LAST:event_jButton6ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Dashbaord.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Dashbaord.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Dashbaord.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Dashbaord.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Dashbaord().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel cardname;
    private javax.swing.JLabel cardname1;
    private javax.swing.JLabel cardname10;
    private javax.swing.JLabel cardname11;
    private javax.swing.JLabel cardname2;
    private javax.swing.JLabel cardname3;
    private javax.swing.JLabel cardname4;
    private javax.swing.JLabel cardname5;
    private javax.swing.JLabel cardname6;
    private javax.swing.JLabel cardname7;
    private javax.swing.JLabel cardname8;
    private javax.swing.JLabel cardname9;
    private javax.swing.JLabel designation_Card1;
    private javax.swing.JLabel designation_Card10;
    private javax.swing.JLabel designation_Card11;
    private javax.swing.JLabel designation_Card12;
    private javax.swing.JLabel designation_Card2;
    private javax.swing.JLabel designation_Card3;
    private javax.swing.JLabel designation_Card4;
    private javax.swing.JLabel designation_Card5;
    private javax.swing.JLabel designation_Card6;
    private javax.swing.JLabel designation_Card7;
    private javax.swing.JLabel designation_Card8;
    private javax.swing.JLabel designation_Card9;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton13;
    private javax.swing.JButton jButton14;
    private javax.swing.JButton jButton15;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton9;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JLabel name_Card1;
    private javax.swing.JLabel name_Card10;
    private javax.swing.JLabel name_Card11;
    private javax.swing.JLabel name_Card12;
    private javax.swing.JLabel name_Card2;
    private javax.swing.JLabel name_Card3;
    private javax.swing.JLabel name_Card4;
    private javax.swing.JLabel name_Card5;
    private javax.swing.JLabel name_Card6;
    private javax.swing.JLabel name_Card7;
    private javax.swing.JLabel name_Card8;
    private javax.swing.JLabel name_Card9;
    private javax.swing.JPanel pannel_Dashboard;
    private javax.swing.JPanel pannel_empdetails;
    private javax.swing.JPanel pannel_empdetails2;
    private javax.swing.JPanel pannel_manageemp;
    private javax.swing.JPanel pannel_manageitems;
    private javax.swing.JPanel pannel_paymentrprt;
    private javax.swing.JLabel sarrow1;
    private javax.swing.JLabel sarrow2;
    private javax.swing.JLabel sarrow3;
    private javax.swing.JLabel sarrow4;
    private javax.swing.JLabel sarrow5;
    private javax.swing.JLabel sarrow6;
    private javax.swing.JLabel ttleitmes;
    private javax.swing.JLabel ttlemployes;
    private javax.swing.JLabel ttlesales;
    // End of variables declaration//GEN-END:variables
}
