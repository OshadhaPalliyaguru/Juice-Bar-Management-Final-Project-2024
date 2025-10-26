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
import screens.Item_milk_shakes.E_Milkshake_reg;
import screens.Item_milk_shakes.E_Milkshake_update;
import screens.Item_milk_shakes.E_Milkshakes_del;
import screens.Item_milk_shakes.Milkshake_reg;
import screens.Item_milk_shakes.Milkshake_update;
import screens.Item_milk_shakes.Milkshakes_del;

/**
 *
 * @author User1
 */
public class E_milk_shakes extends javax.swing.JFrame {

    /**
     * Creates new form E_milk_shakes
     */
    public E_milk_shakes() {
        initComponents();
        productmilkshakedata1();
         productmilkshakedata2();
         productmilkshakedata3();
         productmilkshakedata4();
         productmilkshakedata5();
         productmilkshakedata6();
         productmilkshakedata7();
         productmilkshakedata8();
         productmilkshakedata9();
         productmilkshakedata10();
         productmilkshakedata11();
         productmilkshakedata12();
    }
               public void dbresetsmilkshakes(){
        
       try {
        Connection con = Dbconnection.Dbconnection();;
        Statement stmt = con.createStatement();

        String sqlSetNum = "SET @num := 0";
        stmt.execute(sqlSetNum);

        String sqlUpdateIds = "UPDATE milkshakes SET itemid = @num := (@num + 1)";
        stmt.execute(sqlUpdateIds);

        String sqlResetAutoIncrement = "ALTER TABLE milkshakes AUTO_INCREMENT = 1";
        stmt.execute(sqlResetAutoIncrement);

       

    } catch (Exception e) {
       JOptionPane.showMessageDialog(null, "Error resetting database: " + e.getMessage());
    }

    }
    
    
    
    
 public void productmilkshakedata1(){
    
        String sql = "Select * from  milkshakes where itemid = 1 ";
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
            milkshakepto1.setIcon(imageIcon);
    
    milkshakename1.setText(name);
    milkshaketype1.setText(type);
    milkshakeprice1.setText(String.valueOf(price)); 
    milkshakesupplier1.setText(String.valueOf(suppliyer)); 
    milkshakedescription1.setText(description);
    milkshakepto1.setIcon(imageIcon);
  
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
        
        public void productmilkshakedata2(){
    
        String sql = "Select * from  milkshakes where itemid = 2";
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
            milkshakepto2.setIcon(imageIcon);
    
    milkshakename2.setText(name);
    milkshaketype2.setText(type);
    milkshakeprice2.setText(String.valueOf(price)); 
    milkshakesupplier2.setText(String.valueOf(suppliyer)); 
    milkshakedescription2.setText(description);
    milkshakepto2.setIcon(imageIcon);
  
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
        
        public void productmilkshakedata3(){
    
        String sql = "Select * from  milkshakes where itemid = 3 ";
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
            milkshakepto3.setIcon(imageIcon);
    
    milkshakename3.setText(name);
    milkshaketype3.setText(type);
    milkshakeprice3.setText(String.valueOf(price)); 
    milkshakesupplier3.setText(String.valueOf(suppliyer)); 
    milkshakedescription3.setText(description);
    milkshakepto3.setIcon(imageIcon);
  
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
        
        public void productmilkshakedata4(){
    
        String sql = "Select * from  milkshakes where itemid = 4 ";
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
            milkshakepto4.setIcon(imageIcon);
    
    milkshakename4.setText(name);
    milkshaketype4.setText(type);
    milkshakeprice4.setText(String.valueOf(price)); 
    milkshakesupplier4.setText(String.valueOf(suppliyer)); 
    milkshakedescription4.setText(description);
    milkshakepto4.setIcon(imageIcon);
  
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
        
        public void productmilkshakedata5(){
    
        String sql = "Select * from  milkshakes where itemid = 5 ";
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
            milkshakepto5.setIcon(imageIcon);
    
    milkshakename5.setText(name);
    milkshaketype5.setText(type);
    milkshakeprice5.setText(String.valueOf(price)); 
    milkshakesupplier5.setText(String.valueOf(suppliyer)); 
    milkshakedescription5.setText(description);
    milkshakepto5.setIcon(imageIcon);
  
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
        
        public void productmilkshakedata6(){
    
        String sql = "Select * from  milkshakes where itemid = 6 ";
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
            milkshakepto6.setIcon(imageIcon);
    
    milkshakename6.setText(name);
    milkshaketype6.setText(type);
    milkshakeprice6.setText(String.valueOf(price)); 
    milkshakesupplier6.setText(String.valueOf(suppliyer)); 
    milkshakedescription6.setText(description);
    milkshakepto6.setIcon(imageIcon);
  
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
        
        public void productmilkshakedata7(){
    
        String sql = "Select * from  milkshakes where itemid = 7 ";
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
            milkshakepto7.setIcon(imageIcon);
    
    milkshakename7.setText(name);
    milkshaketype7.setText(type);
    milkshakeprice7.setText(String.valueOf(price)); 
    milkshakesupplier7.setText(String.valueOf(suppliyer)); 
    milkshakedescription7.setText(description);
    milkshakepto7.setIcon(imageIcon);
  
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
        
        public void productmilkshakedata8(){
    
        String sql = "Select * from  milkshakes where itemid = 8 ";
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
            milkshakepto8.setIcon(imageIcon);
    
    milkshakename8.setText(name);
    milkshaketype8.setText(type);
    milkshakeprice8.setText(String.valueOf(price)); 
    milkshakesupplier8.setText(String.valueOf(suppliyer)); 
    milkshakedescription8.setText(description);
    milkshakepto8.setIcon(imageIcon);
  
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
        
        public void productmilkshakedata9(){
    
        String sql = "Select * from  milkshakes where itemid = 9 ";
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
            milkshakepto9.setIcon(imageIcon);
    
    milkshakename9.setText(name);
    milkshaketype9.setText(type);
    milkshakeprice9.setText(String.valueOf(price)); 
    milkshakesupplier9.setText(String.valueOf(suppliyer)); 
    milkshakedescription9.setText(description);
    milkshakepto9.setIcon(imageIcon);
  
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
        
        public void productmilkshakedata10(){
    
        String sql = "Select * from  milkshakes where itemid = 10 ";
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
            milkshakepto10.setIcon(imageIcon);
    
    milkshakename10.setText(name);
    milkshaketype10.setText(type);
    milkshakeprice10.setText(String.valueOf(price)); 
    milkshakesupplier10.setText(String.valueOf(suppliyer)); 
    milkshakedescription10.setText(description);
    milkshakepto10.setIcon(imageIcon);
  
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
        
        public void productmilkshakedata11(){
    
        String sql = "Select * from  milkshakes where itemid = 11 ";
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
            milkshakepto11.setIcon(imageIcon);
    
    milkshakename11.setText(name);
    milkshaketype11.setText(type);
    milkshakeprice11.setText(String.valueOf(price)); 
    milkshakesupplier11.setText(String.valueOf(suppliyer)); 
    milkshakedescription11.setText(description);
    milkshakepto11.setIcon(imageIcon);
  
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
        
        public void productmilkshakedata12(){
    
        String sql = "Select * from  milkshakes where itemid = 12 ";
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
            milkshakepto12.setIcon(imageIcon);
    
    milkshakename12.setText(name);
    milkshaketype12.setText(type);
    milkshakeprice12.setText(String.valueOf(price)); 
    milkshakesupplier12.setText(String.valueOf(suppliyer)); 
    milkshakedescription12.setText(description);
    milkshakepto12.setIcon(imageIcon);
  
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
        jButton18 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jButton2 = new javax.swing.JButton();
        milkshakepto1 = new javax.swing.JLabel();
        jLabel341 = new javax.swing.JLabel();
        jLabel340 = new javax.swing.JLabel();
        jLabel339 = new javax.swing.JLabel();
        jLabel338 = new javax.swing.JLabel();
        jLabel337 = new javax.swing.JLabel();
        milkshakename1 = new javax.swing.JLabel();
        milkshaketype1 = new javax.swing.JLabel();
        milkshakeprice1 = new javax.swing.JLabel();
        milkshakesupplier1 = new javax.swing.JLabel();
        milkshakedescription1 = new javax.swing.JLabel();
        milkshakepto2 = new javax.swing.JLabel();
        jLabel347 = new javax.swing.JLabel();
        jLabel346 = new javax.swing.JLabel();
        jLabel345 = new javax.swing.JLabel();
        jLabel344 = new javax.swing.JLabel();
        jLabel343 = new javax.swing.JLabel();
        milkshakename2 = new javax.swing.JLabel();
        milkshaketype2 = new javax.swing.JLabel();
        milkshakeprice2 = new javax.swing.JLabel();
        milkshakesupplier2 = new javax.swing.JLabel();
        milkshakedescription2 = new javax.swing.JLabel();
        milkshakepto3 = new javax.swing.JLabel();
        jLabel353 = new javax.swing.JLabel();
        jLabel352 = new javax.swing.JLabel();
        jLabel351 = new javax.swing.JLabel();
        jLabel350 = new javax.swing.JLabel();
        jLabel349 = new javax.swing.JLabel();
        milkshakename3 = new javax.swing.JLabel();
        milkshaketype3 = new javax.swing.JLabel();
        milkshakeprice3 = new javax.swing.JLabel();
        milkshakesupplier3 = new javax.swing.JLabel();
        milkshakedescription3 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jLabel359 = new javax.swing.JLabel();
        jLabel358 = new javax.swing.JLabel();
        jLabel357 = new javax.swing.JLabel();
        milkshakepto4 = new javax.swing.JLabel();
        jLabel356 = new javax.swing.JLabel();
        jLabel355 = new javax.swing.JLabel();
        milkshakename4 = new javax.swing.JLabel();
        milkshaketype4 = new javax.swing.JLabel();
        milkshakeprice4 = new javax.swing.JLabel();
        milkshakesupplier4 = new javax.swing.JLabel();
        milkshakedescription4 = new javax.swing.JLabel();
        milkshakepto5 = new javax.swing.JLabel();
        jLabel365 = new javax.swing.JLabel();
        jLabel364 = new javax.swing.JLabel();
        jLabel363 = new javax.swing.JLabel();
        jLabel362 = new javax.swing.JLabel();
        jLabel361 = new javax.swing.JLabel();
        milkshakename5 = new javax.swing.JLabel();
        milkshaketype5 = new javax.swing.JLabel();
        milkshakeprice5 = new javax.swing.JLabel();
        milkshakesupplier5 = new javax.swing.JLabel();
        milkshakedescription5 = new javax.swing.JLabel();
        milkshakepto6 = new javax.swing.JLabel();
        jLabel371 = new javax.swing.JLabel();
        jLabel370 = new javax.swing.JLabel();
        jLabel369 = new javax.swing.JLabel();
        jLabel368 = new javax.swing.JLabel();
        jLabel367 = new javax.swing.JLabel();
        milkshakename6 = new javax.swing.JLabel();
        milkshaketype6 = new javax.swing.JLabel();
        milkshakeprice6 = new javax.swing.JLabel();
        milkshakesupplier6 = new javax.swing.JLabel();
        milkshakedescription6 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jButton8 = new javax.swing.JButton();
        jButton9 = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        milkshakepto9 = new javax.swing.JLabel();
        jLabel386 = new javax.swing.JLabel();
        jLabel387 = new javax.swing.JLabel();
        jLabel388 = new javax.swing.JLabel();
        jLabel389 = new javax.swing.JLabel();
        jLabel385 = new javax.swing.JLabel();
        milkshakedescription9 = new javax.swing.JLabel();
        milkshakesupplier9 = new javax.swing.JLabel();
        milkshakeprice9 = new javax.swing.JLabel();
        milkshaketype9 = new javax.swing.JLabel();
        milkshakename9 = new javax.swing.JLabel();
        milkshakepto8 = new javax.swing.JLabel();
        jLabel383 = new javax.swing.JLabel();
        jLabel382 = new javax.swing.JLabel();
        jLabel381 = new javax.swing.JLabel();
        jLabel380 = new javax.swing.JLabel();
        jLabel379 = new javax.swing.JLabel();
        milkshakedescription8 = new javax.swing.JLabel();
        milkshakesupplier8 = new javax.swing.JLabel();
        milkshakeprice8 = new javax.swing.JLabel();
        milkshaketype8 = new javax.swing.JLabel();
        milkshakename8 = new javax.swing.JLabel();
        milkshakepto7 = new javax.swing.JLabel();
        jLabel377 = new javax.swing.JLabel();
        jLabel376 = new javax.swing.JLabel();
        jLabel375 = new javax.swing.JLabel();
        jLabel374 = new javax.swing.JLabel();
        jLabel373 = new javax.swing.JLabel();
        milkshakedescription7 = new javax.swing.JLabel();
        milkshakesupplier7 = new javax.swing.JLabel();
        milkshakeprice7 = new javax.swing.JLabel();
        milkshaketype7 = new javax.swing.JLabel();
        milkshakename7 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jButton10 = new javax.swing.JButton();
        jButton11 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        milkshakepto10 = new javax.swing.JLabel();
        jLabel392 = new javax.swing.JLabel();
        jLabel393 = new javax.swing.JLabel();
        jLabel394 = new javax.swing.JLabel();
        jLabel395 = new javax.swing.JLabel();
        jLabel391 = new javax.swing.JLabel();
        milkshakename10 = new javax.swing.JLabel();
        milkshaketype10 = new javax.swing.JLabel();
        milkshakeprice10 = new javax.swing.JLabel();
        milkshakesupplier10 = new javax.swing.JLabel();
        milkshakedescription10 = new javax.swing.JLabel();
        milkshakepto11 = new javax.swing.JLabel();
        jLabel401 = new javax.swing.JLabel();
        jLabel400 = new javax.swing.JLabel();
        jLabel399 = new javax.swing.JLabel();
        jLabel398 = new javax.swing.JLabel();
        jLabel397 = new javax.swing.JLabel();
        milkshakename11 = new javax.swing.JLabel();
        milkshaketype11 = new javax.swing.JLabel();
        milkshakeprice11 = new javax.swing.JLabel();
        milkshakesupplier11 = new javax.swing.JLabel();
        milkshakedescription11 = new javax.swing.JLabel();
        milkshakepto12 = new javax.swing.JLabel();
        jLabel407 = new javax.swing.JLabel();
        jLabel406 = new javax.swing.JLabel();
        jLabel405 = new javax.swing.JLabel();
        jLabel404 = new javax.swing.JLabel();
        jLabel403 = new javax.swing.JLabel();
        milkshakename12 = new javax.swing.JLabel();
        milkshaketype12 = new javax.swing.JLabel();
        milkshakeprice12 = new javax.swing.JLabel();
        milkshakesupplier12 = new javax.swing.JLabel();
        milkshakedescription12 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jButton12 = new javax.swing.JButton();
        jButton13 = new javax.swing.JButton();
        jPanel8 = new javax.swing.JPanel();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jButton14 = new javax.swing.JButton();
        jButton15 = new javax.swing.JButton();
        jPanel7 = new javax.swing.JPanel();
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

        jButton18.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/menu/Menu Buttons/closebutton.png"))); // NOI18N
        jButton18.setBorder(null);
        jButton18.setBorderPainted(false);
        jButton18.setContentAreaFilled(false);
        jButton18.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton18ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton18, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 740, -1, -1));

        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Milk Shakes/Milk shakes Assets/milk shakes buttons/registerbtn.png"))); // NOI18N
        jButton3.setBorder(null);
        jButton3.setBorderPainted(false);
        jButton3.setContentAreaFilled(false);
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 490, -1, -1));

        jButton4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Milk Shakes/Milk shakes Assets/milk shakes buttons/updatebtn.png"))); // NOI18N
        jButton4.setBorder(null);
        jButton4.setBorderPainted(false);
        jButton4.setContentAreaFilled(false);
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 550, -1, -1));

        jButton5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Milk Shakes/Milk shakes Assets/milk shakes buttons/deletebtn.png"))); // NOI18N
        jButton5.setBorder(null);
        jButton5.setBorderPainted(false);
        jButton5.setContentAreaFilled(false);
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 610, -1, -1));

        jButton6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Milk Shakes/Milk shakes Assets/milk shakes buttons/manageitemsbtn.png"))); // NOI18N
        jButton6.setBorder(null);
        jButton6.setBorderPainted(false);
        jButton6.setContentAreaFilled(false);
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 290, -1, -1));

        jPanel2.setLayout(new java.awt.CardLayout());

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Milk Shakes/Milk shakes Assets/milk shakes buttons/nextbtn.png"))); // NOI18N
        jButton2.setBorder(null);
        jButton2.setBorderPainted(false);
        jButton2.setContentAreaFilled(false);
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel6.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(780, 930, -1, -1));
        jPanel6.add(milkshakepto1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 100, 240, 250));

        jLabel341.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel341.setText("PRODUCT NAME");
        jPanel6.add(jLabel341, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 110, -1, -1));

        jLabel340.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel340.setText("TYPE");
        jPanel6.add(jLabel340, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 140, -1, -1));

        jLabel339.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel339.setText("PRICE");
        jPanel6.add(jLabel339, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 170, -1, -1));

        jLabel338.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel338.setText("SUPPLIER");
        jPanel6.add(jLabel338, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 200, -1, -1));

        jLabel337.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel337.setText("DESCRIPTION");
        jPanel6.add(jLabel337, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 230, -1, -1));

        milkshakename1.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakename1.setText("PRODUCT NAME");
        jPanel6.add(milkshakename1, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 110, -1, -1));

        milkshaketype1.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshaketype1.setText("TYPE");
        jPanel6.add(milkshaketype1, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 140, -1, -1));

        milkshakeprice1.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakeprice1.setText("PRICE");
        jPanel6.add(milkshakeprice1, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 170, -1, -1));

        milkshakesupplier1.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakesupplier1.setText("SUPPLIER");
        jPanel6.add(milkshakesupplier1, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 200, -1, -1));

        milkshakedescription1.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakedescription1.setText("DESCRIPTION");
        milkshakedescription1.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jPanel6.add(milkshakedescription1, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 230, 530, 90));
        jPanel6.add(milkshakepto2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 380, 240, 250));

        jLabel347.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel347.setText("PRODUCT NAME");
        jPanel6.add(jLabel347, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 390, -1, -1));

        jLabel346.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel346.setText("TYPE");
        jPanel6.add(jLabel346, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 420, -1, -1));

        jLabel345.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel345.setText("PRICE");
        jPanel6.add(jLabel345, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 450, -1, -1));

        jLabel344.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel344.setText("SUPPLIER");
        jPanel6.add(jLabel344, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 480, -1, -1));

        jLabel343.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel343.setText("DESCRIPTION");
        jPanel6.add(jLabel343, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 510, -1, -1));

        milkshakename2.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakename2.setText("PRODUCT NAME");
        jPanel6.add(milkshakename2, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 390, -1, -1));

        milkshaketype2.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshaketype2.setText("TYPE");
        jPanel6.add(milkshaketype2, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 420, -1, -1));

        milkshakeprice2.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakeprice2.setText("PRICE");
        jPanel6.add(milkshakeprice2, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 450, -1, -1));

        milkshakesupplier2.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakesupplier2.setText("SUPPLIER");
        jPanel6.add(milkshakesupplier2, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 480, -1, -1));

        milkshakedescription2.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakedescription2.setText("DESCRIPTION");
        milkshakedescription2.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jPanel6.add(milkshakedescription2, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 510, 530, 90));
        jPanel6.add(milkshakepto3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 650, 240, 250));

        jLabel353.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel353.setText("PRODUCT NAME");
        jPanel6.add(jLabel353, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 660, -1, -1));

        jLabel352.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel352.setText("TYPE");
        jPanel6.add(jLabel352, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 690, -1, -1));

        jLabel351.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel351.setText("PRICE");
        jPanel6.add(jLabel351, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 720, -1, -1));

        jLabel350.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel350.setText("SUPPLIER");
        jPanel6.add(jLabel350, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 750, -1, -1));

        jLabel349.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel349.setText("DESCRIPTION");
        jPanel6.add(jLabel349, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 780, -1, -1));

        milkshakename3.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakename3.setText("PRODUCT NAME");
        jPanel6.add(milkshakename3, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 660, -1, -1));

        milkshaketype3.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshaketype3.setText("TYPE");
        jPanel6.add(milkshaketype3, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 690, -1, -1));

        milkshakeprice3.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakeprice3.setText("PRICE");
        jPanel6.add(milkshakeprice3, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 720, -1, -1));

        milkshakesupplier3.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakesupplier3.setText("SUPPLIER");
        jPanel6.add(milkshakesupplier3, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 750, -1, -1));

        milkshakedescription3.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakedescription3.setText("DESCRIPTION");
        milkshakedescription3.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jPanel6.add(milkshakedescription3, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 780, 530, 90));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Milk Shakes/Milk shakes Assets/milkshakes images/Item details bar.png"))); // NOI18N
        jPanel6.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 360, -1, -1));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Milk Shakes/Milk shakes Assets/milkshakes images/Item details bar.png"))); // NOI18N
        jPanel6.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 640, -1, -1));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Milk Shakes/Milk shakes Assets/milkshakes images/Item details bar.png"))); // NOI18N
        jPanel6.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, -1, -1));

        jLabel7.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel7.setText("MILK SHAKES");
        jPanel6.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, -1, -1));

        jLabel8.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel8.setText("1");
        jPanel6.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(990, 30, -1, -1));

        jPanel2.add(jPanel6, "card5");

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel359.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel359.setText("PRODUCT NAME");
        jPanel5.add(jLabel359, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 110, -1, -1));

        jLabel358.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel358.setText("TYPE");
        jPanel5.add(jLabel358, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 140, -1, -1));

        jLabel357.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel357.setText("PRICE");
        jPanel5.add(jLabel357, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 170, -1, -1));
        jPanel5.add(milkshakepto4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 100, 240, 250));

        jLabel356.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel356.setText("SUPPLIER");
        jPanel5.add(jLabel356, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 200, -1, -1));

        jLabel355.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel355.setText("DESCRIPTION");
        jPanel5.add(jLabel355, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 230, -1, -1));

        milkshakename4.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakename4.setText("PRODUCT NAME");
        jPanel5.add(milkshakename4, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 110, -1, -1));

        milkshaketype4.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshaketype4.setText("TYPE");
        jPanel5.add(milkshaketype4, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 140, -1, -1));

        milkshakeprice4.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakeprice4.setText("PRICE");
        jPanel5.add(milkshakeprice4, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 170, -1, -1));

        milkshakesupplier4.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakesupplier4.setText("SUPPLIER");
        jPanel5.add(milkshakesupplier4, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 200, -1, -1));

        milkshakedescription4.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakedescription4.setText("DESCRIPTION");
        milkshakedescription4.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jPanel5.add(milkshakedescription4, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 230, 530, 90));
        jPanel5.add(milkshakepto5, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 380, 240, 250));

        jLabel365.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel365.setText("PRODUCT NAME");
        jPanel5.add(jLabel365, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 390, -1, -1));

        jLabel364.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel364.setText("TYPE");
        jPanel5.add(jLabel364, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 420, -1, -1));

        jLabel363.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel363.setText("PRICE");
        jPanel5.add(jLabel363, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 450, -1, -1));

        jLabel362.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel362.setText("SUPPLIER");
        jPanel5.add(jLabel362, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 480, -1, -1));

        jLabel361.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel361.setText("DESCRIPTION");
        jPanel5.add(jLabel361, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 510, -1, -1));

        milkshakename5.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakename5.setText("PRODUCT NAME");
        jPanel5.add(milkshakename5, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 390, -1, -1));

        milkshaketype5.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshaketype5.setText("TYPE");
        jPanel5.add(milkshaketype5, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 420, -1, -1));

        milkshakeprice5.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakeprice5.setText("PRICE");
        jPanel5.add(milkshakeprice5, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 450, -1, -1));

        milkshakesupplier5.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakesupplier5.setText("SUPPLIER");
        jPanel5.add(milkshakesupplier5, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 480, -1, -1));

        milkshakedescription5.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakedescription5.setText("DESCRIPTION");
        milkshakedescription5.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jPanel5.add(milkshakedescription5, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 510, 530, 90));
        jPanel5.add(milkshakepto6, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 650, 240, 250));

        jLabel371.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel371.setText("PRODUCT NAME");
        jPanel5.add(jLabel371, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 660, -1, -1));

        jLabel370.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel370.setText("TYPE");
        jPanel5.add(jLabel370, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 690, -1, -1));

        jLabel369.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel369.setText("PRICE");
        jPanel5.add(jLabel369, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 720, -1, -1));

        jLabel368.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel368.setText("SUPPLIER");
        jPanel5.add(jLabel368, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 750, -1, -1));

        jLabel367.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel367.setText("DESCRIPTION");
        jPanel5.add(jLabel367, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 780, -1, -1));

        milkshakename6.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakename6.setText("PRODUCT NAME");
        jPanel5.add(milkshakename6, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 660, -1, -1));

        milkshaketype6.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshaketype6.setText("TYPE");
        jPanel5.add(milkshaketype6, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 690, -1, -1));

        milkshakeprice6.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakeprice6.setText("PRICE");
        jPanel5.add(milkshakeprice6, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 720, -1, -1));

        milkshakesupplier6.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakesupplier6.setText("SUPPLIER");
        jPanel5.add(milkshakesupplier6, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 750, -1, -1));

        milkshakedescription6.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakedescription6.setText("DESCRIPTION");
        milkshakedescription6.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jPanel5.add(milkshakedescription6, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 780, 530, 90));

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Milk Shakes/Milk shakes Assets/milkshakes images/Item details bar.png"))); // NOI18N
        jPanel5.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 640, -1, -1));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Milk Shakes/Milk shakes Assets/milkshakes images/Item details bar.png"))); // NOI18N
        jPanel5.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 360, -1, -1));

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Milk Shakes/Milk shakes Assets/milkshakes images/Item details bar.png"))); // NOI18N
        jPanel5.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, -1, -1));

        jLabel10.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel10.setText("MILK SHAKES");
        jPanel5.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, -1, -1));

        jLabel11.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel11.setText("2");
        jPanel5.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(990, 30, -1, -1));

        jButton8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Milk Shakes/Milk shakes Assets/milk shakes buttons/backbtn.png"))); // NOI18N
        jButton8.setBorder(null);
        jButton8.setBorderPainted(false);
        jButton8.setContentAreaFilled(false);
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });
        jPanel5.add(jButton8, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 930, -1, -1));

        jButton9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Milk Shakes/Milk shakes Assets/milk shakes buttons/nextbtn.png"))); // NOI18N
        jButton9.setBorder(null);
        jButton9.setBorderPainted(false);
        jButton9.setContentAreaFilled(false);
        jButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton9ActionPerformed(evt);
            }
        });
        jPanel5.add(jButton9, new org.netbeans.lib.awtextra.AbsoluteConstraints(780, 930, -1, -1));

        jPanel2.add(jPanel5, "card4");

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel4.add(milkshakepto9, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 640, 240, 250));

        jLabel386.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel386.setText("PRODUCT NAME");
        jPanel4.add(jLabel386, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 650, -1, -1));

        jLabel387.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel387.setText("TYPE");
        jPanel4.add(jLabel387, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 680, -1, -1));

        jLabel388.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel388.setText("PRICE");
        jPanel4.add(jLabel388, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 710, -1, -1));

        jLabel389.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel389.setText("SUPPLIER");
        jPanel4.add(jLabel389, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 740, -1, -1));

        jLabel385.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel385.setText("DESCRIPTION");
        jPanel4.add(jLabel385, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 770, -1, -1));

        milkshakedescription9.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakedescription9.setText("DESCRIPTION");
        milkshakedescription9.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jPanel4.add(milkshakedescription9, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 770, 530, 90));

        milkshakesupplier9.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakesupplier9.setText("SUPPLIER");
        jPanel4.add(milkshakesupplier9, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 740, -1, -1));

        milkshakeprice9.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakeprice9.setText("PRICE");
        jPanel4.add(milkshakeprice9, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 710, -1, -1));

        milkshaketype9.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshaketype9.setText("TYPE");
        jPanel4.add(milkshaketype9, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 680, -1, -1));

        milkshakename9.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakename9.setText("PRODUCT NAME");
        jPanel4.add(milkshakename9, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 650, -1, -1));
        jPanel4.add(milkshakepto8, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 360, 240, 250));

        jLabel383.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel383.setText("PRODUCT NAME");
        jPanel4.add(jLabel383, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 370, -1, -1));

        jLabel382.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel382.setText("TYPE");
        jPanel4.add(jLabel382, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 400, -1, -1));

        jLabel381.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel381.setText("PRICE");
        jPanel4.add(jLabel381, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 430, -1, -1));

        jLabel380.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel380.setText("SUPPLIER");
        jPanel4.add(jLabel380, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 460, -1, -1));

        jLabel379.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel379.setText("DESCRIPTION");
        jPanel4.add(jLabel379, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 490, -1, -1));

        milkshakedescription8.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakedescription8.setText("DESCRIPTION");
        milkshakedescription8.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jPanel4.add(milkshakedescription8, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 490, 530, 90));

        milkshakesupplier8.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakesupplier8.setText("SUPPLIER");
        jPanel4.add(milkshakesupplier8, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 460, -1, -1));

        milkshakeprice8.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakeprice8.setText("PRICE");
        jPanel4.add(milkshakeprice8, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 430, -1, -1));

        milkshaketype8.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshaketype8.setText("TYPE");
        jPanel4.add(milkshaketype8, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 400, -1, -1));

        milkshakename8.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakename8.setText("PRODUCT NAME");
        jPanel4.add(milkshakename8, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 370, -1, -1));
        jPanel4.add(milkshakepto7, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 80, 240, 250));

        jLabel377.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel377.setText("PRODUCT NAME");
        jPanel4.add(jLabel377, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 90, -1, -1));

        jLabel376.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel376.setText("TYPE");
        jPanel4.add(jLabel376, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 120, -1, -1));

        jLabel375.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel375.setText("PRICE");
        jPanel4.add(jLabel375, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 150, -1, -1));

        jLabel374.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel374.setText("SUPPLIER");
        jPanel4.add(jLabel374, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 180, -1, -1));

        jLabel373.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel373.setText("DESCRIPTION");
        jPanel4.add(jLabel373, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 210, -1, -1));

        milkshakedescription7.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakedescription7.setText("DESCRIPTION");
        milkshakedescription7.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jPanel4.add(milkshakedescription7, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 210, 530, 90));

        milkshakesupplier7.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakesupplier7.setText("SUPPLIER");
        jPanel4.add(milkshakesupplier7, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 180, -1, -1));

        milkshakeprice7.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakeprice7.setText("PRICE");
        jPanel4.add(milkshakeprice7, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 150, -1, -1));

        milkshaketype7.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshaketype7.setText("TYPE");
        jPanel4.add(milkshaketype7, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 120, -1, -1));

        milkshakename7.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakename7.setText("PRODUCT NAME");
        jPanel4.add(milkshakename7, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 90, -1, -1));

        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Milk Shakes/Milk shakes Assets/milkshakes images/Item details bar.png"))); // NOI18N
        jPanel4.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 640, -1, -1));

        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Milk Shakes/Milk shakes Assets/milkshakes images/Item details bar.png"))); // NOI18N
        jPanel4.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 360, -1, -1));

        jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Milk Shakes/Milk shakes Assets/milkshakes images/Item details bar.png"))); // NOI18N
        jPanel4.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, -1, -1));

        jLabel15.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel15.setText("MILK SHAKES");
        jPanel4.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, -1, -1));

        jLabel16.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel16.setText("3");
        jPanel4.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(990, 30, -1, -1));

        jButton10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Milk Shakes/Milk shakes Assets/milk shakes buttons/backbtn.png"))); // NOI18N
        jButton10.setBorder(null);
        jButton10.setBorderPainted(false);
        jButton10.setContentAreaFilled(false);
        jButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton10ActionPerformed(evt);
            }
        });
        jPanel4.add(jButton10, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 930, -1, -1));

        jButton11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Milk Shakes/Milk shakes Assets/milk shakes buttons/nextbtn.png"))); // NOI18N
        jButton11.setBorder(null);
        jButton11.setBorderPainted(false);
        jButton11.setContentAreaFilled(false);
        jButton11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton11ActionPerformed(evt);
            }
        });
        jPanel4.add(jButton11, new org.netbeans.lib.awtextra.AbsoluteConstraints(780, 930, -1, -1));

        jPanel2.add(jPanel4, "card3");

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel3.add(milkshakepto10, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 90, 240, 250));

        jLabel392.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel392.setText("PRODUCT NAME");
        jPanel3.add(jLabel392, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 100, -1, -1));

        jLabel393.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel393.setText("TYPE");
        jPanel3.add(jLabel393, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 130, -1, -1));

        jLabel394.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel394.setText("PRICE");
        jPanel3.add(jLabel394, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 160, -1, -1));

        jLabel395.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel395.setText("SUPPLIER");
        jPanel3.add(jLabel395, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 190, -1, -1));

        jLabel391.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel391.setText("DESCRIPTION");
        jPanel3.add(jLabel391, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 220, -1, -1));

        milkshakename10.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakename10.setText("PRODUCT NAME");
        jPanel3.add(milkshakename10, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 100, -1, -1));

        milkshaketype10.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshaketype10.setText("TYPE");
        jPanel3.add(milkshaketype10, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 130, -1, -1));

        milkshakeprice10.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakeprice10.setText("PRICE");
        jPanel3.add(milkshakeprice10, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 160, -1, -1));

        milkshakesupplier10.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakesupplier10.setText("SUPPLIER");
        jPanel3.add(milkshakesupplier10, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 190, -1, -1));

        milkshakedescription10.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakedescription10.setText("DESCRIPTION");
        milkshakedescription10.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jPanel3.add(milkshakedescription10, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 220, 530, 90));
        jPanel3.add(milkshakepto11, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 360, 240, 250));

        jLabel401.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel401.setText("PRODUCT NAME");
        jPanel3.add(jLabel401, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 370, -1, -1));

        jLabel400.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel400.setText("TYPE");
        jPanel3.add(jLabel400, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 400, -1, -1));

        jLabel399.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel399.setText("PRICE");
        jPanel3.add(jLabel399, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 430, -1, -1));

        jLabel398.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel398.setText("SUPPLIER");
        jPanel3.add(jLabel398, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 460, -1, -1));

        jLabel397.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel397.setText("DESCRIPTION");
        jPanel3.add(jLabel397, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 490, -1, -1));

        milkshakename11.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakename11.setText("PRODUCT NAME");
        jPanel3.add(milkshakename11, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 370, -1, -1));

        milkshaketype11.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshaketype11.setText("TYPE");
        jPanel3.add(milkshaketype11, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 400, -1, -1));

        milkshakeprice11.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakeprice11.setText("PRICE");
        jPanel3.add(milkshakeprice11, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 430, -1, -1));

        milkshakesupplier11.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakesupplier11.setText("SUPPLIER");
        jPanel3.add(milkshakesupplier11, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 460, -1, -1));

        milkshakedescription11.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakedescription11.setText("DESCRIPTION");
        milkshakedescription11.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jPanel3.add(milkshakedescription11, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 490, 530, 90));
        jPanel3.add(milkshakepto12, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 640, 240, 250));

        jLabel407.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel407.setText("PRODUCT NAME");
        jPanel3.add(jLabel407, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 650, -1, -1));

        jLabel406.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel406.setText("TYPE");
        jPanel3.add(jLabel406, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 680, -1, -1));

        jLabel405.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel405.setText("PRICE");
        jPanel3.add(jLabel405, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 710, -1, -1));

        jLabel404.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel404.setText("SUPPLIER");
        jPanel3.add(jLabel404, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 740, -1, -1));

        jLabel403.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel403.setText("DESCRIPTION");
        jPanel3.add(jLabel403, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 770, -1, -1));

        milkshakename12.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakename12.setText("PRODUCT NAME");
        jPanel3.add(milkshakename12, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 650, -1, -1));

        milkshaketype12.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshaketype12.setText("TYPE");
        jPanel3.add(milkshaketype12, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 680, -1, -1));

        milkshakeprice12.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakeprice12.setText("PRICE");
        jPanel3.add(milkshakeprice12, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 710, -1, -1));

        milkshakesupplier12.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakesupplier12.setText("SUPPLIER");
        jPanel3.add(milkshakesupplier12, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 740, -1, -1));

        milkshakedescription12.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        milkshakedescription12.setText("DESCRIPTION");
        milkshakedescription12.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jPanel3.add(milkshakedescription12, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 770, 530, 90));

        jLabel17.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Milk Shakes/Milk shakes Assets/milkshakes images/Item details bar.png"))); // NOI18N
        jPanel3.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 640, -1, -1));

        jLabel18.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Milk Shakes/Milk shakes Assets/milkshakes images/Item details bar.png"))); // NOI18N
        jPanel3.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 360, -1, -1));

        jLabel19.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Milk Shakes/Milk shakes Assets/milkshakes images/Item details bar.png"))); // NOI18N
        jPanel3.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, -1, -1));

        jLabel20.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel20.setText("MILK SHAKES");
        jPanel3.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, -1, -1));

        jLabel21.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel21.setText("4");
        jPanel3.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(990, 30, -1, -1));

        jButton12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Milk Shakes/Milk shakes Assets/milk shakes buttons/backbtn.png"))); // NOI18N
        jButton12.setBorder(null);
        jButton12.setBorderPainted(false);
        jButton12.setContentAreaFilled(false);
        jButton12.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton12ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton12, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 930, -1, -1));

        jButton13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Milk Shakes/Milk shakes Assets/milk shakes buttons/nextbtn.png"))); // NOI18N
        jButton13.setBorder(null);
        jButton13.setBorderPainted(false);
        jButton13.setContentAreaFilled(false);
        jButton13.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton13ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton13, new org.netbeans.lib.awtextra.AbsoluteConstraints(780, 930, -1, -1));

        jPanel2.add(jPanel3, "card2");

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));
        jPanel8.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel22.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Milk Shakes/Milk shakes Assets/milkshakes images/Item details bar.png"))); // NOI18N
        jPanel8.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 640, -1, -1));

        jLabel23.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Milk Shakes/Milk shakes Assets/milkshakes images/Item details bar.png"))); // NOI18N
        jPanel8.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 360, -1, -1));

        jLabel24.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Milk Shakes/Milk shakes Assets/milkshakes images/Item details bar.png"))); // NOI18N
        jPanel8.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, -1, -1));

        jLabel25.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel25.setText("MILK SHAKES");
        jPanel8.add(jLabel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, -1, -1));

        jLabel26.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel26.setText("5");
        jPanel8.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(990, 30, -1, -1));

        jButton14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Milk Shakes/Milk shakes Assets/milk shakes buttons/backbtn.png"))); // NOI18N
        jButton14.setBorder(null);
        jButton14.setBorderPainted(false);
        jButton14.setContentAreaFilled(false);
        jButton14.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton14ActionPerformed(evt);
            }
        });
        jPanel8.add(jButton14, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 930, -1, -1));

        jButton15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Milk Shakes/Milk shakes Assets/milk shakes buttons/nextbtn.png"))); // NOI18N
        jButton15.setBorder(null);
        jButton15.setBorderPainted(false);
        jButton15.setContentAreaFilled(false);
        jButton15.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton15ActionPerformed(evt);
            }
        });
        jPanel8.add(jButton15, new org.netbeans.lib.awtextra.AbsoluteConstraints(780, 930, -1, -1));

        jPanel2.add(jPanel8, "card7");

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel27.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Milk Shakes/Milk shakes Assets/milkshakes images/Item details bar.png"))); // NOI18N
        jPanel7.add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 640, -1, -1));

        jLabel28.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Milk Shakes/Milk shakes Assets/milkshakes images/Item details bar.png"))); // NOI18N
        jPanel7.add(jLabel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 360, -1, -1));

        jLabel29.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Milk Shakes/Milk shakes Assets/milkshakes images/Item details bar.png"))); // NOI18N
        jPanel7.add(jLabel29, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, -1, -1));

        jLabel30.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel30.setText("MILK SHAKES");
        jPanel7.add(jLabel30, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, -1, -1));

        jLabel31.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel31.setText("6");
        jPanel7.add(jLabel31, new org.netbeans.lib.awtextra.AbsoluteConstraints(990, 30, -1, -1));

        jButton16.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Milk Shakes/Milk shakes Assets/milk shakes buttons/backbtn.png"))); // NOI18N
        jButton16.setBorder(null);
        jButton16.setBorderPainted(false);
        jButton16.setContentAreaFilled(false);
        jButton16.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton16ActionPerformed(evt);
            }
        });
        jPanel7.add(jButton16, new org.netbeans.lib.awtextra.AbsoluteConstraints(780, 930, -1, -1));

        jPanel2.add(jPanel7, "card6");

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 0, 1070, 1020));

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
        jPanel1.add(refreshbtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 860, -1, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Milk Shakes/Milk shakes Assets/milkshakes images/All_background.png"))); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton18ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton18ActionPerformed

        int response = JOptionPane.showConfirmDialog(null, "Are You Sure To Close The Application?", "Confirm",
            JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (response == JOptionPane.YES_OPTION) {

            System.exit(0);

        }else if (response == JOptionPane.NO_OPTION) {

        }else{}
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton18ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        E_Milkshake_reg mkreg = new  E_Milkshake_reg ();
        mkreg.setVisible(true);
        this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        E_Milkshake_update mkup = new  E_Milkshake_update ();
        mkup.setVisible(true);
        this.dispose();          // TODO add your handling code here:
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        E_Milkshakes_del mkdel = new E_Milkshakes_del() ;
        mkdel.setVisible(true);
        this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        Emp_dash edash = new  Emp_dash ();
        edash.setVisible(true);
        this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        jPanel6.setVisible(false);
        jPanel5.setVisible(true);
        jPanel4.setVisible(false);
        jPanel3.setVisible(false);
        jPanel8.setVisible(false);
        jPanel7.setVisible(false); // TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        jPanel6.setVisible(true);
        jPanel5.setVisible(false);
        jPanel4.setVisible(false);
        jPanel3.setVisible(false);
        jPanel8.setVisible(false);
        jPanel7.setVisible(false);        // TODO add your handling code here:
    }//GEN-LAST:event_jButton8ActionPerformed

    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton9ActionPerformed
        jPanel6.setVisible(false);
        jPanel5.setVisible(false);
        jPanel4.setVisible(true);
        jPanel3.setVisible(false);
        jPanel8.setVisible(false);
        jPanel7.setVisible(false);        // TODO add your handling code here:
    }//GEN-LAST:event_jButton9ActionPerformed

    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton10ActionPerformed
        jPanel6.setVisible(false);
        jPanel5.setVisible(true);
        jPanel4.setVisible(false);
        jPanel3.setVisible(false);
        jPanel8.setVisible(false);
        jPanel7.setVisible(false);        // TODO add your handling code here:
    }//GEN-LAST:event_jButton10ActionPerformed

    private void jButton11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton11ActionPerformed
        jPanel6.setVisible(false);
        jPanel5.setVisible(false);
        jPanel4.setVisible(false);
        jPanel3.setVisible(true);
        jPanel8.setVisible(false);
        jPanel7.setVisible(false);        // TODO add your handling code here:
    }//GEN-LAST:event_jButton11ActionPerformed

    private void jButton12ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton12ActionPerformed
        jPanel6.setVisible(false);
        jPanel5.setVisible(false);
        jPanel4.setVisible(true);
        jPanel3.setVisible(false);
        jPanel8.setVisible(false);
        jPanel7.setVisible(false);        // TODO add your handling code here:
    }//GEN-LAST:event_jButton12ActionPerformed

    private void jButton13ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton13ActionPerformed
        jPanel6.setVisible(false);
        jPanel5.setVisible(false);
        jPanel4.setVisible(false);
        jPanel3.setVisible(false);
        jPanel8.setVisible(true);
        jPanel7.setVisible(false);        // TODO add your handling code here:
    }//GEN-LAST:event_jButton13ActionPerformed

    private void jButton14ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton14ActionPerformed
        jPanel6.setVisible(false);
        jPanel5.setVisible(false);
        jPanel4.setVisible(false);
        jPanel3.setVisible(true);
        jPanel8.setVisible(false);
        jPanel7.setVisible(false);        // TODO add your handling code here:
    }//GEN-LAST:event_jButton14ActionPerformed

    private void jButton15ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton15ActionPerformed
        jPanel6.setVisible(false);
        jPanel5.setVisible(false);
        jPanel4.setVisible(false);
        jPanel3.setVisible(false);
        jPanel8.setVisible(false);
        jPanel7.setVisible(true);        // TODO add your handling code here:
    }//GEN-LAST:event_jButton15ActionPerformed

    private void jButton16ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton16ActionPerformed
        jPanel6.setVisible(false);
        jPanel5.setVisible(false);
        jPanel4.setVisible(false);
        jPanel3.setVisible(false);
        jPanel8.setVisible(true);
        jPanel7.setVisible(false);        // TODO add your handling code here:
    }//GEN-LAST:event_jButton16ActionPerformed

    private void refreshbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_refreshbtnActionPerformed
        int response = JOptionPane.showConfirmDialog(null, "Are You Sure To Refresh The Application?", "Confirm",
            JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (response == JOptionPane.YES_OPTION) {

            dbresetsmilkshakes();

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
            java.util.logging.Logger.getLogger(E_milk_shakes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(E_milk_shakes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(E_milk_shakes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(E_milk_shakes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new E_milk_shakes().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton12;
    private javax.swing.JButton jButton13;
    private javax.swing.JButton jButton14;
    private javax.swing.JButton jButton15;
    private javax.swing.JButton jButton16;
    private javax.swing.JButton jButton18;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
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
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel337;
    private javax.swing.JLabel jLabel338;
    private javax.swing.JLabel jLabel339;
    private javax.swing.JLabel jLabel340;
    private javax.swing.JLabel jLabel341;
    private javax.swing.JLabel jLabel343;
    private javax.swing.JLabel jLabel344;
    private javax.swing.JLabel jLabel345;
    private javax.swing.JLabel jLabel346;
    private javax.swing.JLabel jLabel347;
    private javax.swing.JLabel jLabel349;
    private javax.swing.JLabel jLabel350;
    private javax.swing.JLabel jLabel351;
    private javax.swing.JLabel jLabel352;
    private javax.swing.JLabel jLabel353;
    private javax.swing.JLabel jLabel355;
    private javax.swing.JLabel jLabel356;
    private javax.swing.JLabel jLabel357;
    private javax.swing.JLabel jLabel358;
    private javax.swing.JLabel jLabel359;
    private javax.swing.JLabel jLabel361;
    private javax.swing.JLabel jLabel362;
    private javax.swing.JLabel jLabel363;
    private javax.swing.JLabel jLabel364;
    private javax.swing.JLabel jLabel365;
    private javax.swing.JLabel jLabel367;
    private javax.swing.JLabel jLabel368;
    private javax.swing.JLabel jLabel369;
    private javax.swing.JLabel jLabel370;
    private javax.swing.JLabel jLabel371;
    private javax.swing.JLabel jLabel373;
    private javax.swing.JLabel jLabel374;
    private javax.swing.JLabel jLabel375;
    private javax.swing.JLabel jLabel376;
    private javax.swing.JLabel jLabel377;
    private javax.swing.JLabel jLabel379;
    private javax.swing.JLabel jLabel380;
    private javax.swing.JLabel jLabel381;
    private javax.swing.JLabel jLabel382;
    private javax.swing.JLabel jLabel383;
    private javax.swing.JLabel jLabel385;
    private javax.swing.JLabel jLabel386;
    private javax.swing.JLabel jLabel387;
    private javax.swing.JLabel jLabel388;
    private javax.swing.JLabel jLabel389;
    private javax.swing.JLabel jLabel391;
    private javax.swing.JLabel jLabel392;
    private javax.swing.JLabel jLabel393;
    private javax.swing.JLabel jLabel394;
    private javax.swing.JLabel jLabel395;
    private javax.swing.JLabel jLabel397;
    private javax.swing.JLabel jLabel398;
    private javax.swing.JLabel jLabel399;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel400;
    private javax.swing.JLabel jLabel401;
    private javax.swing.JLabel jLabel403;
    private javax.swing.JLabel jLabel404;
    private javax.swing.JLabel jLabel405;
    private javax.swing.JLabel jLabel406;
    private javax.swing.JLabel jLabel407;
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
    private javax.swing.JLabel milkshakedescription1;
    private javax.swing.JLabel milkshakedescription10;
    private javax.swing.JLabel milkshakedescription11;
    private javax.swing.JLabel milkshakedescription12;
    private javax.swing.JLabel milkshakedescription2;
    private javax.swing.JLabel milkshakedescription3;
    private javax.swing.JLabel milkshakedescription4;
    private javax.swing.JLabel milkshakedescription5;
    private javax.swing.JLabel milkshakedescription6;
    private javax.swing.JLabel milkshakedescription7;
    private javax.swing.JLabel milkshakedescription8;
    private javax.swing.JLabel milkshakedescription9;
    private javax.swing.JLabel milkshakename1;
    private javax.swing.JLabel milkshakename10;
    private javax.swing.JLabel milkshakename11;
    private javax.swing.JLabel milkshakename12;
    private javax.swing.JLabel milkshakename2;
    private javax.swing.JLabel milkshakename3;
    private javax.swing.JLabel milkshakename4;
    private javax.swing.JLabel milkshakename5;
    private javax.swing.JLabel milkshakename6;
    private javax.swing.JLabel milkshakename7;
    private javax.swing.JLabel milkshakename8;
    private javax.swing.JLabel milkshakename9;
    private javax.swing.JLabel milkshakeprice1;
    private javax.swing.JLabel milkshakeprice10;
    private javax.swing.JLabel milkshakeprice11;
    private javax.swing.JLabel milkshakeprice12;
    private javax.swing.JLabel milkshakeprice2;
    private javax.swing.JLabel milkshakeprice3;
    private javax.swing.JLabel milkshakeprice4;
    private javax.swing.JLabel milkshakeprice5;
    private javax.swing.JLabel milkshakeprice6;
    private javax.swing.JLabel milkshakeprice7;
    private javax.swing.JLabel milkshakeprice8;
    private javax.swing.JLabel milkshakeprice9;
    private javax.swing.JLabel milkshakepto1;
    private javax.swing.JLabel milkshakepto10;
    private javax.swing.JLabel milkshakepto11;
    private javax.swing.JLabel milkshakepto12;
    private javax.swing.JLabel milkshakepto2;
    private javax.swing.JLabel milkshakepto3;
    private javax.swing.JLabel milkshakepto4;
    private javax.swing.JLabel milkshakepto5;
    private javax.swing.JLabel milkshakepto6;
    private javax.swing.JLabel milkshakepto7;
    private javax.swing.JLabel milkshakepto8;
    private javax.swing.JLabel milkshakepto9;
    private javax.swing.JLabel milkshakesupplier1;
    private javax.swing.JLabel milkshakesupplier10;
    private javax.swing.JLabel milkshakesupplier11;
    private javax.swing.JLabel milkshakesupplier12;
    private javax.swing.JLabel milkshakesupplier2;
    private javax.swing.JLabel milkshakesupplier3;
    private javax.swing.JLabel milkshakesupplier4;
    private javax.swing.JLabel milkshakesupplier5;
    private javax.swing.JLabel milkshakesupplier6;
    private javax.swing.JLabel milkshakesupplier7;
    private javax.swing.JLabel milkshakesupplier8;
    private javax.swing.JLabel milkshakesupplier9;
    private javax.swing.JLabel milkshaketype1;
    private javax.swing.JLabel milkshaketype10;
    private javax.swing.JLabel milkshaketype11;
    private javax.swing.JLabel milkshaketype12;
    private javax.swing.JLabel milkshaketype2;
    private javax.swing.JLabel milkshaketype3;
    private javax.swing.JLabel milkshaketype4;
    private javax.swing.JLabel milkshaketype5;
    private javax.swing.JLabel milkshaketype6;
    private javax.swing.JLabel milkshaketype7;
    private javax.swing.JLabel milkshaketype8;
    private javax.swing.JLabel milkshaketype9;
    private javax.swing.JButton refreshbtn;
    // End of variables declaration//GEN-END:variables
}
