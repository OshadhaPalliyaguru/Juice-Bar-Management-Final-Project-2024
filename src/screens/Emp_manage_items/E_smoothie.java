/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package screens.Emp_manage_items;

import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import juicebar_system_v2.classes.db.Dbconnection;
import screens.Emp_dashboard.Emp_dash;
import screens.Item_smoothies.E_Smoothie_del;
import screens.Item_smoothies.E_Smoothie_reg;
import screens.Item_smoothies.E_Smoothie_update;
import screens.Item_smoothies.Smoothie_del;
import screens.Item_smoothies.Smoothie_reg;
import screens.Item_smoothies.Smoothie_update;

/**
 *
 * @author User1
 */
public class E_smoothie extends javax.swing.JFrame {

    /**
     * Creates new form E_smoothie
     */
    public E_smoothie() {
        initComponents();
        productsmoothidata1();
         productsmoothidata2();
         productsmoothidata3();
         productsmoothidata4();
         productsmoothidata5();
         productsmoothidata6();
         productsmoothidata7();
         productsmoothidata8();
         productsmoothidata9();
         productsmoothidata10();
         productsmoothidata11();
         productsmoothidata12();
    }
               public void dbresetssmoothiees(){
        
       try {
        Connection con = Dbconnection.Dbconnection();;
        Statement stmt = con.createStatement();

        String sqlSetNum = "SET @num := 0";
        stmt.execute(sqlSetNum);

        String sqlUpdateIds = "UPDATE smoothiees SET itemid = @num := (@num + 1)";
        stmt.execute(sqlUpdateIds);

        String sqlResetAutoIncrement = "ALTER TABLE smoothiees AUTO_INCREMENT = 1";
        stmt.execute(sqlResetAutoIncrement);

       

    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Error resetting database: " + e.getMessage());
       
    }

    }
    
    
        public void productsmoothidata1(){
    
        String sql = "Select * from  smoothiees where itemid = 1 ";
        try {
            Connection con = Dbconnection.Dbconnection();
    
    PreparedStatement ste = con.prepareStatement(sql);
    
    ResultSet rs = ste.executeQuery();
    if(rs.next()){
    String name = rs.getString(1);
    int price = rs.getInt(2);
    String type = rs.getString(3);
    String suppliyer = rs.getString(4);
    String description = rs.getString(5);
    InputStream in = rs.getBinaryStream(6);

    
    BufferedImage bufferedImage = ImageIO.read(in);
            ImageIcon imageIcon = new ImageIcon(bufferedImage);
           smoothiephoto1.setIcon(imageIcon);
    
    smoothiename1.setText(name);
    smoothietype1.setText(type);
    smoothieprice1.setText(String.valueOf(price)); 
    smoothieprice1.setText(String.valueOf(suppliyer)); 
    smoothiedescription1.setText(description);
    smoothiephoto1.setIcon(imageIcon);
  
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
         
          public void productsmoothidata2(){
    
        String sql = "Select * from  smoothiees where itemid = 2 ";
        try {
            Connection con = Dbconnection.Dbconnection();
    
    PreparedStatement ste = con.prepareStatement(sql);
    
    ResultSet rs = ste.executeQuery();
    if(rs.next()){
    String name = rs.getString(1);
    int price = rs.getInt(2);
    String type = rs.getString(3);
    String suppliyer = rs.getString(4);
    String description = rs.getString(5);
    InputStream in = rs.getBinaryStream(6);

    
    BufferedImage bufferedImage = ImageIO.read(in);
            ImageIcon imageIcon = new ImageIcon(bufferedImage);
           smoothiephoto2.setIcon(imageIcon);
    
    smoothiename2.setText(name);
    smoothietype2.setText(type);
    smoothieprice2.setText(String.valueOf(price)); 
    smoothieprice2.setText(String.valueOf(suppliyer)); 
    smoothiedescription2.setText(description);
    smoothiephoto2.setIcon(imageIcon);
  
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
           public void productsmoothidata3(){
    
        String sql = "Select * from  smoothiees where itemid = 3 ";
        try {
            Connection con = Dbconnection.Dbconnection();
    
    PreparedStatement ste = con.prepareStatement(sql);
    
    ResultSet rs = ste.executeQuery();
    if(rs.next()){
    String name = rs.getString(1);
    int price = rs.getInt(2);
    String type = rs.getString(3);
    String suppliyer = rs.getString(4);
    String description = rs.getString(5);
    InputStream in = rs.getBinaryStream(6);

    
    BufferedImage bufferedImage = ImageIO.read(in);
            ImageIcon imageIcon = new ImageIcon(bufferedImage);
           smoothiephoto3.setIcon(imageIcon);
    
    smoothiename3.setText(name);
    smoothietype3.setText(type);
    smoothieprice3.setText(String.valueOf(price)); 
    smoothieprice3.setText(String.valueOf(suppliyer)); 
    smoothiedescription3.setText(description);
    smoothiephoto3.setIcon(imageIcon);
  
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
            public void productsmoothidata4(){
    
        String sql = "Select * from  smoothiees where itemid = 4 ";
        try {
            Connection con = Dbconnection.Dbconnection();
    
    PreparedStatement ste = con.prepareStatement(sql);
    
    ResultSet rs = ste.executeQuery();
    if(rs.next()){
    String name = rs.getString(1);
    int price = rs.getInt(2);
    String type = rs.getString(3);
    String suppliyer = rs.getString(4);
    String description = rs.getString(5);
    InputStream in = rs.getBinaryStream(6);

    
    BufferedImage bufferedImage = ImageIO.read(in);
            ImageIcon imageIcon = new ImageIcon(bufferedImage);
           smoothiephoto4.setIcon(imageIcon);
    
    smoothiename4.setText(name);
    smoothietype4.setText(type);
    smoothieprice4.setText(String.valueOf(price)); 
    smoothieprice4.setText(String.valueOf(suppliyer)); 
    smoothiedescription4.setText(description);
    smoothiephoto4.setIcon(imageIcon);
  
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
             public void productsmoothidata5(){
    
        String sql = "Select * from  smoothiees where itemid = 5 ";
        try {
            Connection con = Dbconnection.Dbconnection();
    
    PreparedStatement ste = con.prepareStatement(sql);
    
    ResultSet rs = ste.executeQuery();
    if(rs.next()){
    String name = rs.getString(1);
    int price = rs.getInt(2);
    String type = rs.getString(3);
    String suppliyer = rs.getString(4);
    String description = rs.getString(5);
    InputStream in = rs.getBinaryStream(6);

    
    BufferedImage bufferedImage = ImageIO.read(in);
            ImageIcon imageIcon = new ImageIcon(bufferedImage);
           smoothiephoto5.setIcon(imageIcon);
    
    smoothiename5.setText(name);
    smoothietype5.setText(type);
    smoothieprice5.setText(String.valueOf(price)); 
    smoothieprice5.setText(String.valueOf(suppliyer)); 
    smoothiedescription5.setText(description);
    smoothiephoto5.setIcon(imageIcon);
  
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
              public void productsmoothidata6(){
    
        String sql = "Select * from  smoothiees where itemid = 6 ";
        try {
            Connection con = Dbconnection.Dbconnection();
    
    PreparedStatement ste = con.prepareStatement(sql);
    
    ResultSet rs = ste.executeQuery();
    if(rs.next()){
    String name = rs.getString(1);
    int price = rs.getInt(2);
    String type = rs.getString(3);
    String suppliyer = rs.getString(4);
    String description = rs.getString(5);
    InputStream in = rs.getBinaryStream(6);

    
    BufferedImage bufferedImage = ImageIO.read(in);
            ImageIcon imageIcon = new ImageIcon(bufferedImage);
           smoothiephoto6.setIcon(imageIcon);
    
    smoothiename6.setText(name);
    smoothietype6.setText(type);
    smoothieprice6.setText(String.valueOf(price)); 
    smoothieprice6.setText(String.valueOf(suppliyer)); 
    smoothiedescription6.setText(description);
    smoothiephoto6.setIcon(imageIcon);
  
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
               public void productsmoothidata7(){
    
        String sql = "Select * from  smoothiees where itemid = 7 ";
        try {
            Connection con = Dbconnection.Dbconnection();
    
    PreparedStatement ste = con.prepareStatement(sql);
    
    ResultSet rs = ste.executeQuery();
    if(rs.next()){
    String name = rs.getString(1);
    int price = rs.getInt(2);
    String type = rs.getString(3);
    String suppliyer = rs.getString(4);
    String description = rs.getString(5);
    InputStream in = rs.getBinaryStream(6);

    
    BufferedImage bufferedImage = ImageIO.read(in);
            ImageIcon imageIcon = new ImageIcon(bufferedImage);
           smoothiephoto7.setIcon(imageIcon);
    
    smoothiename7.setText(name);
    smoothietype7.setText(type);
    smoothieprice7.setText(String.valueOf(price)); 
    smoothieprice7.setText(String.valueOf(suppliyer)); 
    smoothiedescription7.setText(description);
    smoothiephoto7.setIcon(imageIcon);
  
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
                public void productsmoothidata8(){
    
        String sql = "Select * from  smoothiees where itemid = 8 ";
        try {
            Connection con = Dbconnection.Dbconnection();
    
    PreparedStatement ste = con.prepareStatement(sql);
    
    ResultSet rs = ste.executeQuery();
    if(rs.next()){
    String name = rs.getString(1);
    int price = rs.getInt(2);
    String type = rs.getString(3);
    String suppliyer = rs.getString(4);
    String description = rs.getString(5);
    InputStream in = rs.getBinaryStream(6);

    
    BufferedImage bufferedImage = ImageIO.read(in);
            ImageIcon imageIcon = new ImageIcon(bufferedImage);
           smoothiephoto8.setIcon(imageIcon);
    
    smoothiename8.setText(name);
    smoothietype8.setText(type);
    smoothieprice8.setText(String.valueOf(price)); 
    smoothieprice8.setText(String.valueOf(suppliyer)); 
    smoothiedescription8.setText(description);
    smoothiephoto8.setIcon(imageIcon);
  
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
                 public void productsmoothidata9(){
    
        String sql = "Select * from  smoothiees where itemid = 9 ";
        try {
            Connection con = Dbconnection.Dbconnection();
    
    PreparedStatement ste = con.prepareStatement(sql);
    
    ResultSet rs = ste.executeQuery();
    if(rs.next()){
    String name = rs.getString(1);
    int price = rs.getInt(2);
    String type = rs.getString(3);
    String suppliyer = rs.getString(4);
    String description = rs.getString(5);
    InputStream in = rs.getBinaryStream(6);

    
    BufferedImage bufferedImage = ImageIO.read(in);
            ImageIcon imageIcon = new ImageIcon(bufferedImage);
           smoothiephoto9.setIcon(imageIcon);
    
    smoothiename9.setText(name);
    smoothietype9.setText(type);
    smoothieprice9.setText(String.valueOf(price)); 
    smoothieprice9.setText(String.valueOf(suppliyer)); 
    smoothiedescription9.setText(description);
    smoothiephoto9.setIcon(imageIcon);
  
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
                  public void productsmoothidata10(){
    
        String sql = "Select * from  smoothiees where itemid = 10 ";
        try {
            Connection con = Dbconnection.Dbconnection();
    
    PreparedStatement ste = con.prepareStatement(sql);
    
    ResultSet rs = ste.executeQuery();
    if(rs.next()){
    String name = rs.getString(1);
    int price = rs.getInt(2);
    String type = rs.getString(3);
    String suppliyer = rs.getString(4);
    String description = rs.getString(5);
    InputStream in = rs.getBinaryStream(6);

    
    BufferedImage bufferedImage = ImageIO.read(in);
            ImageIcon imageIcon = new ImageIcon(bufferedImage);
           smoothiephoto10.setIcon(imageIcon);
    
    smoothiename10.setText(name);
    smoothietype10.setText(type);
    smoothieprice10.setText(String.valueOf(price)); 
    smoothieprice10.setText(String.valueOf(suppliyer)); 
    smoothiedescription10.setText(description);
    smoothiephoto10.setIcon(imageIcon);
  
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
                   public void productsmoothidata11(){
    
        String sql = "Select * from  smoothiees where itemid = 11 ";
        try {
            Connection con = Dbconnection.Dbconnection();
    
    PreparedStatement ste = con.prepareStatement(sql);
    
    ResultSet rs = ste.executeQuery();
    if(rs.next()){
    String name = rs.getString(1);
    int price = rs.getInt(2);
    String type = rs.getString(3);
    String suppliyer = rs.getString(4);
    String description = rs.getString(5);
    InputStream in = rs.getBinaryStream(6);

    
    BufferedImage bufferedImage = ImageIO.read(in);
            ImageIcon imageIcon = new ImageIcon(bufferedImage);
           smoothiephoto11.setIcon(imageIcon);
    
    smoothiename11.setText(name);
    smoothietype11.setText(type);
    smoothieprice11.setText(String.valueOf(price)); 
    smoothieprice11.setText(String.valueOf(suppliyer)); 
    smoothiedescription11.setText(description);
    smoothiephoto11.setIcon(imageIcon);
  
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
                    public void productsmoothidata12(){
    
        String sql = "Select * from  smoothiees where itemid = 12 ";
        try {
            Connection con = Dbconnection.Dbconnection();
    
    PreparedStatement ste = con.prepareStatement(sql);
    
    ResultSet rs = ste.executeQuery();
    if(rs.next()){
    String name = rs.getString(1);
    int price = rs.getInt(2);
    String type = rs.getString(3);
    String suppliyer = rs.getString(4);
    String description = rs.getString(5);
    InputStream in = rs.getBinaryStream(6);

    
    BufferedImage bufferedImage = ImageIO.read(in);
            ImageIcon imageIcon = new ImageIcon(bufferedImage);
           smoothiephoto12.setIcon(imageIcon);
    
    smoothiename12.setText(name);
    smoothietype12.setText(type);
    smoothieprice12.setText(String.valueOf(price)); 
    smoothieprice12.setText(String.valueOf(suppliyer)); 
    smoothiedescription12.setText(description);
    smoothiephoto12.setIcon(imageIcon);
  
    }
        } catch (Exception e) {
            System.out.println(e);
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
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton16 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        Spannel1 = new javax.swing.JPanel();
        jLabel413 = new javax.swing.JLabel();
        jLabel412 = new javax.swing.JLabel();
        jLabel411 = new javax.swing.JLabel();
        jLabel410 = new javax.swing.JLabel();
        jLabel409 = new javax.swing.JLabel();
        smoothiename1 = new javax.swing.JLabel();
        smoothietype1 = new javax.swing.JLabel();
        smoothieprice1 = new javax.swing.JLabel();
        smoothiesupplyer1 = new javax.swing.JLabel();
        smoothiedescription1 = new javax.swing.JLabel();
        smoothiephoto1 = new javax.swing.JLabel();
        smoothiephoto2 = new javax.swing.JLabel();
        jLabel419 = new javax.swing.JLabel();
        jLabel418 = new javax.swing.JLabel();
        jLabel417 = new javax.swing.JLabel();
        jLabel416 = new javax.swing.JLabel();
        jLabel415 = new javax.swing.JLabel();
        smoothiename2 = new javax.swing.JLabel();
        smoothietype2 = new javax.swing.JLabel();
        smoothieprice2 = new javax.swing.JLabel();
        smoothiesupplyer2 = new javax.swing.JLabel();
        smoothiedescription2 = new javax.swing.JLabel();
        smoothiephoto3 = new javax.swing.JLabel();
        jLabel425 = new javax.swing.JLabel();
        jLabel424 = new javax.swing.JLabel();
        jLabel423 = new javax.swing.JLabel();
        jLabel422 = new javax.swing.JLabel();
        jLabel421 = new javax.swing.JLabel();
        smoothiename3 = new javax.swing.JLabel();
        smoothietype3 = new javax.swing.JLabel();
        smoothieprice3 = new javax.swing.JLabel();
        smoothiesupplyer3 = new javax.swing.JLabel();
        smoothiedescription3 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jButton8 = new javax.swing.JButton();
        Spannel2 = new javax.swing.JPanel();
        smoothiephoto4 = new javax.swing.JLabel();
        jLabel431 = new javax.swing.JLabel();
        jLabel430 = new javax.swing.JLabel();
        jLabel429 = new javax.swing.JLabel();
        jLabel428 = new javax.swing.JLabel();
        jLabel427 = new javax.swing.JLabel();
        smoothiename4 = new javax.swing.JLabel();
        smoothietype4 = new javax.swing.JLabel();
        smoothieprice4 = new javax.swing.JLabel();
        smoothiesupplyer4 = new javax.swing.JLabel();
        smoothiedescription4 = new javax.swing.JLabel();
        smoothiephoto5 = new javax.swing.JLabel();
        jLabel437 = new javax.swing.JLabel();
        jLabel436 = new javax.swing.JLabel();
        jLabel435 = new javax.swing.JLabel();
        jLabel434 = new javax.swing.JLabel();
        jLabel433 = new javax.swing.JLabel();
        smoothiename5 = new javax.swing.JLabel();
        smoothietype5 = new javax.swing.JLabel();
        smoothieprice5 = new javax.swing.JLabel();
        smoothiesupplyer5 = new javax.swing.JLabel();
        smoothiedescription5 = new javax.swing.JLabel();
        smoothiephoto6 = new javax.swing.JLabel();
        jLabel443 = new javax.swing.JLabel();
        jLabel442 = new javax.swing.JLabel();
        jLabel441 = new javax.swing.JLabel();
        jLabel440 = new javax.swing.JLabel();
        jLabel439 = new javax.swing.JLabel();
        smoothiename6 = new javax.swing.JLabel();
        smoothietype6 = new javax.swing.JLabel();
        smoothieprice6 = new javax.swing.JLabel();
        smoothiesupplyer6 = new javax.swing.JLabel();
        smoothiedescription6 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jButton9 = new javax.swing.JButton();
        jButton10 = new javax.swing.JButton();
        Spannel3 = new javax.swing.JPanel();
        smoothiephoto7 = new javax.swing.JLabel();
        jLabel449 = new javax.swing.JLabel();
        jLabel448 = new javax.swing.JLabel();
        jLabel447 = new javax.swing.JLabel();
        jLabel446 = new javax.swing.JLabel();
        jLabel445 = new javax.swing.JLabel();
        smoothiename7 = new javax.swing.JLabel();
        smoothietype7 = new javax.swing.JLabel();
        smoothieprice7 = new javax.swing.JLabel();
        smoothiesupplyer7 = new javax.swing.JLabel();
        smoothiedescription7 = new javax.swing.JLabel();
        smoothiephoto8 = new javax.swing.JLabel();
        jLabel455 = new javax.swing.JLabel();
        jLabel454 = new javax.swing.JLabel();
        jLabel453 = new javax.swing.JLabel();
        jLabel452 = new javax.swing.JLabel();
        jLabel451 = new javax.swing.JLabel();
        smoothiename8 = new javax.swing.JLabel();
        smoothietype8 = new javax.swing.JLabel();
        smoothieprice8 = new javax.swing.JLabel();
        smoothiesupplyer8 = new javax.swing.JLabel();
        smoothiedescription8 = new javax.swing.JLabel();
        smoothiephoto9 = new javax.swing.JLabel();
        jLabel461 = new javax.swing.JLabel();
        jLabel460 = new javax.swing.JLabel();
        jLabel459 = new javax.swing.JLabel();
        jLabel458 = new javax.swing.JLabel();
        jLabel457 = new javax.swing.JLabel();
        smoothiename9 = new javax.swing.JLabel();
        smoothietype9 = new javax.swing.JLabel();
        smoothieprice9 = new javax.swing.JLabel();
        smoothiesupplyer9 = new javax.swing.JLabel();
        smoothiedescription9 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jButton11 = new javax.swing.JButton();
        jButton12 = new javax.swing.JButton();
        Spannel4 = new javax.swing.JPanel();
        smoothiephoto10 = new javax.swing.JLabel();
        jLabel467 = new javax.swing.JLabel();
        jLabel466 = new javax.swing.JLabel();
        jLabel465 = new javax.swing.JLabel();
        jLabel464 = new javax.swing.JLabel();
        jLabel462 = new javax.swing.JLabel();
        smoothiename10 = new javax.swing.JLabel();
        smoothietype10 = new javax.swing.JLabel();
        smoothieprice10 = new javax.swing.JLabel();
        smoothiesupplyer10 = new javax.swing.JLabel();
        smoothiedescription10 = new javax.swing.JLabel();
        smoothiephoto11 = new javax.swing.JLabel();
        jLabel473 = new javax.swing.JLabel();
        jLabel472 = new javax.swing.JLabel();
        jLabel471 = new javax.swing.JLabel();
        jLabel470 = new javax.swing.JLabel();
        jLabel469 = new javax.swing.JLabel();
        smoothiedescription11 = new javax.swing.JLabel();
        smoothiesupplyer11 = new javax.swing.JLabel();
        smoothieprice11 = new javax.swing.JLabel();
        smoothietype11 = new javax.swing.JLabel();
        smoothiename11 = new javax.swing.JLabel();
        smoothiephoto12 = new javax.swing.JLabel();
        jLabel479 = new javax.swing.JLabel();
        jLabel478 = new javax.swing.JLabel();
        jLabel477 = new javax.swing.JLabel();
        jLabel476 = new javax.swing.JLabel();
        jLabel475 = new javax.swing.JLabel();
        smoothiename12 = new javax.swing.JLabel();
        smoothietype12 = new javax.swing.JLabel();
        smoothieprice12 = new javax.swing.JLabel();
        smoothiesupplyer12 = new javax.swing.JLabel();
        smoothiedescription12 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jButton13 = new javax.swing.JButton();
        jButton14 = new javax.swing.JButton();
        Spannel5 = new javax.swing.JPanel();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        jButton15 = new javax.swing.JButton();
        refreshbtn = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Smoothies/Smoothies assets/smoothies buttons/dashbrdbtn.png"))); // NOI18N
        jButton1.setBorder(null);
        jButton1.setBorderPainted(false);
        jButton1.setContentAreaFilled(false);
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 310, -1, -1));

        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Smoothies/Smoothies assets/smoothies buttons/registerbtn.png"))); // NOI18N
        jButton2.setBorder(null);
        jButton2.setBorderPainted(false);
        jButton2.setContentAreaFilled(false);
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 450, -1, -1));

        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Smoothies/Smoothies assets/smoothies buttons/updatebtn.png"))); // NOI18N
        jButton3.setBorder(null);
        jButton3.setBorderPainted(false);
        jButton3.setContentAreaFilled(false);
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 510, -1, -1));

        jButton4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Smoothies/Smoothies assets/smoothies buttons/deletebtn.png"))); // NOI18N
        jButton4.setBorder(null);
        jButton4.setBorderPainted(false);
        jButton4.setContentAreaFilled(false);
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 570, -1, -1));

        jButton16.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/menu/Menu Buttons/closebutton.png"))); // NOI18N
        jButton16.setBorder(null);
        jButton16.setBorderPainted(false);
        jButton16.setContentAreaFilled(false);
        jButton16.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton16ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton16, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 690, -1, -1));

        jPanel2.setLayout(new java.awt.CardLayout());

        Spannel1.setBackground(new java.awt.Color(255, 255, 255));
        Spannel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel413.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel413.setText("PRODUCT NAME");
        Spannel1.add(jLabel413, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 110, -1, -1));

        jLabel412.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel412.setText("TYPE");
        Spannel1.add(jLabel412, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 140, -1, -1));

        jLabel411.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel411.setText("PRICE");
        Spannel1.add(jLabel411, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 170, -1, -1));

        jLabel410.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel410.setText("SUPPLIER");
        Spannel1.add(jLabel410, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 200, -1, -1));

        jLabel409.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel409.setText("DESCRIPTION");
        Spannel1.add(jLabel409, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 230, -1, -1));

        smoothiename1.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothiename1.setText("PRODUCT NAME");
        Spannel1.add(smoothiename1, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 110, -1, -1));

        smoothietype1.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothietype1.setText("TYPE");
        Spannel1.add(smoothietype1, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 140, -1, -1));

        smoothieprice1.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothieprice1.setText("PRICE");
        Spannel1.add(smoothieprice1, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 170, -1, -1));

        smoothiesupplyer1.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothiesupplyer1.setText("SUPPLIER");
        Spannel1.add(smoothiesupplyer1, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 200, -1, -1));

        smoothiedescription1.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothiedescription1.setText("DESCRIPTION");
        smoothiedescription1.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        Spannel1.add(smoothiedescription1, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 230, 530, 90));
        Spannel1.add(smoothiephoto1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 100, 240, 250));
        Spannel1.add(smoothiephoto2, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 380, 240, 250));

        jLabel419.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel419.setText("PRODUCT NAME");
        Spannel1.add(jLabel419, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 410, -1, -1));

        jLabel418.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel418.setText("TYPE");
        Spannel1.add(jLabel418, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 440, -1, -1));

        jLabel417.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel417.setText("PRICE");
        Spannel1.add(jLabel417, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 470, -1, -1));

        jLabel416.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel416.setText("SUPPLIER");
        Spannel1.add(jLabel416, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 500, -1, -1));

        jLabel415.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel415.setText("DESCRIPTION");
        Spannel1.add(jLabel415, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 530, -1, -1));

        smoothiename2.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothiename2.setText("PRODUCT NAME");
        Spannel1.add(smoothiename2, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 410, -1, -1));

        smoothietype2.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothietype2.setText("TYPE");
        Spannel1.add(smoothietype2, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 440, -1, -1));

        smoothieprice2.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothieprice2.setText("PRICE");
        Spannel1.add(smoothieprice2, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 470, -1, -1));

        smoothiesupplyer2.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothiesupplyer2.setText("SUPPLIER");
        Spannel1.add(smoothiesupplyer2, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 500, -1, -1));

        smoothiedescription2.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothiedescription2.setText("DESCRIPTION");
        smoothiedescription2.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        Spannel1.add(smoothiedescription2, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 530, 530, 90));
        Spannel1.add(smoothiephoto3, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 660, 240, 250));

        jLabel425.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel425.setText("PRODUCT NAME");
        Spannel1.add(jLabel425, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 690, -1, -1));

        jLabel424.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel424.setText("TYPE");
        Spannel1.add(jLabel424, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 720, -1, -1));

        jLabel423.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel423.setText("PRICE");
        Spannel1.add(jLabel423, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 750, -1, -1));

        jLabel422.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel422.setText("SUPPLIER");
        Spannel1.add(jLabel422, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 780, -1, -1));

        jLabel421.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel421.setText("DESCRIPTION");
        Spannel1.add(jLabel421, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 810, -1, -1));

        smoothiename3.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothiename3.setText("PRODUCT NAME");
        Spannel1.add(smoothiename3, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 690, -1, -1));

        smoothietype3.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothietype3.setText("TYPE");
        Spannel1.add(smoothietype3, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 720, -1, -1));

        smoothieprice3.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothieprice3.setText("PRICE");
        Spannel1.add(smoothieprice3, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 750, -1, -1));

        smoothiesupplyer3.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothiesupplyer3.setText("SUPPLIER");
        Spannel1.add(smoothiesupplyer3, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 780, -1, -1));

        smoothiedescription3.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothiedescription3.setText("DESCRIPTION");
        smoothiedescription3.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        Spannel1.add(smoothiedescription3, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 810, 530, 90));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Smoothies/Smoothies assets/Smoothies images/Item details bar.png"))); // NOI18N
        Spannel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 660, -1, -1));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Smoothies/Smoothies assets/Smoothies images/Item details bar.png"))); // NOI18N
        Spannel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 100, -1, -1));

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Smoothies/Smoothies assets/Smoothies images/Item details bar.png"))); // NOI18N
        Spannel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 380, -1, -1));

        jLabel7.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel7.setText("SMOOTHIES");
        Spannel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 40, -1, -1));

        jLabel8.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel8.setText("1");
        Spannel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(1020, 40, -1, -1));

        jButton8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Smoothies/Smoothies assets/smoothies buttons/nextbtn.png"))); // NOI18N
        jButton8.setBorder(null);
        jButton8.setBorderPainted(false);
        jButton8.setContentAreaFilled(false);
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });
        Spannel1.add(jButton8, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 970, -1, -1));

        jPanel2.add(Spannel1, "card5");

        Spannel2.setBackground(new java.awt.Color(255, 255, 255));
        Spannel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        Spannel2.add(smoothiephoto4, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 100, 240, 250));

        jLabel431.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel431.setText("PRODUCT NAME");
        Spannel2.add(jLabel431, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 120, -1, -1));

        jLabel430.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel430.setText("TYPE");
        Spannel2.add(jLabel430, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 150, -1, -1));

        jLabel429.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel429.setText("PRICE");
        Spannel2.add(jLabel429, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 180, -1, -1));

        jLabel428.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel428.setText("SUPPLIER");
        Spannel2.add(jLabel428, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 210, -1, -1));

        jLabel427.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel427.setText("DESCRIPTION");
        Spannel2.add(jLabel427, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 240, -1, -1));

        smoothiename4.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothiename4.setText("PRODUCT NAME");
        Spannel2.add(smoothiename4, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 120, -1, -1));

        smoothietype4.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothietype4.setText("TYPE");
        Spannel2.add(smoothietype4, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 150, -1, -1));

        smoothieprice4.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothieprice4.setText("PRICE");
        Spannel2.add(smoothieprice4, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 180, -1, -1));

        smoothiesupplyer4.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothiesupplyer4.setText("SUPPLIER");
        Spannel2.add(smoothiesupplyer4, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 210, -1, -1));

        smoothiedescription4.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothiedescription4.setText("DESCRIPTION");
        smoothiedescription4.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        Spannel2.add(smoothiedescription4, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 240, 530, 90));
        Spannel2.add(smoothiephoto5, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 380, 240, 250));

        jLabel437.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel437.setText("PRODUCT NAME");
        Spannel2.add(jLabel437, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 410, -1, -1));

        jLabel436.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel436.setText("TYPE");
        Spannel2.add(jLabel436, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 440, -1, -1));

        jLabel435.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel435.setText("PRICE");
        Spannel2.add(jLabel435, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 470, -1, -1));

        jLabel434.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel434.setText("SUPPLIER");
        Spannel2.add(jLabel434, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 500, -1, -1));

        jLabel433.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel433.setText("DESCRIPTION");
        Spannel2.add(jLabel433, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 530, -1, -1));

        smoothiename5.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothiename5.setText("PRODUCT NAME");
        Spannel2.add(smoothiename5, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 410, -1, -1));

        smoothietype5.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothietype5.setText("TYPE");
        Spannel2.add(smoothietype5, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 440, -1, -1));

        smoothieprice5.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothieprice5.setText("PRICE");
        Spannel2.add(smoothieprice5, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 470, -1, -1));

        smoothiesupplyer5.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothiesupplyer5.setText("SUPPLIER");
        Spannel2.add(smoothiesupplyer5, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 500, -1, -1));

        smoothiedescription5.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothiedescription5.setText("DESCRIPTION");
        smoothiedescription5.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        Spannel2.add(smoothiedescription5, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 530, 530, 90));
        Spannel2.add(smoothiephoto6, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 660, 240, 250));

        jLabel443.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel443.setText("PRODUCT NAME");
        Spannel2.add(jLabel443, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 690, -1, -1));

        jLabel442.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel442.setText("TYPE");
        Spannel2.add(jLabel442, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 720, -1, -1));

        jLabel441.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel441.setText("PRICE");
        Spannel2.add(jLabel441, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 750, -1, -1));

        jLabel440.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel440.setText("SUPPLIER");
        Spannel2.add(jLabel440, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 780, -1, -1));

        jLabel439.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel439.setText("DESCRIPTION");
        Spannel2.add(jLabel439, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 810, -1, -1));

        smoothiename6.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothiename6.setText("PRODUCT NAME");
        Spannel2.add(smoothiename6, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 690, -1, -1));

        smoothietype6.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothietype6.setText("TYPE");
        Spannel2.add(smoothietype6, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 720, -1, -1));

        smoothieprice6.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothieprice6.setText("PRICE");
        Spannel2.add(smoothieprice6, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 750, -1, -1));

        smoothiesupplyer6.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothiesupplyer6.setText("SUPPLIER");
        Spannel2.add(smoothiesupplyer6, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 780, -1, -1));

        smoothiedescription6.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothiedescription6.setText("DESCRIPTION");
        smoothiedescription6.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        Spannel2.add(smoothiedescription6, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 810, 530, 90));

        jLabel9.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel9.setText("SMOOTHIES");
        Spannel2.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 40, -1, -1));

        jLabel10.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel10.setText("2");
        Spannel2.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(1020, 40, -1, -1));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Smoothies/Smoothies assets/Smoothies images/Item details bar.png"))); // NOI18N
        Spannel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 100, -1, -1));

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Smoothies/Smoothies assets/Smoothies images/Item details bar.png"))); // NOI18N
        Spannel2.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 380, -1, -1));

        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Smoothies/Smoothies assets/Smoothies images/Item details bar.png"))); // NOI18N
        Spannel2.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 660, -1, -1));

        jButton9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Smoothies/Smoothies assets/smoothies buttons/backbtn.png"))); // NOI18N
        jButton9.setBorder(null);
        jButton9.setBorderPainted(false);
        jButton9.setContentAreaFilled(false);
        jButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton9ActionPerformed(evt);
            }
        });
        Spannel2.add(jButton9, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 970, -1, -1));

        jButton10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Smoothies/Smoothies assets/smoothies buttons/nextbtn.png"))); // NOI18N
        jButton10.setBorder(null);
        jButton10.setBorderPainted(false);
        jButton10.setContentAreaFilled(false);
        jButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton10ActionPerformed(evt);
            }
        });
        Spannel2.add(jButton10, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 970, -1, -1));

        jPanel2.add(Spannel2, "card4");

        Spannel3.setBackground(new java.awt.Color(255, 255, 255));
        Spannel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        Spannel3.add(smoothiephoto7, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 100, 240, 250));

        jLabel449.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel449.setText("PRODUCT NAME");
        Spannel3.add(jLabel449, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 120, -1, -1));

        jLabel448.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel448.setText("TYPE");
        Spannel3.add(jLabel448, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 150, -1, -1));

        jLabel447.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel447.setText("PRICE");
        Spannel3.add(jLabel447, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 180, -1, -1));

        jLabel446.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel446.setText("SUPPLIER");
        Spannel3.add(jLabel446, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 210, -1, -1));

        jLabel445.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel445.setText("DESCRIPTION");
        Spannel3.add(jLabel445, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 240, -1, -1));

        smoothiename7.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothiename7.setText("PRODUCT NAME");
        Spannel3.add(smoothiename7, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 120, -1, -1));

        smoothietype7.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothietype7.setText("TYPE");
        Spannel3.add(smoothietype7, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 150, -1, -1));

        smoothieprice7.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothieprice7.setText("PRICE");
        Spannel3.add(smoothieprice7, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 180, -1, -1));

        smoothiesupplyer7.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothiesupplyer7.setText("SUPPLIER");
        Spannel3.add(smoothiesupplyer7, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 210, -1, -1));

        smoothiedescription7.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothiedescription7.setText("DESCRIPTION");
        smoothiedescription7.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        Spannel3.add(smoothiedescription7, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 240, 530, 90));
        Spannel3.add(smoothiephoto8, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 370, 240, 250));

        jLabel455.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel455.setText("PRODUCT NAME");
        Spannel3.add(jLabel455, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 410, -1, -1));

        jLabel454.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel454.setText("TYPE");
        Spannel3.add(jLabel454, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 440, -1, -1));

        jLabel453.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel453.setText("PRICE");
        Spannel3.add(jLabel453, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 470, -1, -1));

        jLabel452.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel452.setText("SUPPLIER");
        Spannel3.add(jLabel452, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 500, -1, -1));

        jLabel451.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel451.setText("DESCRIPTION");
        Spannel3.add(jLabel451, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 530, -1, -1));

        smoothiename8.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothiename8.setText("PRODUCT NAME");
        Spannel3.add(smoothiename8, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 410, -1, -1));

        smoothietype8.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothietype8.setText("TYPE");
        Spannel3.add(smoothietype8, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 440, -1, -1));

        smoothieprice8.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothieprice8.setText("PRICE");
        Spannel3.add(smoothieprice8, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 470, -1, -1));

        smoothiesupplyer8.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothiesupplyer8.setText("SUPPLIER");
        Spannel3.add(smoothiesupplyer8, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 500, -1, -1));

        smoothiedescription8.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothiedescription8.setText("DESCRIPTION");
        smoothiedescription8.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        Spannel3.add(smoothiedescription8, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 530, 530, 90));
        Spannel3.add(smoothiephoto9, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 650, 240, 250));

        jLabel461.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel461.setText("PRODUCT NAME");
        Spannel3.add(jLabel461, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 690, -1, -1));

        jLabel460.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel460.setText("TYPE");
        Spannel3.add(jLabel460, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 720, -1, -1));

        jLabel459.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel459.setText("PRICE");
        Spannel3.add(jLabel459, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 750, -1, -1));

        jLabel458.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel458.setText("SUPPLIER");
        Spannel3.add(jLabel458, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 780, -1, -1));

        jLabel457.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel457.setText("DESCRIPTION");
        Spannel3.add(jLabel457, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 810, -1, -1));

        smoothiename9.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothiename9.setText("PRODUCT NAME");
        Spannel3.add(smoothiename9, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 690, -1, -1));

        smoothietype9.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothietype9.setText("TYPE");
        Spannel3.add(smoothietype9, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 720, -1, -1));

        smoothieprice9.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothieprice9.setText("PRICE");
        Spannel3.add(smoothieprice9, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 750, -1, -1));

        smoothiesupplyer9.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothiesupplyer9.setText("SUPPLIER");
        Spannel3.add(smoothiesupplyer9, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 780, -1, -1));

        smoothiedescription9.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothiedescription9.setText("DESCRIPTION");
        smoothiedescription9.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        Spannel3.add(smoothiedescription9, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 810, 530, 90));

        jLabel13.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel13.setText("SMOOTHIES");
        Spannel3.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 40, -1, -1));

        jLabel14.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel14.setText("3");
        Spannel3.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(1020, 40, -1, -1));

        jLabel15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Smoothies/Smoothies assets/Smoothies images/Item details bar.png"))); // NOI18N
        Spannel3.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 100, -1, -1));

        jLabel16.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Smoothies/Smoothies assets/Smoothies images/Item details bar.png"))); // NOI18N
        Spannel3.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 380, -1, -1));

        jLabel17.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Smoothies/Smoothies assets/Smoothies images/Item details bar.png"))); // NOI18N
        Spannel3.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 660, -1, -1));

        jButton11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Smoothies/Smoothies assets/smoothies buttons/backbtn.png"))); // NOI18N
        jButton11.setBorder(null);
        jButton11.setBorderPainted(false);
        jButton11.setContentAreaFilled(false);
        jButton11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton11ActionPerformed(evt);
            }
        });
        Spannel3.add(jButton11, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 970, -1, -1));

        jButton12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Smoothies/Smoothies assets/smoothies buttons/nextbtn.png"))); // NOI18N
        jButton12.setBorder(null);
        jButton12.setBorderPainted(false);
        jButton12.setContentAreaFilled(false);
        jButton12.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton12ActionPerformed(evt);
            }
        });
        Spannel3.add(jButton12, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 970, -1, -1));

        jPanel2.add(Spannel3, "card3");

        Spannel4.setBackground(new java.awt.Color(255, 255, 255));
        Spannel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        Spannel4.add(smoothiephoto10, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 100, 240, 250));

        jLabel467.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel467.setText("PRODUCT NAME");
        Spannel4.add(jLabel467, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 120, -1, -1));

        jLabel466.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel466.setText("TYPE");
        Spannel4.add(jLabel466, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 150, -1, -1));

        jLabel465.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel465.setText("PRICE");
        Spannel4.add(jLabel465, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 180, -1, -1));

        jLabel464.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel464.setText("SUPPLIER");
        Spannel4.add(jLabel464, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 210, -1, -1));

        jLabel462.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel462.setText("DESCRIPTION");
        Spannel4.add(jLabel462, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 240, -1, -1));

        smoothiename10.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothiename10.setText("PRODUCT NAME");
        Spannel4.add(smoothiename10, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 120, -1, -1));

        smoothietype10.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothietype10.setText("TYPE");
        Spannel4.add(smoothietype10, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 150, -1, -1));

        smoothieprice10.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothieprice10.setText("PRICE");
        Spannel4.add(smoothieprice10, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 180, -1, -1));

        smoothiesupplyer10.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothiesupplyer10.setText("SUPPLIER");
        Spannel4.add(smoothiesupplyer10, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 210, -1, -1));

        smoothiedescription10.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothiedescription10.setText("DESCRIPTION");
        smoothiedescription10.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        Spannel4.add(smoothiedescription10, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 240, 530, 90));
        Spannel4.add(smoothiephoto11, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 380, 240, 250));

        jLabel473.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel473.setText("PRODUCT NAME");
        Spannel4.add(jLabel473, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 400, -1, -1));

        jLabel472.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel472.setText("TYPE");
        Spannel4.add(jLabel472, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 430, -1, -1));

        jLabel471.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel471.setText("PRICE");
        Spannel4.add(jLabel471, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 460, -1, -1));

        jLabel470.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel470.setText("SUPPLIER");
        Spannel4.add(jLabel470, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 490, -1, -1));

        jLabel469.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel469.setText("DESCRIPTION");
        Spannel4.add(jLabel469, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 520, -1, -1));

        smoothiedescription11.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothiedescription11.setText("DESCRIPTION");
        smoothiedescription11.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        Spannel4.add(smoothiedescription11, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 520, 530, 90));

        smoothiesupplyer11.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothiesupplyer11.setText("SUPPLIER");
        Spannel4.add(smoothiesupplyer11, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 490, -1, -1));

        smoothieprice11.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothieprice11.setText("PRICE");
        Spannel4.add(smoothieprice11, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 460, -1, -1));

        smoothietype11.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothietype11.setText("TYPE");
        Spannel4.add(smoothietype11, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 430, -1, -1));

        smoothiename11.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothiename11.setText("PRODUCT NAME");
        Spannel4.add(smoothiename11, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 400, -1, -1));
        Spannel4.add(smoothiephoto12, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 650, 240, 250));

        jLabel479.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel479.setText("PRODUCT NAME");
        Spannel4.add(jLabel479, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 680, -1, -1));

        jLabel478.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel478.setText("TYPE");
        Spannel4.add(jLabel478, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 710, -1, -1));

        jLabel477.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel477.setText("PRICE");
        Spannel4.add(jLabel477, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 740, -1, -1));

        jLabel476.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel476.setText("SUPPLIER");
        Spannel4.add(jLabel476, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 770, -1, -1));

        jLabel475.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel475.setText("DESCRIPTION");
        Spannel4.add(jLabel475, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 800, -1, -1));

        smoothiename12.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothiename12.setText("PRODUCT NAME");
        Spannel4.add(smoothiename12, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 680, -1, -1));

        smoothietype12.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothietype12.setText("TYPE");
        Spannel4.add(smoothietype12, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 710, -1, -1));

        smoothieprice12.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothieprice12.setText("PRICE");
        Spannel4.add(smoothieprice12, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 740, -1, -1));

        smoothiesupplyer12.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothiesupplyer12.setText("SUPPLIER");
        Spannel4.add(smoothiesupplyer12, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 770, -1, -1));

        smoothiedescription12.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        smoothiedescription12.setText("DESCRIPTION");
        smoothiedescription12.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        Spannel4.add(smoothiedescription12, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 800, 530, 90));

        jLabel18.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel18.setText("SMOOTHIES");
        Spannel4.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 40, -1, -1));

        jLabel19.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel19.setText("4");
        Spannel4.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(1020, 40, -1, -1));

        jLabel20.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Smoothies/Smoothies assets/Smoothies images/Item details bar.png"))); // NOI18N
        Spannel4.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 100, -1, -1));

        jLabel21.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Smoothies/Smoothies assets/Smoothies images/Item details bar.png"))); // NOI18N
        Spannel4.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 380, -1, -1));

        jLabel22.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Smoothies/Smoothies assets/Smoothies images/Item details bar.png"))); // NOI18N
        Spannel4.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 660, -1, -1));

        jButton13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Smoothies/Smoothies assets/smoothies buttons/backbtn.png"))); // NOI18N
        jButton13.setBorder(null);
        jButton13.setBorderPainted(false);
        jButton13.setContentAreaFilled(false);
        jButton13.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton13ActionPerformed(evt);
            }
        });
        Spannel4.add(jButton13, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 970, -1, -1));

        jButton14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Smoothies/Smoothies assets/smoothies buttons/nextbtn.png"))); // NOI18N
        jButton14.setBorder(null);
        jButton14.setBorderPainted(false);
        jButton14.setContentAreaFilled(false);
        jButton14.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton14ActionPerformed(evt);
            }
        });
        Spannel4.add(jButton14, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 970, -1, -1));

        jPanel2.add(Spannel4, "card2");

        Spannel5.setBackground(new java.awt.Color(255, 255, 255));
        Spannel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel23.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel23.setText("SMOOTHIES");
        Spannel5.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 40, -1, -1));

        jLabel24.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel24.setText("5");
        Spannel5.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(1020, 40, -1, -1));

        jLabel25.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Smoothies/Smoothies assets/Smoothies images/Item details bar.png"))); // NOI18N
        Spannel5.add(jLabel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 100, -1, -1));

        jLabel26.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Smoothies/Smoothies assets/Smoothies images/Item details bar.png"))); // NOI18N
        Spannel5.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 380, -1, -1));

        jLabel27.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Smoothies/Smoothies assets/Smoothies images/Item details bar.png"))); // NOI18N
        Spannel5.add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 660, -1, -1));

        jButton15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Smoothies/Smoothies assets/smoothies buttons/backbtn.png"))); // NOI18N
        jButton15.setBorder(null);
        jButton15.setBorderPainted(false);
        jButton15.setContentAreaFilled(false);
        jButton15.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton15ActionPerformed(evt);
            }
        });
        Spannel5.add(jButton15, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 970, -1, -1));

        jPanel2.add(Spannel5, "card6");

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, -10, 1100, 1040));

        refreshbtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manaage_Employee_Screen/Manage_emp_Assets/buttons/refresh-data 1.png"))); // NOI18N
        refreshbtn.setBorder(null);
        refreshbtn.setBorderPainted(false);
        refreshbtn.setContentAreaFilled(false);
        refreshbtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        refreshbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                refreshbtnActionPerformed(evt);
            }
        });
        jPanel1.add(refreshbtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 800, -1, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Smoothies/Smoothies assets/Smoothies images/All_background.png"))); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
         Emp_dash edash = new  Emp_dash ();
        edash.setVisible(true);
        this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        E_Smoothie_reg mkreg = new  E_Smoothie_reg ();
        mkreg.setVisible(true);
        this.dispose();
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        E_Smoothie_update mkup = new E_Smoothie_update ();
        mkup.setVisible(true);
        this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        E_Smoothie_del mkdel = new E_Smoothie_del() ;
        mkdel.setVisible(true);
        this.dispose();
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton16ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton16ActionPerformed

        int response = JOptionPane.showConfirmDialog(null, "Are You Sure To Close The Application?", "Confirm",
            JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (response == JOptionPane.YES_OPTION) {

            System.exit(0);

        }else if (response == JOptionPane.NO_OPTION) {

        }else{}
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton16ActionPerformed

    private void refreshbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_refreshbtnActionPerformed
        int response = JOptionPane.showConfirmDialog(null, "Are You Sure To Refresh The Application?", "Confirm",
            JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (response == JOptionPane.YES_OPTION) {

            dbresetssmoothiees();

        }else if (response == JOptionPane.NO_OPTION) {

        }else{}
        // TODO add your handling code here:
    }//GEN-LAST:event_refreshbtnActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
Spannel1.setVisible(false); 
Spannel2.setVisible(true);  
Spannel3.setVisible(false);  
Spannel4.setVisible(false);  
Spannel5.setVisible(false);          // TODO add your handling code here:
    }//GEN-LAST:event_jButton8ActionPerformed

    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton10ActionPerformed
Spannel1.setVisible(false); 
Spannel2.setVisible(false);  
Spannel3.setVisible(true);  
Spannel4.setVisible(false);  
Spannel5.setVisible(false);         // TODO add your handling code here:
    }//GEN-LAST:event_jButton10ActionPerformed

    private void jButton12ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton12ActionPerformed
Spannel1.setVisible(false); 
Spannel2.setVisible(false);  
Spannel3.setVisible(false);  
Spannel4.setVisible(true);  
Spannel5.setVisible(false);        // TODO add your handling code here:
    }//GEN-LAST:event_jButton12ActionPerformed

    private void jButton14ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton14ActionPerformed
Spannel1.setVisible(false); 
Spannel2.setVisible(false);  
Spannel3.setVisible(false);  
Spannel4.setVisible(false);  
Spannel5.setVisible(true);        // TODO add your handling code here:
    }//GEN-LAST:event_jButton14ActionPerformed

    private void jButton15ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton15ActionPerformed
Spannel1.setVisible(false); 
Spannel2.setVisible(false);  
Spannel3.setVisible(false);  
Spannel4.setVisible(true);  
Spannel5.setVisible(false);          // TODO add your handling code here:
    }//GEN-LAST:event_jButton15ActionPerformed

    private void jButton13ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton13ActionPerformed
Spannel1.setVisible(false); 
Spannel2.setVisible(false);  
Spannel3.setVisible(true);  
Spannel4.setVisible(false);  
Spannel5.setVisible(false);         // TODO add your handling code here:
    }//GEN-LAST:event_jButton13ActionPerformed

    private void jButton11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton11ActionPerformed
Spannel1.setVisible(true); 
Spannel2.setVisible(false);  
Spannel3.setVisible(false);  
Spannel4.setVisible(false);  
Spannel5.setVisible(false);           // TODO add your handling code here:
    }//GEN-LAST:event_jButton11ActionPerformed

    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton9ActionPerformed
Spannel1.setVisible(false); 
Spannel2.setVisible(true);  
Spannel3.setVisible(false);  
Spannel4.setVisible(false);  
Spannel5.setVisible(false);        // TODO add your handling code here:
    }//GEN-LAST:event_jButton9ActionPerformed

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
            java.util.logging.Logger.getLogger(E_smoothie.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(E_smoothie.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(E_smoothie.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(E_smoothie.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new E_smoothie().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Spannel1;
    private javax.swing.JPanel Spannel2;
    private javax.swing.JPanel Spannel3;
    private javax.swing.JPanel Spannel4;
    private javax.swing.JPanel Spannel5;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton12;
    private javax.swing.JButton jButton13;
    private javax.swing.JButton jButton14;
    private javax.swing.JButton jButton15;
    private javax.swing.JButton jButton16;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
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
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel409;
    private javax.swing.JLabel jLabel410;
    private javax.swing.JLabel jLabel411;
    private javax.swing.JLabel jLabel412;
    private javax.swing.JLabel jLabel413;
    private javax.swing.JLabel jLabel415;
    private javax.swing.JLabel jLabel416;
    private javax.swing.JLabel jLabel417;
    private javax.swing.JLabel jLabel418;
    private javax.swing.JLabel jLabel419;
    private javax.swing.JLabel jLabel421;
    private javax.swing.JLabel jLabel422;
    private javax.swing.JLabel jLabel423;
    private javax.swing.JLabel jLabel424;
    private javax.swing.JLabel jLabel425;
    private javax.swing.JLabel jLabel427;
    private javax.swing.JLabel jLabel428;
    private javax.swing.JLabel jLabel429;
    private javax.swing.JLabel jLabel430;
    private javax.swing.JLabel jLabel431;
    private javax.swing.JLabel jLabel433;
    private javax.swing.JLabel jLabel434;
    private javax.swing.JLabel jLabel435;
    private javax.swing.JLabel jLabel436;
    private javax.swing.JLabel jLabel437;
    private javax.swing.JLabel jLabel439;
    private javax.swing.JLabel jLabel440;
    private javax.swing.JLabel jLabel441;
    private javax.swing.JLabel jLabel442;
    private javax.swing.JLabel jLabel443;
    private javax.swing.JLabel jLabel445;
    private javax.swing.JLabel jLabel446;
    private javax.swing.JLabel jLabel447;
    private javax.swing.JLabel jLabel448;
    private javax.swing.JLabel jLabel449;
    private javax.swing.JLabel jLabel451;
    private javax.swing.JLabel jLabel452;
    private javax.swing.JLabel jLabel453;
    private javax.swing.JLabel jLabel454;
    private javax.swing.JLabel jLabel455;
    private javax.swing.JLabel jLabel457;
    private javax.swing.JLabel jLabel458;
    private javax.swing.JLabel jLabel459;
    private javax.swing.JLabel jLabel460;
    private javax.swing.JLabel jLabel461;
    private javax.swing.JLabel jLabel462;
    private javax.swing.JLabel jLabel464;
    private javax.swing.JLabel jLabel465;
    private javax.swing.JLabel jLabel466;
    private javax.swing.JLabel jLabel467;
    private javax.swing.JLabel jLabel469;
    private javax.swing.JLabel jLabel470;
    private javax.swing.JLabel jLabel471;
    private javax.swing.JLabel jLabel472;
    private javax.swing.JLabel jLabel473;
    private javax.swing.JLabel jLabel475;
    private javax.swing.JLabel jLabel476;
    private javax.swing.JLabel jLabel477;
    private javax.swing.JLabel jLabel478;
    private javax.swing.JLabel jLabel479;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JButton refreshbtn;
    private javax.swing.JLabel smoothiedescription1;
    private javax.swing.JLabel smoothiedescription10;
    private javax.swing.JLabel smoothiedescription11;
    private javax.swing.JLabel smoothiedescription12;
    private javax.swing.JLabel smoothiedescription2;
    private javax.swing.JLabel smoothiedescription3;
    private javax.swing.JLabel smoothiedescription4;
    private javax.swing.JLabel smoothiedescription5;
    private javax.swing.JLabel smoothiedescription6;
    private javax.swing.JLabel smoothiedescription7;
    private javax.swing.JLabel smoothiedescription8;
    private javax.swing.JLabel smoothiedescription9;
    private javax.swing.JLabel smoothiename1;
    private javax.swing.JLabel smoothiename10;
    private javax.swing.JLabel smoothiename11;
    private javax.swing.JLabel smoothiename12;
    private javax.swing.JLabel smoothiename2;
    private javax.swing.JLabel smoothiename3;
    private javax.swing.JLabel smoothiename4;
    private javax.swing.JLabel smoothiename5;
    private javax.swing.JLabel smoothiename6;
    private javax.swing.JLabel smoothiename7;
    private javax.swing.JLabel smoothiename8;
    private javax.swing.JLabel smoothiename9;
    private javax.swing.JLabel smoothiephoto1;
    private javax.swing.JLabel smoothiephoto10;
    private javax.swing.JLabel smoothiephoto11;
    private javax.swing.JLabel smoothiephoto12;
    private javax.swing.JLabel smoothiephoto2;
    private javax.swing.JLabel smoothiephoto3;
    private javax.swing.JLabel smoothiephoto4;
    private javax.swing.JLabel smoothiephoto5;
    private javax.swing.JLabel smoothiephoto6;
    private javax.swing.JLabel smoothiephoto7;
    private javax.swing.JLabel smoothiephoto8;
    private javax.swing.JLabel smoothiephoto9;
    private javax.swing.JLabel smoothieprice1;
    private javax.swing.JLabel smoothieprice10;
    private javax.swing.JLabel smoothieprice11;
    private javax.swing.JLabel smoothieprice12;
    private javax.swing.JLabel smoothieprice2;
    private javax.swing.JLabel smoothieprice3;
    private javax.swing.JLabel smoothieprice4;
    private javax.swing.JLabel smoothieprice5;
    private javax.swing.JLabel smoothieprice6;
    private javax.swing.JLabel smoothieprice7;
    private javax.swing.JLabel smoothieprice8;
    private javax.swing.JLabel smoothieprice9;
    private javax.swing.JLabel smoothiesupplyer1;
    private javax.swing.JLabel smoothiesupplyer10;
    private javax.swing.JLabel smoothiesupplyer11;
    private javax.swing.JLabel smoothiesupplyer12;
    private javax.swing.JLabel smoothiesupplyer2;
    private javax.swing.JLabel smoothiesupplyer3;
    private javax.swing.JLabel smoothiesupplyer4;
    private javax.swing.JLabel smoothiesupplyer5;
    private javax.swing.JLabel smoothiesupplyer6;
    private javax.swing.JLabel smoothiesupplyer7;
    private javax.swing.JLabel smoothiesupplyer8;
    private javax.swing.JLabel smoothiesupplyer9;
    private javax.swing.JLabel smoothietype1;
    private javax.swing.JLabel smoothietype10;
    private javax.swing.JLabel smoothietype11;
    private javax.swing.JLabel smoothietype12;
    private javax.swing.JLabel smoothietype2;
    private javax.swing.JLabel smoothietype3;
    private javax.swing.JLabel smoothietype4;
    private javax.swing.JLabel smoothietype5;
    private javax.swing.JLabel smoothietype6;
    private javax.swing.JLabel smoothietype7;
    private javax.swing.JLabel smoothietype8;
    private javax.swing.JLabel smoothietype9;
    // End of variables declaration//GEN-END:variables
}
