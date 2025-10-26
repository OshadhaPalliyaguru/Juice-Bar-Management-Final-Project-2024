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
import screens.Item_Ice_Cream.E_Ice_cream_delete;
import screens.Item_Ice_Cream.E_Ice_cream_registration;
import screens.Item_Ice_Cream.E_Ice_cream_update;
import screens.Item_Ice_Cream.Ice_cream_delete;
import screens.Item_Ice_Cream.Ice_cream_registration;
import screens.Item_Ice_Cream.Ice_cream_update;

/**
 *
 * @author User1
 */
public class E_ice_cream extends javax.swing.JFrame {

    /**
     * Creates new form E_ice_cream
     */
    public E_ice_cream() {
        initComponents();
        producticecreamdata1();
         producticecreamdata2();
         producticecreamdata3();
         producticecreamdata4();
         producticecreamdata5();
         producticecreamdata6();
         producticecreamdata7();
         producticecreamdata8();
         producticecreamdata9();
         producticecreamdata10();
         producticecreamdata11();
         producticecreamdata12();
    }
    
         public void dbresetsicecream(){
        
       try {
        Connection con = Dbconnection.Dbconnection();;
        Statement stmt = con.createStatement();

        String sqlSetNum = "SET @num := 0";
        stmt.execute(sqlSetNum);

        String sqlUpdateIds = "UPDATE icecream SET itemid = @num := (@num + 1)";
        stmt.execute(sqlUpdateIds);

        String sqlResetAutoIncrement = "ALTER TABLE icecream AUTO_INCREMENT = 1";
        stmt.execute(sqlResetAutoIncrement);

       

    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Error resetting database: " + e.getMessage());
    }

    }
    
    
    
public void producticecreamdata1(){
    
        String sql = "Select * from  icecream where itemid = 1 ";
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
            icephoto1.setIcon(imageIcon);
    
    icename1.setText(name);
    icetype1.setText(type);
    iceprice1.setText(String.valueOf(price)); 
    icesupplier1.setText(String.valueOf(suppliyer)); 
    icedescription1.setText(description);
    icephoto1.setIcon(imageIcon);
  
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
        
        public void producticecreamdata2(){
    
        String sql = "Select * from  icecream where itemid = 2 ";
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
            icephoto2.setIcon(imageIcon);
    
    icename2.setText(name);
    icetype2.setText(type);
    iceprice2.setText(String.valueOf(price)); 
    icesupplier2.setText(String.valueOf(suppliyer)); 
    icedescription2.setText(description);
    icephoto2.setIcon(imageIcon);
  
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
        
        public void producticecreamdata3(){
    
        String sql = "Select * from  icecream where itemid = 3 ";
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
            icephoto3.setIcon(imageIcon);
    
    icename3.setText(name);
    icetype3.setText(type);
    iceprice3.setText(String.valueOf(price)); 
    icesupplier3.setText(String.valueOf(suppliyer)); 
    icedescription3.setText(description);
    icephoto3.setIcon(imageIcon);
  
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
        
        public void producticecreamdata4(){
    
        String sql = "Select * from  icecream where itemid = 4 ";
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
            icephoto4.setIcon(imageIcon);
    
    icename4.setText(name);
    icetype4.setText(type);
    iceprice4.setText(String.valueOf(price)); 
    icesupplier4.setText(String.valueOf(suppliyer)); 
    icedescription4.setText(description);
    icephoto4.setIcon(imageIcon);
  
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
        
        public void producticecreamdata5(){
    
        String sql = "Select * from  icecream where itemid = 5 ";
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
            icephoto5.setIcon(imageIcon);
    
    icename5.setText(name);
    icetype5.setText(type);
    iceprice5.setText(String.valueOf(price)); 
    icesupplier5.setText(String.valueOf(suppliyer)); 
    icedescription5.setText(description);
    icephoto5.setIcon(imageIcon);
  
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
        
        public void producticecreamdata6(){
    
        String sql = "Select * from  icecream where itemid = 6 ";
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
            icephoto6.setIcon(imageIcon);
    
    icename6.setText(name);
    icetype6.setText(type);
    iceprice6.setText(String.valueOf(price)); 
    icesupplier6.setText(String.valueOf(suppliyer)); 
    icedescription6.setText(description);
    icephoto6.setIcon(imageIcon);
  
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
        
        public void producticecreamdata7(){
    
        String sql = "Select * from  icecream where itemid = 7 ";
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
            icephoto7.setIcon(imageIcon);
    
    icename7.setText(name);
    icetype7.setText(type);
    iceprice7.setText(String.valueOf(price)); 
    icesupplier7.setText(String.valueOf(suppliyer)); 
    icedescription7.setText(description);
    icephoto7.setIcon(imageIcon);
  
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
        
        public void producticecreamdata8(){
    
        String sql = "Select * from  icecream where itemid = 8 ";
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
            icephoto8.setIcon(imageIcon);
    
    icename8.setText(name);
    icetype8.setText(type);
    iceprice8.setText(String.valueOf(price)); 
    icesupplier8.setText(String.valueOf(suppliyer)); 
    icedescription8.setText(description);
    icephoto8.setIcon(imageIcon);
  
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
        
        public void producticecreamdata9(){
    
        String sql = "Select * from  icecream where itemid = 9 ";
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
            icephoto9.setIcon(imageIcon);
    
    icename9.setText(name);
    icetype9.setText(type);
    iceprice9.setText(String.valueOf(price)); 
    icesupplier9.setText(String.valueOf(suppliyer)); 
    icedescription9.setText(description);
    icephoto9.setIcon(imageIcon);
  
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
        
        public void producticecreamdata10(){
    
        String sql = "Select * from  icecream where itemid = 10 ";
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
            icephoto10.setIcon(imageIcon);
    
    icename10.setText(name);
    icetype10.setText(type);
    iceprice10.setText(String.valueOf(price)); 
    icesupplier10.setText(String.valueOf(suppliyer)); 
    icedescription10.setText(description);
    icephoto10.setIcon(imageIcon);
  
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
        
        public void producticecreamdata11(){
    
        String sql = "Select * from  icecream where itemid = 11 ";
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
            icephoto11.setIcon(imageIcon);
    
    icename11.setText(name);
    icetype11.setText(type);
    iceprice11.setText(String.valueOf(price)); 
    icesupplier11.setText(String.valueOf(suppliyer)); 
    icedescription11.setText(description);
    icephoto11.setIcon(imageIcon);
  
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
        
        public void producticecreamdata12(){
    
        String sql = "Select * from  icecream where itemid = 12 ";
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
            icephoto12.setIcon(imageIcon);
    
    icename12.setText(name);
    icetype12.setText(type);
    iceprice12.setText(String.valueOf(price)); 
    icesupplier12.setText(String.valueOf(suppliyer)); 
    icedescription12.setText(description);
    icephoto12.setIcon(imageIcon);
  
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
        jButton8 = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jLabel266 = new javax.swing.JLabel();
        jLabel267 = new javax.swing.JLabel();
        jLabel268 = new javax.swing.JLabel();
        jLabel269 = new javax.swing.JLabel();
        jLabel265 = new javax.swing.JLabel();
        icephoto1 = new javax.swing.JLabel();
        icename1 = new javax.swing.JLabel();
        icetype1 = new javax.swing.JLabel();
        iceprice1 = new javax.swing.JLabel();
        icesupplier1 = new javax.swing.JLabel();
        icedescription1 = new javax.swing.JLabel();
        icephoto2 = new javax.swing.JLabel();
        jLabel275 = new javax.swing.JLabel();
        jLabel274 = new javax.swing.JLabel();
        jLabel273 = new javax.swing.JLabel();
        jLabel272 = new javax.swing.JLabel();
        jLabel271 = new javax.swing.JLabel();
        icename2 = new javax.swing.JLabel();
        icetype2 = new javax.swing.JLabel();
        iceprice2 = new javax.swing.JLabel();
        icesupplier2 = new javax.swing.JLabel();
        icedescription2 = new javax.swing.JLabel();
        icephoto3 = new javax.swing.JLabel();
        jLabel280 = new javax.swing.JLabel();
        jLabel279 = new javax.swing.JLabel();
        jLabel278 = new javax.swing.JLabel();
        jLabel277 = new javax.swing.JLabel();
        jLabel276 = new javax.swing.JLabel();
        icename3 = new javax.swing.JLabel();
        icetype3 = new javax.swing.JLabel();
        iceprice3 = new javax.swing.JLabel();
        icesupplier3 = new javax.swing.JLabel();
        icedescription3 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jButton6 = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jLabel283 = new javax.swing.JLabel();
        jLabel282 = new javax.swing.JLabel();
        jLabel287 = new javax.swing.JLabel();
        jLabel286 = new javax.swing.JLabel();
        jLabel285 = new javax.swing.JLabel();
        icephoto4 = new javax.swing.JLabel();
        icename4 = new javax.swing.JLabel();
        icetype4 = new javax.swing.JLabel();
        iceprice4 = new javax.swing.JLabel();
        icesupplier4 = new javax.swing.JLabel();
        icedescription4 = new javax.swing.JLabel();
        icephoto5 = new javax.swing.JLabel();
        jLabel293 = new javax.swing.JLabel();
        jLabel292 = new javax.swing.JLabel();
        jLabel291 = new javax.swing.JLabel();
        jLabel290 = new javax.swing.JLabel();
        jLabel289 = new javax.swing.JLabel();
        icename5 = new javax.swing.JLabel();
        icetype5 = new javax.swing.JLabel();
        iceprice5 = new javax.swing.JLabel();
        icesupplier5 = new javax.swing.JLabel();
        icedescription5 = new javax.swing.JLabel();
        icephoto6 = new javax.swing.JLabel();
        jLabel299 = new javax.swing.JLabel();
        jLabel298 = new javax.swing.JLabel();
        jLabel297 = new javax.swing.JLabel();
        jLabel296 = new javax.swing.JLabel();
        jLabel295 = new javax.swing.JLabel();
        icename6 = new javax.swing.JLabel();
        icetype6 = new javax.swing.JLabel();
        iceprice6 = new javax.swing.JLabel();
        icesupplier6 = new javax.swing.JLabel();
        icedescription6 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jButton7 = new javax.swing.JButton();
        jButton9 = new javax.swing.JButton();
        jPanel6 = new javax.swing.JPanel();
        icephoto9 = new javax.swing.JLabel();
        jLabel313 = new javax.swing.JLabel();
        jLabel314 = new javax.swing.JLabel();
        jLabel315 = new javax.swing.JLabel();
        jLabel316 = new javax.swing.JLabel();
        jLabel317 = new javax.swing.JLabel();
        icename9 = new javax.swing.JLabel();
        icetype9 = new javax.swing.JLabel();
        iceprice9 = new javax.swing.JLabel();
        icesupplier9 = new javax.swing.JLabel();
        icedescription9 = new javax.swing.JLabel();
        icephoto8 = new javax.swing.JLabel();
        jLabel310 = new javax.swing.JLabel();
        jLabel306 = new javax.swing.JLabel();
        jLabel307 = new javax.swing.JLabel();
        jLabel311 = new javax.swing.JLabel();
        jLabel309 = new javax.swing.JLabel();
        icedescription8 = new javax.swing.JLabel();
        icesupplier8 = new javax.swing.JLabel();
        iceprice8 = new javax.swing.JLabel();
        icetype8 = new javax.swing.JLabel();
        icename8 = new javax.swing.JLabel();
        icephoto7 = new javax.swing.JLabel();
        jLabel301 = new javax.swing.JLabel();
        jLabel302 = new javax.swing.JLabel();
        jLabel303 = new javax.swing.JLabel();
        jLabel304 = new javax.swing.JLabel();
        jLabel300 = new javax.swing.JLabel();
        icedescription7 = new javax.swing.JLabel();
        icesupplier7 = new javax.swing.JLabel();
        iceprice7 = new javax.swing.JLabel();
        icetype7 = new javax.swing.JLabel();
        icename7 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jButton10 = new javax.swing.JButton();
        jButton11 = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        icephoto10 = new javax.swing.JLabel();
        jLabel323 = new javax.swing.JLabel();
        jLabel322 = new javax.swing.JLabel();
        jLabel321 = new javax.swing.JLabel();
        jLabel320 = new javax.swing.JLabel();
        jLabel319 = new javax.swing.JLabel();
        icename10 = new javax.swing.JLabel();
        icetype10 = new javax.swing.JLabel();
        iceprice10 = new javax.swing.JLabel();
        icesupplier10 = new javax.swing.JLabel();
        icedescription10 = new javax.swing.JLabel();
        icephoto11 = new javax.swing.JLabel();
        jLabel329 = new javax.swing.JLabel();
        jLabel328 = new javax.swing.JLabel();
        jLabel327 = new javax.swing.JLabel();
        jLabel326 = new javax.swing.JLabel();
        jLabel325 = new javax.swing.JLabel();
        icename11 = new javax.swing.JLabel();
        icetype11 = new javax.swing.JLabel();
        iceprice11 = new javax.swing.JLabel();
        icesupplier11 = new javax.swing.JLabel();
        icedescription11 = new javax.swing.JLabel();
        icephoto12 = new javax.swing.JLabel();
        jLabel335 = new javax.swing.JLabel();
        jLabel334 = new javax.swing.JLabel();
        jLabel333 = new javax.swing.JLabel();
        jLabel332 = new javax.swing.JLabel();
        jLabel331 = new javax.swing.JLabel();
        icename12 = new javax.swing.JLabel();
        icetype12 = new javax.swing.JLabel();
        iceprice12 = new javax.swing.JLabel();
        icesupplier12 = new javax.swing.JLabel();
        icedescription12 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jButton12 = new javax.swing.JButton();
        jButton13 = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jButton14 = new javax.swing.JButton();
        jButton15 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel27 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        jButton16 = new javax.swing.JButton();
        refreshbtn = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/menu/Menu Buttons/closebutton.png"))); // NOI18N
        jButton8.setBorder(null);
        jButton8.setBorderPainted(false);
        jButton8.setContentAreaFilled(false);
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton8, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 740, -1, -1));

        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Ice-Cream/Ice-Cream_Assets/Ice Cream Buttons/dashbrdbtn.png"))); // NOI18N
        jButton1.setBorder(null);
        jButton1.setBorderPainted(false);
        jButton1.setContentAreaFilled(false);
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 280, -1, -1));

        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Ice-Cream/Ice-Cream_Assets/Ice Cream Buttons/registerbtn.png"))); // NOI18N
        jButton2.setBorder(null);
        jButton2.setBorderPainted(false);
        jButton2.setContentAreaFilled(false);
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 450, -1, -1));

        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Ice-Cream/Ice-Cream_Assets/Ice Cream Buttons/updatebtn.png"))); // NOI18N
        jButton3.setBorder(null);
        jButton3.setBorderPainted(false);
        jButton3.setContentAreaFilled(false);
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 520, -1, -1));

        jButton4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Ice-Cream/Ice-Cream_Assets/Ice Cream Buttons/deletebtn.png"))); // NOI18N
        jButton4.setBorder(null);
        jButton4.setBorderPainted(false);
        jButton4.setContentAreaFilled(false);
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 590, -1, -1));

        jPanel2.setLayout(new java.awt.CardLayout());

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));
        jPanel8.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel266.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel266.setText("PRODUCT NAME");
        jPanel8.add(jLabel266, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 110, -1, -1));

        jLabel267.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel267.setText("TYPE");
        jPanel8.add(jLabel267, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 140, -1, -1));

        jLabel268.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel268.setText("PRICE");
        jPanel8.add(jLabel268, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 170, -1, -1));

        jLabel269.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel269.setText("SUPPLIER");
        jPanel8.add(jLabel269, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 200, -1, -1));

        jLabel265.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel265.setText("DESCRIPTION");
        jPanel8.add(jLabel265, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 230, -1, -1));
        jPanel8.add(icephoto1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 100, 240, 250));

        icename1.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icename1.setText("PRODUCT NAME");
        jPanel8.add(icename1, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 110, -1, -1));

        icetype1.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icetype1.setText("TYPE");
        jPanel8.add(icetype1, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 140, -1, -1));

        iceprice1.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        iceprice1.setText("PRICE");
        jPanel8.add(iceprice1, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 170, -1, -1));

        icesupplier1.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icesupplier1.setText("SUPPLIER");
        jPanel8.add(icesupplier1, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 200, -1, -1));

        icedescription1.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icedescription1.setText("DESCRIPTION");
        icedescription1.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jPanel8.add(icedescription1, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 230, 530, 90));
        jPanel8.add(icephoto2, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 380, 240, 250));

        jLabel275.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel275.setText("PRODUCT NAME");
        jPanel8.add(jLabel275, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 390, -1, -1));

        jLabel274.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel274.setText("TYPE");
        jPanel8.add(jLabel274, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 420, -1, -1));

        jLabel273.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel273.setText("PRICE");
        jPanel8.add(jLabel273, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 450, -1, -1));

        jLabel272.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel272.setText("SUPPLIER");
        jPanel8.add(jLabel272, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 480, -1, -1));

        jLabel271.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel271.setText("DESCRIPTION");
        jPanel8.add(jLabel271, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 510, -1, -1));

        icename2.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icename2.setText("PRODUCT NAME");
        jPanel8.add(icename2, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 390, -1, -1));

        icetype2.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icetype2.setText("TYPE");
        jPanel8.add(icetype2, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 420, -1, -1));

        iceprice2.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        iceprice2.setText("PRICE");
        jPanel8.add(iceprice2, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 450, -1, -1));

        icesupplier2.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icesupplier2.setText("SUPPLIER");
        jPanel8.add(icesupplier2, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 480, -1, -1));

        icedescription2.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icedescription2.setText("DESCRIPTION");
        icedescription2.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jPanel8.add(icedescription2, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 510, 530, 90));
        jPanel8.add(icephoto3, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 660, 240, 250));

        jLabel280.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel280.setText("PRODUCT NAME");
        jPanel8.add(jLabel280, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 670, -1, -1));

        jLabel279.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel279.setText("TYPE");
        jPanel8.add(jLabel279, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 700, -1, -1));

        jLabel278.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel278.setText("PRICE");
        jPanel8.add(jLabel278, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 730, -1, -1));

        jLabel277.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel277.setText("SUPPLIER");
        jPanel8.add(jLabel277, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 760, -1, -1));

        jLabel276.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel276.setText("DESCRIPTION");
        jPanel8.add(jLabel276, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 790, -1, -1));

        icename3.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icename3.setText("PRODUCT NAME");
        jPanel8.add(icename3, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 670, -1, -1));

        icetype3.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icetype3.setText("TYPE");
        jPanel8.add(icetype3, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 700, -1, -1));

        iceprice3.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        iceprice3.setText("PRICE");
        jPanel8.add(iceprice3, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 730, -1, -1));

        icesupplier3.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icesupplier3.setText("SUPPLIER");
        jPanel8.add(icesupplier3, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 760, -1, -1));

        icedescription3.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icedescription3.setText("DESCRIPTION");
        icedescription3.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jPanel8.add(icedescription3, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 790, 530, 90));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Ice-Cream/Ice-Cream_Assets/Ice - Cream Images/Item details bar.png"))); // NOI18N
        jPanel8.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 90, -1, -1));

        jButton6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Ice-Cream/Ice-Cream_Assets/Ice Cream Buttons/nextbtn.png"))); // NOI18N
        jButton6.setBorder(null);
        jButton6.setBorderPainted(false);
        jButton6.setContentAreaFilled(false);
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        jPanel8.add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(800, 940, -1, -1));

        jLabel6.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel6.setText("1");
        jPanel8.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(1020, 30, -1, -1));

        jLabel7.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel7.setText("ICE CREAM");
        jPanel8.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 30, -1, -1));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Ice-Cream/Ice-Cream_Assets/Ice - Cream Images/Item details bar.png"))); // NOI18N
        jPanel8.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 650, -1, -1));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Ice-Cream/Ice-Cream_Assets/Ice - Cream Images/Item details bar.png"))); // NOI18N
        jPanel8.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 370, -1, -1));

        jPanel2.add(jPanel8, "card7");

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel283.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel283.setText("PRODUCT NAME");
        jPanel7.add(jLabel283, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 110, -1, -1));

        jLabel282.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel282.setText("TYPE");
        jPanel7.add(jLabel282, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 140, -1, -1));

        jLabel287.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel287.setText("PRICE");
        jPanel7.add(jLabel287, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 170, -1, -1));

        jLabel286.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel286.setText("SUPPLIER");
        jPanel7.add(jLabel286, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 200, -1, -1));

        jLabel285.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel285.setText("DESCRIPTION");
        jPanel7.add(jLabel285, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 230, -1, -1));
        jPanel7.add(icephoto4, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 100, 240, 250));

        icename4.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icename4.setText("PRODUCT NAME");
        jPanel7.add(icename4, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 110, -1, -1));

        icetype4.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icetype4.setText("TYPE");
        jPanel7.add(icetype4, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 140, -1, -1));

        iceprice4.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        iceprice4.setText("PRICE");
        jPanel7.add(iceprice4, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 170, -1, -1));

        icesupplier4.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icesupplier4.setText("SUPPLIER");
        jPanel7.add(icesupplier4, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 200, -1, -1));

        icedescription4.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icedescription4.setText("DESCRIPTION");
        icedescription4.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jPanel7.add(icedescription4, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 230, 530, 90));
        jPanel7.add(icephoto5, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 380, 240, 250));

        jLabel293.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel293.setText("PRODUCT NAME");
        jPanel7.add(jLabel293, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 390, -1, -1));

        jLabel292.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel292.setText("TYPE");
        jPanel7.add(jLabel292, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 420, -1, -1));

        jLabel291.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel291.setText("PRICE");
        jPanel7.add(jLabel291, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 450, -1, -1));

        jLabel290.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel290.setText("SUPPLIER");
        jPanel7.add(jLabel290, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 480, -1, -1));

        jLabel289.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel289.setText("DESCRIPTION");
        jPanel7.add(jLabel289, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 510, -1, -1));

        icename5.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icename5.setText("PRODUCT NAME");
        jPanel7.add(icename5, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 390, -1, -1));

        icetype5.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icetype5.setText("TYPE");
        jPanel7.add(icetype5, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 420, -1, -1));

        iceprice5.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        iceprice5.setText("PRICE");
        jPanel7.add(iceprice5, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 450, -1, -1));

        icesupplier5.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icesupplier5.setText("SUPPLIER");
        jPanel7.add(icesupplier5, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 480, -1, -1));

        icedescription5.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icedescription5.setText("DESCRIPTION");
        icedescription5.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jPanel7.add(icedescription5, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 510, 530, 90));
        jPanel7.add(icephoto6, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 660, 240, 250));

        jLabel299.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel299.setText("PRODUCT NAME");
        jPanel7.add(jLabel299, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 670, -1, -1));

        jLabel298.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel298.setText("TYPE");
        jPanel7.add(jLabel298, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 700, -1, -1));

        jLabel297.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel297.setText("PRICE");
        jPanel7.add(jLabel297, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 730, -1, -1));

        jLabel296.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel296.setText("SUPPLIER");
        jPanel7.add(jLabel296, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 760, -1, -1));

        jLabel295.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel295.setText("DESCRIPTION");
        jPanel7.add(jLabel295, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 790, -1, -1));

        icename6.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icename6.setText("PRODUCT NAME");
        jPanel7.add(icename6, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 670, -1, -1));

        icetype6.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icetype6.setText("TYPE");
        jPanel7.add(icetype6, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 700, -1, -1));

        iceprice6.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        iceprice6.setText("PRICE");
        jPanel7.add(iceprice6, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 730, -1, -1));

        icesupplier6.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icesupplier6.setText("SUPPLIER");
        jPanel7.add(icesupplier6, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 760, -1, -1));

        icedescription6.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icedescription6.setText("DESCRIPTION");
        icedescription6.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jPanel7.add(icedescription6, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 790, 530, 90));

        jLabel8.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel8.setText("ICE CREAM");
        jPanel7.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 30, -1, -1));

        jLabel9.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel9.setText("2");
        jPanel7.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(1020, 30, -1, -1));

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Ice-Cream/Ice-Cream_Assets/Ice - Cream Images/Item details bar.png"))); // NOI18N
        jPanel7.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 90, -1, -1));

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Ice-Cream/Ice-Cream_Assets/Ice - Cream Images/Item details bar.png"))); // NOI18N
        jPanel7.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 370, -1, -1));

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Ice-Cream/Ice-Cream_Assets/Ice - Cream Images/Item details bar.png"))); // NOI18N
        jPanel7.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 650, -1, -1));

        jButton7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Ice-Cream/Ice-Cream_Assets/Ice Cream Buttons/backbtn.png"))); // NOI18N
        jButton7.setBorder(null);
        jButton7.setBorderPainted(false);
        jButton7.setContentAreaFilled(false);
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });
        jPanel7.add(jButton7, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 940, -1, -1));

        jButton9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Ice-Cream/Ice-Cream_Assets/Ice Cream Buttons/nextbtn.png"))); // NOI18N
        jButton9.setBorder(null);
        jButton9.setBorderPainted(false);
        jButton9.setContentAreaFilled(false);
        jButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton9ActionPerformed(evt);
            }
        });
        jPanel7.add(jButton9, new org.netbeans.lib.awtextra.AbsoluteConstraints(800, 940, -1, -1));

        jPanel2.add(jPanel7, "card6");

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel6.add(icephoto9, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 650, 240, 250));

        jLabel313.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel313.setText("DESCRIPTION");
        jPanel6.add(jLabel313, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 780, -1, -1));

        jLabel314.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel314.setText("SUPPLIER");
        jPanel6.add(jLabel314, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 750, -1, -1));

        jLabel315.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel315.setText("PRICE");
        jPanel6.add(jLabel315, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 720, -1, -1));

        jLabel316.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel316.setText("TYPE");
        jPanel6.add(jLabel316, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 690, -1, -1));

        jLabel317.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel317.setText("PRODUCT NAME");
        jPanel6.add(jLabel317, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 660, -1, -1));

        icename9.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icename9.setText("PRODUCT NAME");
        jPanel6.add(icename9, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 660, -1, -1));

        icetype9.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icetype9.setText("TYPE");
        jPanel6.add(icetype9, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 690, -1, -1));

        iceprice9.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        iceprice9.setText("PRICE");
        jPanel6.add(iceprice9, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 720, -1, -1));

        icesupplier9.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icesupplier9.setText("SUPPLIER");
        jPanel6.add(icesupplier9, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 750, -1, -1));

        icedescription9.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icedescription9.setText("DESCRIPTION");
        icedescription9.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jPanel6.add(icedescription9, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 780, 530, 90));
        jPanel6.add(icephoto8, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 380, 240, 250));

        jLabel310.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel310.setText("PRODUCT NAME");
        jPanel6.add(jLabel310, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 390, -1, -1));

        jLabel306.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel306.setText("TYPE");
        jPanel6.add(jLabel306, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 420, -1, -1));

        jLabel307.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel307.setText("PRICE");
        jPanel6.add(jLabel307, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 450, -1, -1));

        jLabel311.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel311.setText("SUPPLIER");
        jPanel6.add(jLabel311, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 480, -1, -1));

        jLabel309.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel309.setText("DESCRIPTION");
        jPanel6.add(jLabel309, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 510, -1, -1));

        icedescription8.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icedescription8.setText("DESCRIPTION");
        icedescription8.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jPanel6.add(icedescription8, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 510, 530, 90));

        icesupplier8.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icesupplier8.setText("SUPPLIER");
        jPanel6.add(icesupplier8, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 480, -1, -1));

        iceprice8.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        iceprice8.setText("PRICE");
        jPanel6.add(iceprice8, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 450, -1, -1));

        icetype8.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icetype8.setText("TYPE");
        jPanel6.add(icetype8, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 420, -1, -1));

        icename8.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icename8.setText("PRODUCT NAME");
        jPanel6.add(icename8, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 390, -1, -1));
        jPanel6.add(icephoto7, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 100, 240, 250));

        jLabel301.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel301.setText("PRODUCT NAME");
        jPanel6.add(jLabel301, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 110, -1, -1));

        jLabel302.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel302.setText("TYPE");
        jPanel6.add(jLabel302, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 140, -1, -1));

        jLabel303.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel303.setText("PRICE");
        jPanel6.add(jLabel303, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 170, -1, -1));

        jLabel304.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel304.setText("SUPPLIER");
        jPanel6.add(jLabel304, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 200, -1, -1));

        jLabel300.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel300.setText("DESCRIPTION");
        jPanel6.add(jLabel300, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 230, -1, -1));

        icedescription7.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icedescription7.setText("DESCRIPTION");
        icedescription7.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jPanel6.add(icedescription7, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 230, 530, 90));

        icesupplier7.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icesupplier7.setText("SUPPLIER");
        jPanel6.add(icesupplier7, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 200, -1, -1));

        iceprice7.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        iceprice7.setText("PRICE");
        jPanel6.add(iceprice7, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 170, -1, -1));

        icetype7.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icetype7.setText("TYPE");
        jPanel6.add(icetype7, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 140, -1, -1));

        icename7.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icename7.setText("PRODUCT NAME");
        jPanel6.add(icename7, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 110, -1, -1));

        jLabel12.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel12.setText("ICE CREAM");
        jPanel6.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 30, -1, -1));

        jLabel13.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel13.setText("3");
        jPanel6.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(1020, 30, -1, -1));

        jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Ice-Cream/Ice-Cream_Assets/Ice - Cream Images/Item details bar.png"))); // NOI18N
        jPanel6.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 90, -1, -1));

        jLabel15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Ice-Cream/Ice-Cream_Assets/Ice - Cream Images/Item details bar.png"))); // NOI18N
        jPanel6.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 370, -1, -1));

        jLabel16.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Ice-Cream/Ice-Cream_Assets/Ice - Cream Images/Item details bar.png"))); // NOI18N
        jPanel6.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 650, -1, -1));

        jButton10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Ice-Cream/Ice-Cream_Assets/Ice Cream Buttons/backbtn.png"))); // NOI18N
        jButton10.setBorder(null);
        jButton10.setBorderPainted(false);
        jButton10.setContentAreaFilled(false);
        jButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton10ActionPerformed(evt);
            }
        });
        jPanel6.add(jButton10, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 940, -1, -1));

        jButton11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Ice-Cream/Ice-Cream_Assets/Ice Cream Buttons/nextbtn.png"))); // NOI18N
        jButton11.setBorder(null);
        jButton11.setBorderPainted(false);
        jButton11.setContentAreaFilled(false);
        jButton11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton11ActionPerformed(evt);
            }
        });
        jPanel6.add(jButton11, new org.netbeans.lib.awtextra.AbsoluteConstraints(800, 940, -1, -1));

        jPanel2.add(jPanel6, "card5");

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel5.add(icephoto10, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 90, 240, 250));

        jLabel323.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel323.setText("PRODUCT NAME");
        jPanel5.add(jLabel323, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 100, -1, -1));

        jLabel322.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel322.setText("TYPE");
        jPanel5.add(jLabel322, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 130, -1, -1));

        jLabel321.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel321.setText("PRICE");
        jPanel5.add(jLabel321, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 160, -1, -1));

        jLabel320.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel320.setText("SUPPLIER");
        jPanel5.add(jLabel320, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 190, -1, -1));

        jLabel319.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel319.setText("DESCRIPTION");
        jPanel5.add(jLabel319, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 220, -1, -1));

        icename10.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icename10.setText("PRODUCT NAME");
        jPanel5.add(icename10, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 100, -1, -1));

        icetype10.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icetype10.setText("TYPE");
        jPanel5.add(icetype10, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 130, -1, -1));

        iceprice10.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        iceprice10.setText("PRICE");
        jPanel5.add(iceprice10, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 160, -1, -1));

        icesupplier10.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icesupplier10.setText("SUPPLIER");
        jPanel5.add(icesupplier10, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 190, -1, -1));

        icedescription10.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icedescription10.setText("DESCRIPTION");
        icedescription10.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jPanel5.add(icedescription10, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 220, 530, 90));
        jPanel5.add(icephoto11, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 370, 240, 250));

        jLabel329.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel329.setText("PRODUCT NAME");
        jPanel5.add(jLabel329, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 380, -1, -1));

        jLabel328.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel328.setText("TYPE");
        jPanel5.add(jLabel328, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 410, -1, -1));

        jLabel327.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel327.setText("PRICE");
        jPanel5.add(jLabel327, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 440, -1, -1));

        jLabel326.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel326.setText("SUPPLIER");
        jPanel5.add(jLabel326, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 470, -1, -1));

        jLabel325.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel325.setText("DESCRIPTION");
        jPanel5.add(jLabel325, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 500, -1, -1));

        icename11.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icename11.setText("PRODUCT NAME");
        jPanel5.add(icename11, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 380, -1, -1));

        icetype11.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icetype11.setText("TYPE");
        jPanel5.add(icetype11, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 410, -1, -1));

        iceprice11.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        iceprice11.setText("PRICE");
        jPanel5.add(iceprice11, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 440, -1, -1));

        icesupplier11.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icesupplier11.setText("SUPPLIER");
        jPanel5.add(icesupplier11, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 470, -1, -1));

        icedescription11.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icedescription11.setText("DESCRIPTION");
        icedescription11.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jPanel5.add(icedescription11, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 500, 530, 90));
        jPanel5.add(icephoto12, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 640, 240, 250));

        jLabel335.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel335.setText("PRODUCT NAME");
        jPanel5.add(jLabel335, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 670, -1, -1));

        jLabel334.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel334.setText("TYPE");
        jPanel5.add(jLabel334, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 700, -1, -1));

        jLabel333.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel333.setText("PRICE");
        jPanel5.add(jLabel333, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 730, -1, -1));

        jLabel332.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel332.setText("SUPPLIER");
        jPanel5.add(jLabel332, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 760, -1, -1));

        jLabel331.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel331.setText("DESCRIPTION");
        jPanel5.add(jLabel331, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 790, -1, -1));

        icename12.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icename12.setText("PRODUCT NAME");
        jPanel5.add(icename12, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 670, -1, -1));

        icetype12.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icetype12.setText("TYPE");
        jPanel5.add(icetype12, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 700, -1, -1));

        iceprice12.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        iceprice12.setText("PRICE");
        jPanel5.add(iceprice12, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 730, -1, -1));

        icesupplier12.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icesupplier12.setText("SUPPLIER");
        jPanel5.add(icesupplier12, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 760, -1, -1));

        icedescription12.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        icedescription12.setText("DESCRIPTION");
        icedescription12.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jPanel5.add(icedescription12, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 790, 530, 90));

        jLabel17.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel17.setText("ICE CREAM");
        jPanel5.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 30, -1, -1));

        jLabel18.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel18.setText("4");
        jPanel5.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(1020, 30, -1, -1));

        jLabel19.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Ice-Cream/Ice-Cream_Assets/Ice - Cream Images/Item details bar.png"))); // NOI18N
        jPanel5.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 90, -1, -1));

        jLabel20.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Ice-Cream/Ice-Cream_Assets/Ice - Cream Images/Item details bar.png"))); // NOI18N
        jPanel5.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 370, -1, -1));

        jLabel21.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Ice-Cream/Ice-Cream_Assets/Ice - Cream Images/Item details bar.png"))); // NOI18N
        jPanel5.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 650, -1, -1));

        jButton12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Ice-Cream/Ice-Cream_Assets/Ice Cream Buttons/backbtn.png"))); // NOI18N
        jButton12.setBorder(null);
        jButton12.setBorderPainted(false);
        jButton12.setContentAreaFilled(false);
        jButton12.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton12ActionPerformed(evt);
            }
        });
        jPanel5.add(jButton12, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 940, -1, -1));

        jButton13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Ice-Cream/Ice-Cream_Assets/Ice Cream Buttons/nextbtn.png"))); // NOI18N
        jButton13.setBorder(null);
        jButton13.setBorderPainted(false);
        jButton13.setContentAreaFilled(false);
        jButton13.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton13ActionPerformed(evt);
            }
        });
        jPanel5.add(jButton13, new org.netbeans.lib.awtextra.AbsoluteConstraints(800, 940, -1, -1));

        jPanel2.add(jPanel5, "card4");

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel22.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel22.setText("ICE CREAM");
        jPanel4.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 30, -1, -1));

        jLabel23.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel23.setText("5");
        jPanel4.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(1020, 30, -1, -1));

        jLabel24.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Ice-Cream/Ice-Cream_Assets/Ice - Cream Images/Item details bar.png"))); // NOI18N
        jPanel4.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 90, -1, -1));

        jLabel25.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Ice-Cream/Ice-Cream_Assets/Ice - Cream Images/Item details bar.png"))); // NOI18N
        jPanel4.add(jLabel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 370, -1, -1));

        jLabel26.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Ice-Cream/Ice-Cream_Assets/Ice - Cream Images/Item details bar.png"))); // NOI18N
        jPanel4.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 650, -1, -1));

        jButton14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Ice-Cream/Ice-Cream_Assets/Ice Cream Buttons/backbtn.png"))); // NOI18N
        jButton14.setBorder(null);
        jButton14.setBorderPainted(false);
        jButton14.setContentAreaFilled(false);
        jButton14.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton14ActionPerformed(evt);
            }
        });
        jPanel4.add(jButton14, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 940, -1, -1));

        jButton15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Ice-Cream/Ice-Cream_Assets/Ice Cream Buttons/nextbtn.png"))); // NOI18N
        jButton15.setBorder(null);
        jButton15.setBorderPainted(false);
        jButton15.setContentAreaFilled(false);
        jButton15.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton15ActionPerformed(evt);
            }
        });
        jPanel4.add(jButton15, new org.netbeans.lib.awtextra.AbsoluteConstraints(800, 940, -1, -1));

        jPanel2.add(jPanel4, "card3");

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel27.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel27.setText("ICE CREAM");
        jPanel3.add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 30, -1, -1));

        jLabel28.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel28.setText("6");
        jPanel3.add(jLabel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(1020, 30, -1, -1));

        jLabel29.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Ice-Cream/Ice-Cream_Assets/Ice - Cream Images/Item details bar.png"))); // NOI18N
        jPanel3.add(jLabel29, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 90, -1, -1));

        jLabel30.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Ice-Cream/Ice-Cream_Assets/Ice - Cream Images/Item details bar.png"))); // NOI18N
        jPanel3.add(jLabel30, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 370, -1, -1));

        jLabel31.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Ice-Cream/Ice-Cream_Assets/Ice - Cream Images/Item details bar.png"))); // NOI18N
        jPanel3.add(jLabel31, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 650, -1, -1));

        jButton16.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Ice-Cream/Ice-Cream_Assets/Ice Cream Buttons/backbtn.png"))); // NOI18N
        jButton16.setBorder(null);
        jButton16.setBorderPainted(false);
        jButton16.setContentAreaFilled(false);
        jButton16.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton16ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton16, new org.netbeans.lib.awtextra.AbsoluteConstraints(800, 940, -1, -1));

        jPanel2.add(jPanel3, "card2");

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 0, 1090, 1020));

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
        jPanel1.add(refreshbtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 860, -1, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Ice-Cream/Ice-Cream_Assets/Ice - Cream Images/All_background.png"))); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed

        int response = JOptionPane.showConfirmDialog(null, "Are You Sure To Close The Application?", "Confirm",
            JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (response == JOptionPane.YES_OPTION) {

            System.exit(0);

        }else if (response == JOptionPane.NO_OPTION) {

        }else{}
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton8ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
         Emp_dash edash = new  Emp_dash ();
        edash.setVisible(true);
        this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
       E_Ice_cream_registration icereg = new  E_Ice_cream_registration();
        icereg.setVisible(true);
        this.dispose();// TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        E_Ice_cream_update iceup = new E_Ice_cream_update();
        iceup .setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        E_Ice_cream_delete icedel = new E_Ice_cream_delete();
        icedel.setVisible(true);
        this.dispose();
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        jPanel8.setVisible(false);
        jPanel7.setVisible(true);
        jPanel6.setVisible(false);
        jPanel5.setVisible(false);
        jPanel4.setVisible(false);
        jPanel3.setVisible(false);

    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        jPanel8.setVisible(true);
        jPanel7.setVisible(false);
        jPanel6.setVisible(false);
        jPanel5.setVisible(false);
        jPanel4.setVisible(false);
        jPanel3.setVisible(false);        // TODO add your handling code here:
    }//GEN-LAST:event_jButton7ActionPerformed

    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton9ActionPerformed
        jPanel8.setVisible(false);
        jPanel7.setVisible(false);
        jPanel6.setVisible(true);
        jPanel5.setVisible(false);
        jPanel4.setVisible(false);
        jPanel3.setVisible(false);        // TODO add your handling code here:
    }//GEN-LAST:event_jButton9ActionPerformed

    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton10ActionPerformed
        jPanel8.setVisible(false);
        jPanel7.setVisible(true);
        jPanel6.setVisible(false);
        jPanel5.setVisible(false);
        jPanel4.setVisible(false);
        jPanel3.setVisible(false);        // TODO add your handling code here:
    }//GEN-LAST:event_jButton10ActionPerformed

    private void jButton11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton11ActionPerformed
        jPanel8.setVisible(false);
        jPanel7.setVisible(false);
        jPanel6.setVisible(false);
        jPanel5.setVisible(true);
        jPanel4.setVisible(false);
        jPanel3.setVisible(false);        // TODO add your handling code here:
    }//GEN-LAST:event_jButton11ActionPerformed

    private void jButton12ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton12ActionPerformed
        jPanel8.setVisible(false);
        jPanel7.setVisible(false);
        jPanel6.setVisible(true);
        jPanel5.setVisible(false);
        jPanel4.setVisible(false);
        jPanel3.setVisible(false);        // TODO add your handling code here:
    }//GEN-LAST:event_jButton12ActionPerformed

    private void jButton13ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton13ActionPerformed
        jPanel8.setVisible(false);
        jPanel7.setVisible(false);
        jPanel6.setVisible(false);
        jPanel5.setVisible(false);
        jPanel4.setVisible(true);
        jPanel3.setVisible(false);        // TODO add your handling code here:
    }//GEN-LAST:event_jButton13ActionPerformed

    private void jButton14ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton14ActionPerformed
        jPanel8.setVisible(false);
        jPanel7.setVisible(false);
        jPanel6.setVisible(false);
        jPanel5.setVisible(true);
        jPanel4.setVisible(false);
        jPanel3.setVisible(false);        // TODO add your handling code here:
    }//GEN-LAST:event_jButton14ActionPerformed

    private void jButton15ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton15ActionPerformed
        jPanel8.setVisible(false);
        jPanel7.setVisible(false);
        jPanel6.setVisible(false);
        jPanel5.setVisible(false);
        jPanel4.setVisible(false);
        jPanel3.setVisible(true);        // TODO add your handling code here:
    }//GEN-LAST:event_jButton15ActionPerformed

    private void jButton16ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton16ActionPerformed
        jPanel8.setVisible(false);
        jPanel7.setVisible(false);
        jPanel6.setVisible(false);
        jPanel5.setVisible(false);
        jPanel4.setVisible(true);
        jPanel3.setVisible(false);        // TODO add your handling code here:
    }//GEN-LAST:event_jButton16ActionPerformed

    private void refreshbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_refreshbtnActionPerformed
        int response = JOptionPane.showConfirmDialog(null, "Are You Sure To Refresh The Application?", "Confirm",
            JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (response == JOptionPane.YES_OPTION) {

            dbresetsicecream();

        }else if (response == JOptionPane.NO_OPTION) {

        }else{}
        // TODO add your handling code here:
    }//GEN-LAST:event_refreshbtnActionPerformed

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
            java.util.logging.Logger.getLogger(E_ice_cream.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(E_ice_cream.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(E_ice_cream.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(E_ice_cream.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new E_ice_cream().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel icedescription1;
    private javax.swing.JLabel icedescription10;
    private javax.swing.JLabel icedescription11;
    private javax.swing.JLabel icedescription12;
    private javax.swing.JLabel icedescription2;
    private javax.swing.JLabel icedescription3;
    private javax.swing.JLabel icedescription4;
    private javax.swing.JLabel icedescription5;
    private javax.swing.JLabel icedescription6;
    private javax.swing.JLabel icedescription7;
    private javax.swing.JLabel icedescription8;
    private javax.swing.JLabel icedescription9;
    private javax.swing.JLabel icename1;
    private javax.swing.JLabel icename10;
    private javax.swing.JLabel icename11;
    private javax.swing.JLabel icename12;
    private javax.swing.JLabel icename2;
    private javax.swing.JLabel icename3;
    private javax.swing.JLabel icename4;
    private javax.swing.JLabel icename5;
    private javax.swing.JLabel icename6;
    private javax.swing.JLabel icename7;
    private javax.swing.JLabel icename8;
    private javax.swing.JLabel icename9;
    private javax.swing.JLabel icephoto1;
    private javax.swing.JLabel icephoto10;
    private javax.swing.JLabel icephoto11;
    private javax.swing.JLabel icephoto12;
    private javax.swing.JLabel icephoto2;
    private javax.swing.JLabel icephoto3;
    private javax.swing.JLabel icephoto4;
    private javax.swing.JLabel icephoto5;
    private javax.swing.JLabel icephoto6;
    private javax.swing.JLabel icephoto7;
    private javax.swing.JLabel icephoto8;
    private javax.swing.JLabel icephoto9;
    private javax.swing.JLabel iceprice1;
    private javax.swing.JLabel iceprice10;
    private javax.swing.JLabel iceprice11;
    private javax.swing.JLabel iceprice12;
    private javax.swing.JLabel iceprice2;
    private javax.swing.JLabel iceprice3;
    private javax.swing.JLabel iceprice4;
    private javax.swing.JLabel iceprice5;
    private javax.swing.JLabel iceprice6;
    private javax.swing.JLabel iceprice7;
    private javax.swing.JLabel iceprice8;
    private javax.swing.JLabel iceprice9;
    private javax.swing.JLabel icesupplier1;
    private javax.swing.JLabel icesupplier10;
    private javax.swing.JLabel icesupplier11;
    private javax.swing.JLabel icesupplier12;
    private javax.swing.JLabel icesupplier2;
    private javax.swing.JLabel icesupplier3;
    private javax.swing.JLabel icesupplier4;
    private javax.swing.JLabel icesupplier5;
    private javax.swing.JLabel icesupplier6;
    private javax.swing.JLabel icesupplier7;
    private javax.swing.JLabel icesupplier8;
    private javax.swing.JLabel icesupplier9;
    private javax.swing.JLabel icetype1;
    private javax.swing.JLabel icetype10;
    private javax.swing.JLabel icetype11;
    private javax.swing.JLabel icetype12;
    private javax.swing.JLabel icetype2;
    private javax.swing.JLabel icetype3;
    private javax.swing.JLabel icetype4;
    private javax.swing.JLabel icetype5;
    private javax.swing.JLabel icetype6;
    private javax.swing.JLabel icetype7;
    private javax.swing.JLabel icetype8;
    private javax.swing.JLabel icetype9;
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
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel265;
    private javax.swing.JLabel jLabel266;
    private javax.swing.JLabel jLabel267;
    private javax.swing.JLabel jLabel268;
    private javax.swing.JLabel jLabel269;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel271;
    private javax.swing.JLabel jLabel272;
    private javax.swing.JLabel jLabel273;
    private javax.swing.JLabel jLabel274;
    private javax.swing.JLabel jLabel275;
    private javax.swing.JLabel jLabel276;
    private javax.swing.JLabel jLabel277;
    private javax.swing.JLabel jLabel278;
    private javax.swing.JLabel jLabel279;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel280;
    private javax.swing.JLabel jLabel282;
    private javax.swing.JLabel jLabel283;
    private javax.swing.JLabel jLabel285;
    private javax.swing.JLabel jLabel286;
    private javax.swing.JLabel jLabel287;
    private javax.swing.JLabel jLabel289;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel290;
    private javax.swing.JLabel jLabel291;
    private javax.swing.JLabel jLabel292;
    private javax.swing.JLabel jLabel293;
    private javax.swing.JLabel jLabel295;
    private javax.swing.JLabel jLabel296;
    private javax.swing.JLabel jLabel297;
    private javax.swing.JLabel jLabel298;
    private javax.swing.JLabel jLabel299;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel300;
    private javax.swing.JLabel jLabel301;
    private javax.swing.JLabel jLabel302;
    private javax.swing.JLabel jLabel303;
    private javax.swing.JLabel jLabel304;
    private javax.swing.JLabel jLabel306;
    private javax.swing.JLabel jLabel307;
    private javax.swing.JLabel jLabel309;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel310;
    private javax.swing.JLabel jLabel311;
    private javax.swing.JLabel jLabel313;
    private javax.swing.JLabel jLabel314;
    private javax.swing.JLabel jLabel315;
    private javax.swing.JLabel jLabel316;
    private javax.swing.JLabel jLabel317;
    private javax.swing.JLabel jLabel319;
    private javax.swing.JLabel jLabel320;
    private javax.swing.JLabel jLabel321;
    private javax.swing.JLabel jLabel322;
    private javax.swing.JLabel jLabel323;
    private javax.swing.JLabel jLabel325;
    private javax.swing.JLabel jLabel326;
    private javax.swing.JLabel jLabel327;
    private javax.swing.JLabel jLabel328;
    private javax.swing.JLabel jLabel329;
    private javax.swing.JLabel jLabel331;
    private javax.swing.JLabel jLabel332;
    private javax.swing.JLabel jLabel333;
    private javax.swing.JLabel jLabel334;
    private javax.swing.JLabel jLabel335;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JButton refreshbtn;
    // End of variables declaration//GEN-END:variables
}
