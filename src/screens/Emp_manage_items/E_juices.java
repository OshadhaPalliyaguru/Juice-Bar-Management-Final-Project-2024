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
import screens.Item_Juices.Delete_juice;
import screens.Item_Juices.E_Delete_juice;
import screens.Item_Juices.E_Registration_juice;
import screens.Item_Juices.E_Update_juice;
import screens.Item_Juices.Registration_juice;
import screens.Item_Juices.Update_juice;

/**
 *
 * @author User1
 */
public class E_juices extends javax.swing.JFrame {

    /**
     * Creates new form E_juices
     */
    public E_juices() {
        initComponents();
        productjuicedata1();
         productjuicedata2();
         productjuicedata3();
         productjuicedata4();
         productjuicedata5();
         productjuicedata6();
         productjuicedata7();
         productjuicedata8();
         productjuicedata9();
         productjuicedata10();
         productjuicedata11();
         productjuicedata12();
         productjuicedata13();
         productjuicedata14();
         productjuicedata15();
         productjuicedata16();
         productjuicedata17();
         productjuicedata18();
    }
     public void dbresetsjuices(){
        
       try {
        Connection con = Dbconnection.Dbconnection();
        Statement stmt = con.createStatement();

        String sqlSetNum = "SET @num := 0";
        stmt.execute(sqlSetNum);

        String sqlUpdateIds = "UPDATE juices SET itemid = @num := (@num + 1)";
        stmt.execute(sqlUpdateIds);

        String sqlResetAutoIncrement = "ALTER TABLE juices AUTO_INCREMENT = 1";
        stmt.execute(sqlResetAutoIncrement);

        

    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Error resetting database: " + e.getMessage());
    }}
    
    
public void productjuicedata1(){
    
        String sql = "Select * from  juices where itemid = 1 ";
        try {
            Connection con =  Dbconnection.Dbconnection();
    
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
            pphoto1.setIcon(imageIcon);
    
    pname1.setText(name);
    ptype1.setText(type);
    pprice1.setText(String.valueOf(price)); 
    psupplier1.setText(String.valueOf(suppliyer)); 
    pdescription1.setText(description);
    pphoto1.setIcon(imageIcon);
   

   
    
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
    
    public void productjuicedata2(){
    
        String sql = "Select * from  juices where itemid = 2 ";
        try {
            Connection con =  Dbconnection.Dbconnection();
    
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
            pphoto2.setIcon(imageIcon);
    
    pname2.setText(name);
    ptype2.setText(type);
    pprice2.setText(String.valueOf(price)); 
    psupplier2.setText(String.valueOf(suppliyer)); 
    pdescription2.setText(description);
    pphoto2.setIcon(imageIcon);
   

   
    
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
    
    public void productjuicedata3(){
    
        String sql = "Select * from  juices where itemid = 3 ";
        try {
            Connection con =  Dbconnection.Dbconnection();
    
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
            pphoto3.setIcon(imageIcon);
    
    pname3.setText(name);
    ptype3.setText(type);
    pprice3.setText(String.valueOf(price)); 
    psupplier3.setText(String.valueOf(suppliyer)); 
    pdescription3.setText(description);
    pphoto3.setIcon(imageIcon);
   

   
    
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
    
    public void productjuicedata4(){
    
        String sql = "Select * from  juices where itemid = 4 ";
        try {
            Connection con =  Dbconnection.Dbconnection();
    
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
            pphoto4.setIcon(imageIcon);
    
    pname4.setText(name);
    ptype4.setText(type);
    pprice4.setText(String.valueOf(price)); 
    psupplier4.setText(String.valueOf(suppliyer)); 
    pdescription4.setText(description);
    pphoto4.setIcon(imageIcon);
   

   
    
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
    
    public void productjuicedata5(){
    
        String sql = "Select * from  juices where itemid = 5 ";
        try {
            Connection con =  Dbconnection.Dbconnection();
    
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
            pphoto6.setIcon(imageIcon);
    
    pname5.setText(name);
    ptype5.setText(type);
    pprice5.setText(String.valueOf(price)); 
    psupplier5.setText(String.valueOf(suppliyer)); 
    pdescription5.setText(description);
    pphoto5.setIcon(imageIcon);
   

   
    
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
    
    public void productjuicedata6(){
    
        String sql = "Select * from  juices where itemid = 6 ";
        try {
            Connection con =  Dbconnection.Dbconnection();
    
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
            pphoto6.setIcon(imageIcon);
    
    pname6.setText(name);
    ptype6.setText(type);
    pprice6.setText(String.valueOf(price)); 
    psupplier6.setText(String.valueOf(suppliyer)); 
    pdescription6.setText(description);
    pphoto6.setIcon(imageIcon);
   

   
    
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
    
    public void productjuicedata7(){
    
        String sql = "Select * from  juices where itemid = 7 ";
        try {
            Connection con =  Dbconnection.Dbconnection();
    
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
            pphoto7.setIcon(imageIcon);
    
    pname7.setText(name);
    ptype7.setText(type);
    pprice7.setText(String.valueOf(price)); 
    psupplier7.setText(String.valueOf(suppliyer)); 
    pdescription7.setText(description);
    pphoto7.setIcon(imageIcon);
   

   
    
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
    
    public void productjuicedata8(){
    
        String sql = "Select * from  juices where itemid = 8 ";
        try {
            Connection con =  Dbconnection.Dbconnection();
    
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
            pphoto8.setIcon(imageIcon);
    
    pname8.setText(name);
    ptype8.setText(type);
    pprice8.setText(String.valueOf(price)); 
    psupplier8.setText(String.valueOf(suppliyer)); 
    pdescription8.setText(description);
    pphoto8.setIcon(imageIcon);
   

   
    
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
    
    public void productjuicedata9(){
    
        String sql = "Select * from  juices where itemid = 9 ";
        try {
            Connection con =  Dbconnection.Dbconnection();
    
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
            pphoto9.setIcon(imageIcon);
    
    pname9.setText(name);
    ptype9.setText(type);
    pprice9.setText(String.valueOf(price)); 
    psupplier9.setText(String.valueOf(suppliyer)); 
    pdescription9.setText(description);
    pphoto9.setIcon(imageIcon);
   

   
    
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
    
    public void productjuicedata10(){
    
        String sql = "Select * from  juices where itemid = 10 ";
        try {
            Connection con =  Dbconnection.Dbconnection();
    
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
            pphoto10.setIcon(imageIcon);
    
    pname10.setText(name);
    ptype10.setText(type);
    pprice10.setText(String.valueOf(price)); 
    psupplier10.setText(String.valueOf(suppliyer)); 
    pdescription10.setText(description);
    pphoto10.setIcon(imageIcon);
   

   
    
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
    
    public void productjuicedata11(){
    
        String sql = "Select * from  juices where itemid = 11 ";
        try {
            Connection con =  Dbconnection.Dbconnection();
    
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
            pphoto11.setIcon(imageIcon);
    
    pname11.setText(name);
    ptype11.setText(type);
    pprice11.setText(String.valueOf(price)); 
    psupplier11.setText(String.valueOf(suppliyer)); 
    pdescription11.setText(description);
    pphoto11.setIcon(imageIcon);
   

   
    
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
    
    public void productjuicedata12(){
    
        String sql = "Select * from  juices where itemid = 12 ";
        try {
            Connection con =  Dbconnection.Dbconnection();
    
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
            pphoto12.setIcon(imageIcon);
    
    pname12.setText(name);
    ptype12.setText(type);
    pprice12.setText(String.valueOf(price)); 
    psupplier12.setText(String.valueOf(suppliyer)); 
    pdescription12.setText(description);
    pphoto12.setIcon(imageIcon);
   

   
    
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
    
    public void productjuicedata13(){
    
        String sql = "Select * from  juices where itemid = 13 ";
        try {
            Connection con =  Dbconnection.Dbconnection();
    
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
            pphoto13.setIcon(imageIcon);
    
    pname13.setText(name);
    ptype13.setText(type);
    pprice13.setText(String.valueOf(price)); 
    psupplier13.setText(String.valueOf(suppliyer)); 
    pdescription13.setText(description);
    pphoto13.setIcon(imageIcon);
   

   
    
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
    
    public void productjuicedata14(){
    
        String sql = "Select * from  juices where itemid = 14 ";
        try {
            Connection con =  Dbconnection.Dbconnection();
    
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
            pphoto14.setIcon(imageIcon);
    
    pname14.setText(name);
    ptype14.setText(type);
    pprice14.setText(String.valueOf(price)); 
    psupplier14.setText(String.valueOf(suppliyer)); 
    pdescription14.setText(description);
    pphoto14.setIcon(imageIcon);
   

   
    
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
    
    public void productjuicedata15(){
    
        String sql = "Select * from  juices where itemid = 15 ";
        try {
            Connection con =  Dbconnection.Dbconnection();
    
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
            pphoto15.setIcon(imageIcon);
    
    pname15.setText(name);
    ptype15.setText(type);
    pprice15.setText(String.valueOf(price)); 
    psupplier15.setText(String.valueOf(suppliyer)); 
    pdescription15.setText(description);
    pphoto15.setIcon(imageIcon);
   

   
    
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
    
    public void productjuicedata16(){
    
        String sql = "Select * from  juices where itemid = 16 ";
        try {
            Connection con =  Dbconnection.Dbconnection();
    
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
            pphoto16.setIcon(imageIcon);
    
    pname16.setText(name);
    ptype16.setText(type);
    pprice16.setText(String.valueOf(price)); 
    psupplier16.setText(String.valueOf(suppliyer)); 
    pdescription16.setText(description);
    pphoto16.setIcon(imageIcon);
   

   
    
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
    
    public void productjuicedata17(){
    
        String sql = "Select * from  juices where itemid = 17 ";
        try {
            Connection con =  Dbconnection.Dbconnection();
    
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
            pphoto17.setIcon(imageIcon);
    
    pname17.setText(name);
    ptype17.setText(type);
    pprice17.setText(String.valueOf(price)); 
    psupplier17.setText(String.valueOf(suppliyer)); 
    pdescription17.setText(description);
    pphoto17.setIcon(imageIcon);
   

   
    
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
    
    public void productjuicedata18(){
    
        String sql = "Select * from  juices where itemid = 18 ";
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
            pphoto18.setIcon(imageIcon);
    
    pname18.setText(name);
    ptype18.setText(type);
    pprice18.setText(String.valueOf(price)); 
    psupplier18.setText(String.valueOf(suppliyer)); 
    pdescription18.setText(description);
    pphoto18.setIcon(imageIcon);
   

   
    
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
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        pannel_juice1 = new javax.swing.JPanel();
        pdescription2 = new javax.swing.JLabel();
        jLabel81 = new javax.swing.JLabel();
        pprice2 = new javax.swing.JLabel();
        pname1 = new javax.swing.JLabel();
        jLabel86 = new javax.swing.JLabel();
        pphoto3 = new javax.swing.JLabel();
        jLabel79 = new javax.swing.JLabel();
        psupplier2 = new javax.swing.JLabel();
        ptype2 = new javax.swing.JLabel();
        jLabel82 = new javax.swing.JLabel();
        psupplier3 = new javax.swing.JLabel();
        pprice1 = new javax.swing.JLabel();
        jLabel74 = new javax.swing.JLabel();
        pdescription1 = new javax.swing.JLabel();
        pphoto2 = new javax.swing.JLabel();
        ptype3 = new javax.swing.JLabel();
        pname3 = new javax.swing.JLabel();
        jLabel72 = new javax.swing.JLabel();
        pprice3 = new javax.swing.JLabel();
        jLabel85 = new javax.swing.JLabel();
        jLabel75 = new javax.swing.JLabel();
        ptype1 = new javax.swing.JLabel();
        pdescription3 = new javax.swing.JLabel();
        jLabel77 = new javax.swing.JLabel();
        jLabel80 = new javax.swing.JLabel();
        psupplier1 = new javax.swing.JLabel();
        pphoto1 = new javax.swing.JLabel();
        jLabel83 = new javax.swing.JLabel();
        jLabel73 = new javax.swing.JLabel();
        jLabel78 = new javax.swing.JLabel();
        jLabel84 = new javax.swing.JLabel();
        jLabel76 = new javax.swing.JLabel();
        pname2 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        button_back6 = new javax.swing.JButton();
        pannel_juice2 = new javax.swing.JPanel();
        pphoto4 = new javax.swing.JLabel();
        jLabel93 = new javax.swing.JLabel();
        jLabel95 = new javax.swing.JLabel();
        jLabel92 = new javax.swing.JLabel();
        jLabel96 = new javax.swing.JLabel();
        jLabel94 = new javax.swing.JLabel();
        pname4 = new javax.swing.JLabel();
        ptype4 = new javax.swing.JLabel();
        pprice4 = new javax.swing.JLabel();
        psupplier4 = new javax.swing.JLabel();
        pdescription4 = new javax.swing.JLabel();
        pphoto5 = new javax.swing.JLabel();
        jLabel91 = new javax.swing.JLabel();
        jLabel90 = new javax.swing.JLabel();
        jLabel88 = new javax.swing.JLabel();
        jLabel87 = new javax.swing.JLabel();
        jLabel89 = new javax.swing.JLabel();
        pname5 = new javax.swing.JLabel();
        ptype5 = new javax.swing.JLabel();
        pprice5 = new javax.swing.JLabel();
        psupplier5 = new javax.swing.JLabel();
        pdescription5 = new javax.swing.JLabel();
        pphoto6 = new javax.swing.JLabel();
        jLabel98 = new javax.swing.JLabel();
        jLabel100 = new javax.swing.JLabel();
        jLabel97 = new javax.swing.JLabel();
        jLabel101 = new javax.swing.JLabel();
        jLabel99 = new javax.swing.JLabel();
        pname6 = new javax.swing.JLabel();
        ptype6 = new javax.swing.JLabel();
        pprice6 = new javax.swing.JLabel();
        psupplier6 = new javax.swing.JLabel();
        pdescription6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        button_next1 = new javax.swing.JButton();
        button_back1 = new javax.swing.JButton();
        pannel_Juice3 = new javax.swing.JPanel();
        pphoto7 = new javax.swing.JLabel();
        jLabel139 = new javax.swing.JLabel();
        jLabel138 = new javax.swing.JLabel();
        jLabel137 = new javax.swing.JLabel();
        jLabel136 = new javax.swing.JLabel();
        jLabel135 = new javax.swing.JLabel();
        pname7 = new javax.swing.JLabel();
        ptype7 = new javax.swing.JLabel();
        pprice7 = new javax.swing.JLabel();
        psupplier7 = new javax.swing.JLabel();
        pdescription7 = new javax.swing.JLabel();
        pphoto8 = new javax.swing.JLabel();
        jLabel134 = new javax.swing.JLabel();
        jLabel133 = new javax.swing.JLabel();
        jLabel132 = new javax.swing.JLabel();
        jLabel131 = new javax.swing.JLabel();
        jLabel130 = new javax.swing.JLabel();
        pname8 = new javax.swing.JLabel();
        ptype8 = new javax.swing.JLabel();
        pprice8 = new javax.swing.JLabel();
        psupplier8 = new javax.swing.JLabel();
        pdescription8 = new javax.swing.JLabel();
        pphoto9 = new javax.swing.JLabel();
        jLabel129 = new javax.swing.JLabel();
        jLabel128 = new javax.swing.JLabel();
        jLabel127 = new javax.swing.JLabel();
        jLabel126 = new javax.swing.JLabel();
        jLabel125 = new javax.swing.JLabel();
        pname9 = new javax.swing.JLabel();
        ptype9 = new javax.swing.JLabel();
        pprice9 = new javax.swing.JLabel();
        psupplier9 = new javax.swing.JLabel();
        pdescription9 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        button_next2 = new javax.swing.JButton();
        button_back2 = new javax.swing.JButton();
        pannel_juice4 = new javax.swing.JPanel();
        jLabel157 = new javax.swing.JLabel();
        jLabel156 = new javax.swing.JLabel();
        jLabel155 = new javax.swing.JLabel();
        jLabel154 = new javax.swing.JLabel();
        jLabel153 = new javax.swing.JLabel();
        pdescription10 = new javax.swing.JLabel();
        psupplier10 = new javax.swing.JLabel();
        pprice10 = new javax.swing.JLabel();
        ptype10 = new javax.swing.JLabel();
        pname10 = new javax.swing.JLabel();
        jLabel152 = new javax.swing.JLabel();
        jLabel151 = new javax.swing.JLabel();
        jLabel150 = new javax.swing.JLabel();
        jLabel149 = new javax.swing.JLabel();
        jLabel148 = new javax.swing.JLabel();
        pname11 = new javax.swing.JLabel();
        ptype11 = new javax.swing.JLabel();
        pprice11 = new javax.swing.JLabel();
        psupplier11 = new javax.swing.JLabel();
        pdescription11 = new javax.swing.JLabel();
        jLabel147 = new javax.swing.JLabel();
        jLabel146 = new javax.swing.JLabel();
        jLabel145 = new javax.swing.JLabel();
        jLabel144 = new javax.swing.JLabel();
        jLabel143 = new javax.swing.JLabel();
        pname12 = new javax.swing.JLabel();
        ptype12 = new javax.swing.JLabel();
        pprice12 = new javax.swing.JLabel();
        psupplier12 = new javax.swing.JLabel();
        pdescription12 = new javax.swing.JLabel();
        pphoto12 = new javax.swing.JLabel();
        pphoto11 = new javax.swing.JLabel();
        pphoto10 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        button_next3 = new javax.swing.JButton();
        button_back3 = new javax.swing.JButton();
        pannel_Juice5 = new javax.swing.JPanel();
        pphoto13 = new javax.swing.JLabel();
        jLabel227 = new javax.swing.JLabel();
        jLabel226 = new javax.swing.JLabel();
        jLabel225 = new javax.swing.JLabel();
        jLabel224 = new javax.swing.JLabel();
        jLabel223 = new javax.swing.JLabel();
        pname13 = new javax.swing.JLabel();
        ptype13 = new javax.swing.JLabel();
        pprice13 = new javax.swing.JLabel();
        psupplier13 = new javax.swing.JLabel();
        pdescription13 = new javax.swing.JLabel();
        pphoto14 = new javax.swing.JLabel();
        jLabel222 = new javax.swing.JLabel();
        jLabel221 = new javax.swing.JLabel();
        jLabel220 = new javax.swing.JLabel();
        jLabel219 = new javax.swing.JLabel();
        jLabel218 = new javax.swing.JLabel();
        pname14 = new javax.swing.JLabel();
        ptype14 = new javax.swing.JLabel();
        pprice14 = new javax.swing.JLabel();
        psupplier14 = new javax.swing.JLabel();
        pdescription14 = new javax.swing.JLabel();
        pphoto15 = new javax.swing.JLabel();
        jLabel217 = new javax.swing.JLabel();
        jLabel216 = new javax.swing.JLabel();
        jLabel215 = new javax.swing.JLabel();
        jLabel214 = new javax.swing.JLabel();
        jLabel213 = new javax.swing.JLabel();
        pname15 = new javax.swing.JLabel();
        ptype15 = new javax.swing.JLabel();
        pprice15 = new javax.swing.JLabel();
        psupplier15 = new javax.swing.JLabel();
        pdescription15 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        button_next4 = new javax.swing.JButton();
        button_back4 = new javax.swing.JButton();
        pannel_juice6 = new javax.swing.JPanel();
        pphoto16 = new javax.swing.JLabel();
        jLabel247 = new javax.swing.JLabel();
        jLabel248 = new javax.swing.JLabel();
        jLabel249 = new javax.swing.JLabel();
        jLabel250 = new javax.swing.JLabel();
        jLabel251 = new javax.swing.JLabel();
        pname16 = new javax.swing.JLabel();
        ptype16 = new javax.swing.JLabel();
        pprice16 = new javax.swing.JLabel();
        psupplier16 = new javax.swing.JLabel();
        pdescription16 = new javax.swing.JLabel();
        pphoto17 = new javax.swing.JLabel();
        jLabel253 = new javax.swing.JLabel();
        jLabel254 = new javax.swing.JLabel();
        jLabel255 = new javax.swing.JLabel();
        jLabel256 = new javax.swing.JLabel();
        jLabel257 = new javax.swing.JLabel();
        pname17 = new javax.swing.JLabel();
        ptype17 = new javax.swing.JLabel();
        pprice17 = new javax.swing.JLabel();
        psupplier17 = new javax.swing.JLabel();
        pdescription17 = new javax.swing.JLabel();
        pphoto18 = new javax.swing.JLabel();
        jLabel263 = new javax.swing.JLabel();
        jLabel262 = new javax.swing.JLabel();
        jLabel261 = new javax.swing.JLabel();
        jLabel260 = new javax.swing.JLabel();
        jLabel259 = new javax.swing.JLabel();
        pname18 = new javax.swing.JLabel();
        ptype18 = new javax.swing.JLabel();
        pprice18 = new javax.swing.JLabel();
        psupplier18 = new javax.swing.JLabel();
        pdescription18 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        button_back5 = new javax.swing.JButton();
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

        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Juices/juices Assets/juices Buttons/registerbtn.png"))); // NOI18N
        jButton3.setBorder(null);
        jButton3.setBorderPainted(false);
        jButton3.setContentAreaFilled(false);
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 520, -1, -1));

        jButton4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Juices/juices Assets/juices Buttons/updatebtn.png"))); // NOI18N
        jButton4.setBorder(null);
        jButton4.setBorderPainted(false);
        jButton4.setContentAreaFilled(false);
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 580, -1, -1));

        jButton5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Juices/juices Assets/juices Buttons/deletebtn.png"))); // NOI18N
        jButton5.setBorder(null);
        jButton5.setBorderPainted(false);
        jButton5.setContentAreaFilled(false);
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 640, -1, -1));

        jButton7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Juices/juices Assets/juices Buttons/dashbrdbtn.png"))); // NOI18N
        jButton7.setBorder(null);
        jButton7.setBorderPainted(false);
        jButton7.setContentAreaFilled(false);
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton7, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 280, -1, -1));

        jPanel2.setLayout(new java.awt.CardLayout());

        pannel_juice1.setBackground(new java.awt.Color(255, 255, 255));
        pannel_juice1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pdescription2.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pdescription2.setText("DESCRIPTION");
        pdescription2.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        pannel_juice1.add(pdescription2, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 520, 530, 90));

        jLabel81.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel81.setText("PRODUCT NAME");
        pannel_juice1.add(jLabel81, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 400, -1, -1));

        pprice2.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pprice2.setText("PRICE");
        pannel_juice1.add(pprice2, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 460, -1, -1));

        pname1.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pname1.setText("PRODUCT NAME");
        pannel_juice1.add(pname1, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 120, -1, -1));

        jLabel86.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel86.setText("PRODUCT NAME");
        pannel_juice1.add(jLabel86, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 680, -1, -1));
        pannel_juice1.add(pphoto3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 660, 240, 250));

        jLabel79.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel79.setText("PRICE");
        pannel_juice1.add(jLabel79, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 460, -1, -1));

        psupplier2.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        psupplier2.setText("SUPPLIER");
        pannel_juice1.add(psupplier2, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 490, -1, -1));

        ptype2.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        ptype2.setText("TYPE");
        pannel_juice1.add(ptype2, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 430, -1, -1));

        jLabel82.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel82.setText("SUPPLIER");
        pannel_juice1.add(jLabel82, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 770, -1, -1));

        psupplier3.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        psupplier3.setText("SUPPLIER");
        pannel_juice1.add(psupplier3, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 770, -1, -1));

        pprice1.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pprice1.setText("PRICE");
        pannel_juice1.add(pprice1, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 180, -1, -1));

        jLabel74.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel74.setText("SUPPLIER");
        pannel_juice1.add(jLabel74, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 210, -1, -1));

        pdescription1.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pdescription1.setText("DESCRIPTION");
        pdescription1.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        pannel_juice1.add(pdescription1, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 240, 530, 90));
        pannel_juice1.add(pphoto2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 380, 240, 250));

        ptype3.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        ptype3.setText("TYPE");
        pannel_juice1.add(ptype3, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 710, -1, -1));

        pname3.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pname3.setText("PRODUCT NAME");
        pannel_juice1.add(pname3, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 680, -1, -1));

        jLabel72.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel72.setText("PRICE");
        pannel_juice1.add(jLabel72, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 180, -1, -1));

        pprice3.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pprice3.setText("PRICE");
        pannel_juice1.add(pprice3, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 740, -1, -1));

        jLabel85.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel85.setText("TYPE");
        pannel_juice1.add(jLabel85, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 710, -1, -1));

        jLabel75.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel75.setText("TYPE");
        pannel_juice1.add(jLabel75, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 150, -1, -1));

        ptype1.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        ptype1.setText("TYPE");
        pannel_juice1.add(ptype1, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 150, -1, -1));

        pdescription3.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pdescription3.setText("DESCRIPTION");
        pdescription3.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        pannel_juice1.add(pdescription3, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 800, 530, 90));

        jLabel77.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel77.setText("DESCRIPTION");
        pannel_juice1.add(jLabel77, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 240, -1, -1));

        jLabel80.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel80.setText("TYPE");
        pannel_juice1.add(jLabel80, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 430, -1, -1));

        psupplier1.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        psupplier1.setText("SUPPLIER");
        pannel_juice1.add(psupplier1, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 210, -1, -1));
        pannel_juice1.add(pphoto1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 90, 240, 250));

        jLabel83.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel83.setText("PRICE");
        pannel_juice1.add(jLabel83, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 740, -1, -1));

        jLabel73.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel73.setText("PRODUCT NAME");
        pannel_juice1.add(jLabel73, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 120, -1, -1));

        jLabel78.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel78.setText("DESCRIPTION");
        pannel_juice1.add(jLabel78, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 520, -1, -1));

        jLabel84.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel84.setText("DESCRIPTION");
        pannel_juice1.add(jLabel84, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 800, -1, -1));

        jLabel76.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel76.setText("SUPPLIER");
        pannel_juice1.add(jLabel76, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 490, -1, -1));

        pname2.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pname2.setText("PRODUCT NAME");
        pannel_juice1.add(pname2, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 400, -1, -1));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Juices/juices Assets/Juices Images/Item details bar.png"))); // NOI18N
        pannel_juice1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 650, -1, -1));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Juices/juices Assets/Juices Images/Item details bar.png"))); // NOI18N
        pannel_juice1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 90, -1, -1));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Juices/juices Assets/Juices Images/Item details bar.png"))); // NOI18N
        pannel_juice1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 370, -1, -1));

        jLabel6.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel6.setText("JUICES");
        pannel_juice1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, -1, -1));

        jLabel5.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel5.setText("1");
        pannel_juice1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(990, 30, -1, -1));

        button_back6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Juices/juices Assets/juices Buttons/nextbtn.png"))); // NOI18N
        button_back6.setBorder(null);
        button_back6.setBorderPainted(false);
        button_back6.setContentAreaFilled(false);
        button_back6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_back6ActionPerformed(evt);
            }
        });
        pannel_juice1.add(button_back6, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 940, -1, -1));

        jPanel2.add(pannel_juice1, "card7");

        pannel_juice2.setBackground(new java.awt.Color(255, 255, 255));
        pannel_juice2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        pannel_juice2.add(pphoto4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 90, 240, 250));

        jLabel93.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel93.setText("PRODUCT NAME");
        pannel_juice2.add(jLabel93, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 100, -1, -1));

        jLabel95.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel95.setText("TYPE");
        pannel_juice2.add(jLabel95, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 130, -1, -1));

        jLabel92.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel92.setText("PRICE");
        pannel_juice2.add(jLabel92, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 160, -1, -1));

        jLabel96.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel96.setText("SUPPLIER");
        pannel_juice2.add(jLabel96, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 190, -1, -1));

        jLabel94.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel94.setText("DESCRIPTION");
        pannel_juice2.add(jLabel94, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 220, -1, -1));

        pname4.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pname4.setText("PRODUCT NAME");
        pannel_juice2.add(pname4, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 100, -1, -1));

        ptype4.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        ptype4.setText("TYPE");
        pannel_juice2.add(ptype4, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 130, -1, -1));

        pprice4.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pprice4.setText("PRICE");
        pannel_juice2.add(pprice4, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 160, -1, -1));

        psupplier4.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        psupplier4.setText("SUPPLIER");
        pannel_juice2.add(psupplier4, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 190, -1, -1));

        pdescription4.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pdescription4.setText("DESCRIPTION");
        pdescription4.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        pannel_juice2.add(pdescription4, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 220, 530, 90));
        pannel_juice2.add(pphoto5, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 400, 240, 250));

        jLabel91.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel91.setText("PRODUCT NAME");
        pannel_juice2.add(jLabel91, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 410, -1, -1));

        jLabel90.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel90.setText("TYPE");
        pannel_juice2.add(jLabel90, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 440, -1, -1));

        jLabel88.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel88.setText("PRICE");
        pannel_juice2.add(jLabel88, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 470, -1, -1));

        jLabel87.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel87.setText("SUPPLIER");
        pannel_juice2.add(jLabel87, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 500, -1, -1));

        jLabel89.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel89.setText("DESCRIPTION");
        pannel_juice2.add(jLabel89, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 530, -1, -1));

        pname5.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pname5.setText("PRODUCT NAME");
        pannel_juice2.add(pname5, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 410, -1, -1));

        ptype5.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        ptype5.setText("TYPE");
        pannel_juice2.add(ptype5, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 440, -1, -1));

        pprice5.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pprice5.setText("PRICE");
        pannel_juice2.add(pprice5, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 470, -1, -1));

        psupplier5.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        psupplier5.setText("SUPPLIER");
        pannel_juice2.add(psupplier5, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 500, -1, -1));

        pdescription5.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pdescription5.setText("DESCRIPTION");
        pdescription5.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        pannel_juice2.add(pdescription5, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 530, 530, 90));
        pannel_juice2.add(pphoto6, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 660, 240, 250));

        jLabel98.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel98.setText("PRODUCT NAME");
        pannel_juice2.add(jLabel98, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 670, -1, -1));

        jLabel100.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel100.setText("TYPE");
        pannel_juice2.add(jLabel100, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 700, -1, -1));

        jLabel97.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel97.setText("PRICE");
        pannel_juice2.add(jLabel97, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 730, -1, -1));

        jLabel101.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel101.setText("SUPPLIER");
        pannel_juice2.add(jLabel101, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 760, -1, -1));

        jLabel99.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel99.setText("DESCRIPTION");
        pannel_juice2.add(jLabel99, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 790, -1, -1));

        pname6.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pname6.setText("PRODUCT NAME");
        pannel_juice2.add(pname6, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 670, -1, -1));

        ptype6.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        ptype6.setText("TYPE");
        pannel_juice2.add(ptype6, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 700, -1, -1));

        pprice6.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pprice6.setText("PRICE");
        pannel_juice2.add(pprice6, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 730, -1, -1));

        psupplier6.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        psupplier6.setText("SUPPLIER");
        pannel_juice2.add(psupplier6, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 760, -1, -1));

        pdescription6.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pdescription6.setText("DESCRIPTION");
        pdescription6.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        pannel_juice2.add(pdescription6, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 790, 530, 90));

        jLabel7.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel7.setText("JUICES");
        pannel_juice2.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, -1, -1));

        jLabel8.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel8.setText("2");
        pannel_juice2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(990, 30, -1, -1));

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Juices/juices Assets/Juices Images/Item details bar.png"))); // NOI18N
        pannel_juice2.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 90, -1, -1));

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Juices/juices Assets/Juices Images/Item details bar.png"))); // NOI18N
        pannel_juice2.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 370, -1, -1));

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Juices/juices Assets/Juices Images/Item details bar.png"))); // NOI18N
        pannel_juice2.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 650, -1, -1));

        button_next1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Juices/juices Assets/juices Buttons/backbtn.png"))); // NOI18N
        button_next1.setBorder(null);
        button_next1.setBorderPainted(false);
        button_next1.setContentAreaFilled(false);
        button_next1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_next1ActionPerformed(evt);
            }
        });
        pannel_juice2.add(button_next1, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 940, -1, -1));

        button_back1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Juices/juices Assets/juices Buttons/nextbtn.png"))); // NOI18N
        button_back1.setBorder(null);
        button_back1.setBorderPainted(false);
        button_back1.setContentAreaFilled(false);
        button_back1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_back1ActionPerformed(evt);
            }
        });
        pannel_juice2.add(button_back1, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 940, -1, -1));

        jPanel2.add(pannel_juice2, "card6");

        pannel_Juice3.setBackground(new java.awt.Color(255, 255, 255));
        pannel_Juice3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        pannel_Juice3.add(pphoto7, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 100, 240, 250));

        jLabel139.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel139.setText("PRODUCT NAME");
        pannel_Juice3.add(jLabel139, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 110, -1, -1));

        jLabel138.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel138.setText("TYPE");
        pannel_Juice3.add(jLabel138, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 140, -1, -1));

        jLabel137.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel137.setText("PRICE");
        pannel_Juice3.add(jLabel137, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 170, -1, -1));

        jLabel136.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel136.setText("SUPPLIER");
        pannel_Juice3.add(jLabel136, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 200, -1, -1));

        jLabel135.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel135.setText("DESCRIPTION");
        pannel_Juice3.add(jLabel135, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 230, -1, -1));

        pname7.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pname7.setText("PRODUCT NAME");
        pannel_Juice3.add(pname7, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 110, -1, -1));

        ptype7.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        ptype7.setText("TYPE");
        pannel_Juice3.add(ptype7, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 140, -1, -1));

        pprice7.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pprice7.setText("PRICE");
        pannel_Juice3.add(pprice7, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 170, -1, -1));

        psupplier7.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        psupplier7.setText("SUPPLIER");
        pannel_Juice3.add(psupplier7, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 200, -1, -1));

        pdescription7.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pdescription7.setText("DESCRIPTION");
        pdescription7.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        pannel_Juice3.add(pdescription7, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 230, 530, 90));
        pannel_Juice3.add(pphoto8, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 370, 240, 250));

        jLabel134.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel134.setText("PRODUCT NAME");
        pannel_Juice3.add(jLabel134, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 390, -1, -1));

        jLabel133.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel133.setText("TYPE");
        pannel_Juice3.add(jLabel133, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 420, -1, -1));

        jLabel132.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel132.setText("PRICE");
        pannel_Juice3.add(jLabel132, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 450, -1, -1));

        jLabel131.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel131.setText("SUPPLIER");
        pannel_Juice3.add(jLabel131, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 480, -1, -1));

        jLabel130.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel130.setText("DESCRIPTION");
        pannel_Juice3.add(jLabel130, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 510, -1, -1));

        pname8.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pname8.setText("PRODUCT NAME");
        pannel_Juice3.add(pname8, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 380, -1, -1));

        ptype8.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        ptype8.setText("TYPE");
        pannel_Juice3.add(ptype8, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 410, -1, -1));

        pprice8.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pprice8.setText("PRICE");
        pannel_Juice3.add(pprice8, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 440, -1, -1));

        psupplier8.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        psupplier8.setText("SUPPLIER");
        pannel_Juice3.add(psupplier8, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 470, -1, -1));

        pdescription8.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pdescription8.setText("DESCRIPTION");
        pdescription8.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        pannel_Juice3.add(pdescription8, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 500, 530, 90));
        pannel_Juice3.add(pphoto9, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 660, 240, 250));

        jLabel129.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel129.setText("PRODUCT NAME");
        pannel_Juice3.add(jLabel129, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 670, -1, -1));

        jLabel128.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel128.setText("TYPE");
        pannel_Juice3.add(jLabel128, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 700, -1, -1));

        jLabel127.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel127.setText("PRICE");
        pannel_Juice3.add(jLabel127, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 730, -1, -1));

        jLabel126.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel126.setText("SUPPLIER");
        pannel_Juice3.add(jLabel126, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 760, -1, -1));

        jLabel125.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel125.setText("DESCRIPTION");
        pannel_Juice3.add(jLabel125, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 790, -1, -1));

        pname9.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pname9.setText("PRODUCT NAME");
        pannel_Juice3.add(pname9, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 670, -1, -1));

        ptype9.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        ptype9.setText("TYPE");
        pannel_Juice3.add(ptype9, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 700, -1, -1));

        pprice9.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pprice9.setText("PRICE");
        pannel_Juice3.add(pprice9, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 730, -1, -1));

        psupplier9.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        psupplier9.setText("SUPPLIER");
        pannel_Juice3.add(psupplier9, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 760, -1, -1));

        pdescription9.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pdescription9.setText("DESCRIPTION");
        pdescription9.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        pannel_Juice3.add(pdescription9, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 790, 530, 90));

        jLabel12.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel12.setText("JUICES");
        pannel_Juice3.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, -1, -1));

        jLabel13.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel13.setText("3");
        pannel_Juice3.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(990, 30, -1, -1));

        jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Juices/juices Assets/Juices Images/Item details bar.png"))); // NOI18N
        pannel_Juice3.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 90, -1, -1));

        jLabel15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Juices/juices Assets/Juices Images/Item details bar.png"))); // NOI18N
        pannel_Juice3.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 370, -1, -1));

        jLabel16.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Juices/juices Assets/Juices Images/Item details bar.png"))); // NOI18N
        pannel_Juice3.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 650, -1, -1));

        button_next2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Juices/juices Assets/juices Buttons/backbtn.png"))); // NOI18N
        button_next2.setBorder(null);
        button_next2.setBorderPainted(false);
        button_next2.setContentAreaFilled(false);
        button_next2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_next2ActionPerformed(evt);
            }
        });
        pannel_Juice3.add(button_next2, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 940, -1, -1));

        button_back2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Juices/juices Assets/juices Buttons/nextbtn.png"))); // NOI18N
        button_back2.setBorder(null);
        button_back2.setBorderPainted(false);
        button_back2.setContentAreaFilled(false);
        button_back2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_back2ActionPerformed(evt);
            }
        });
        pannel_Juice3.add(button_back2, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 940, -1, -1));

        jPanel2.add(pannel_Juice3, "card5");

        pannel_juice4.setBackground(new java.awt.Color(255, 255, 255));
        pannel_juice4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel157.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel157.setText("PRODUCT NAME");
        pannel_juice4.add(jLabel157, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 110, -1, -1));

        jLabel156.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel156.setText("TYPE");
        pannel_juice4.add(jLabel156, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 140, -1, -1));

        jLabel155.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel155.setText("PRICE");
        pannel_juice4.add(jLabel155, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 170, -1, -1));

        jLabel154.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel154.setText("SUPPLIER");
        pannel_juice4.add(jLabel154, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 200, -1, -1));

        jLabel153.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel153.setText("DESCRIPTION");
        pannel_juice4.add(jLabel153, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 230, -1, -1));

        pdescription10.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pdescription10.setText("DESCRIPTION");
        pdescription10.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        pannel_juice4.add(pdescription10, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 230, 530, 90));

        psupplier10.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        psupplier10.setText("SUPPLIER");
        pannel_juice4.add(psupplier10, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 200, -1, -1));

        pprice10.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pprice10.setText("PRICE");
        pannel_juice4.add(pprice10, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 170, -1, -1));

        ptype10.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        ptype10.setText("TYPE");
        pannel_juice4.add(ptype10, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 140, -1, -1));

        pname10.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pname10.setText("PRODUCT NAME");
        pannel_juice4.add(pname10, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 110, -1, -1));

        jLabel152.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel152.setText("PRODUCT NAME");
        pannel_juice4.add(jLabel152, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 390, -1, -1));

        jLabel151.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel151.setText("TYPE");
        pannel_juice4.add(jLabel151, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 420, -1, -1));

        jLabel150.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel150.setText("PRICE");
        pannel_juice4.add(jLabel150, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 450, -1, -1));

        jLabel149.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel149.setText("SUPPLIER");
        pannel_juice4.add(jLabel149, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 480, -1, -1));

        jLabel148.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel148.setText("DESCRIPTION");
        pannel_juice4.add(jLabel148, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 510, -1, -1));

        pname11.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pname11.setText("PRODUCT NAME");
        pannel_juice4.add(pname11, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 390, -1, -1));

        ptype11.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        ptype11.setText("TYPE");
        pannel_juice4.add(ptype11, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 420, -1, -1));

        pprice11.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pprice11.setText("PRICE");
        pannel_juice4.add(pprice11, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 450, -1, -1));

        psupplier11.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        psupplier11.setText("SUPPLIER");
        pannel_juice4.add(psupplier11, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 480, -1, -1));

        pdescription11.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pdescription11.setText("DESCRIPTION");
        pdescription11.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        pannel_juice4.add(pdescription11, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 510, 530, 90));

        jLabel147.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel147.setText("PRODUCT NAME");
        pannel_juice4.add(jLabel147, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 670, -1, -1));

        jLabel146.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel146.setText("TYPE");
        pannel_juice4.add(jLabel146, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 700, -1, -1));

        jLabel145.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel145.setText("PRICE");
        pannel_juice4.add(jLabel145, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 730, -1, -1));

        jLabel144.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel144.setText("SUPPLIER");
        pannel_juice4.add(jLabel144, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 760, -1, -1));

        jLabel143.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel143.setText("DESCRIPTION");
        pannel_juice4.add(jLabel143, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 790, -1, -1));

        pname12.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pname12.setText("PRODUCT NAME");
        pannel_juice4.add(pname12, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 670, -1, -1));

        ptype12.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        ptype12.setText("TYPE");
        pannel_juice4.add(ptype12, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 700, -1, -1));

        pprice12.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pprice12.setText("PRICE");
        pannel_juice4.add(pprice12, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 730, -1, -1));

        psupplier12.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        psupplier12.setText("SUPPLIER");
        pannel_juice4.add(psupplier12, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 760, -1, -1));

        pdescription12.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pdescription12.setText("DESCRIPTION");
        pdescription12.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        pannel_juice4.add(pdescription12, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 790, 530, 90));
        pannel_juice4.add(pphoto12, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 660, 240, 250));
        pannel_juice4.add(pphoto11, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 380, 240, 250));
        pannel_juice4.add(pphoto10, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 100, 240, 250));

        jLabel17.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel17.setText("JUICES");
        pannel_juice4.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, -1, -1));

        jLabel18.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel18.setText("4");
        pannel_juice4.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(990, 30, -1, -1));

        jLabel19.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Juices/juices Assets/Juices Images/Item details bar.png"))); // NOI18N
        pannel_juice4.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 90, -1, -1));

        jLabel20.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Juices/juices Assets/Juices Images/Item details bar.png"))); // NOI18N
        pannel_juice4.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 370, -1, -1));

        jLabel21.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Juices/juices Assets/Juices Images/Item details bar.png"))); // NOI18N
        pannel_juice4.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 650, -1, -1));

        button_next3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Juices/juices Assets/juices Buttons/backbtn.png"))); // NOI18N
        button_next3.setBorder(null);
        button_next3.setBorderPainted(false);
        button_next3.setContentAreaFilled(false);
        button_next3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_next3ActionPerformed(evt);
            }
        });
        pannel_juice4.add(button_next3, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 940, -1, -1));

        button_back3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Juices/juices Assets/juices Buttons/nextbtn.png"))); // NOI18N
        button_back3.setBorder(null);
        button_back3.setBorderPainted(false);
        button_back3.setContentAreaFilled(false);
        button_back3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_back3ActionPerformed(evt);
            }
        });
        pannel_juice4.add(button_back3, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 940, -1, -1));

        jPanel2.add(pannel_juice4, "card4");

        pannel_Juice5.setBackground(new java.awt.Color(255, 255, 255));
        pannel_Juice5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        pannel_Juice5.add(pphoto13, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 100, 240, 250));

        jLabel227.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel227.setText("PRODUCT NAME");
        pannel_Juice5.add(jLabel227, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 110, -1, -1));

        jLabel226.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel226.setText("TYPE");
        pannel_Juice5.add(jLabel226, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 140, -1, -1));

        jLabel225.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel225.setText("PRICE");
        pannel_Juice5.add(jLabel225, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 170, -1, -1));

        jLabel224.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel224.setText("SUPPLIER");
        pannel_Juice5.add(jLabel224, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 200, -1, -1));

        jLabel223.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel223.setText("DESCRIPTION");
        pannel_Juice5.add(jLabel223, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 230, -1, -1));

        pname13.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pname13.setText("PRODUCT NAME");
        pannel_Juice5.add(pname13, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 110, -1, -1));

        ptype13.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        ptype13.setText("TYPE");
        pannel_Juice5.add(ptype13, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 140, -1, -1));

        pprice13.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pprice13.setText("PRICE");
        pannel_Juice5.add(pprice13, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 170, -1, -1));

        psupplier13.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        psupplier13.setText("SUPPLIER");
        pannel_Juice5.add(psupplier13, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 200, -1, -1));

        pdescription13.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pdescription13.setText("DESCRIPTION");
        pdescription13.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        pannel_Juice5.add(pdescription13, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 230, 530, 90));
        pannel_Juice5.add(pphoto14, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 380, 240, 250));

        jLabel222.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel222.setText("PRODUCT NAME");
        pannel_Juice5.add(jLabel222, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 390, -1, -1));

        jLabel221.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel221.setText("TYPE");
        pannel_Juice5.add(jLabel221, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 420, -1, -1));

        jLabel220.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel220.setText("PRICE");
        pannel_Juice5.add(jLabel220, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 450, -1, -1));

        jLabel219.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel219.setText("SUPPLIER");
        pannel_Juice5.add(jLabel219, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 480, -1, -1));

        jLabel218.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel218.setText("DESCRIPTION");
        pannel_Juice5.add(jLabel218, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 510, -1, -1));

        pname14.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pname14.setText("PRODUCT NAME");
        pannel_Juice5.add(pname14, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 390, -1, -1));

        ptype14.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        ptype14.setText("TYPE");
        pannel_Juice5.add(ptype14, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 420, -1, -1));

        pprice14.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pprice14.setText("PRICE");
        pannel_Juice5.add(pprice14, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 450, -1, -1));

        psupplier14.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        psupplier14.setText("SUPPLIER");
        pannel_Juice5.add(psupplier14, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 480, -1, -1));

        pdescription14.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pdescription14.setText("DESCRIPTION");
        pdescription14.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        pannel_Juice5.add(pdescription14, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 510, 530, 90));
        pannel_Juice5.add(pphoto15, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 660, 240, 250));

        jLabel217.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel217.setText("PRODUCT NAME");
        pannel_Juice5.add(jLabel217, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 670, -1, -1));

        jLabel216.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel216.setText("TYPE");
        pannel_Juice5.add(jLabel216, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 700, -1, -1));

        jLabel215.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel215.setText("PRICE");
        pannel_Juice5.add(jLabel215, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 730, -1, -1));

        jLabel214.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel214.setText("SUPPLIER");
        pannel_Juice5.add(jLabel214, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 760, -1, -1));

        jLabel213.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel213.setText("DESCRIPTION");
        pannel_Juice5.add(jLabel213, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 790, -1, -1));

        pname15.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pname15.setText("PRODUCT NAME");
        pannel_Juice5.add(pname15, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 670, -1, -1));

        ptype15.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        ptype15.setText("TYPE");
        pannel_Juice5.add(ptype15, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 700, -1, -1));

        pprice15.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pprice15.setText("PRICE");
        pannel_Juice5.add(pprice15, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 730, -1, -1));

        psupplier15.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        psupplier15.setText("SUPPLIER");
        pannel_Juice5.add(psupplier15, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 760, -1, -1));

        pdescription15.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pdescription15.setText("DESCRIPTION");
        pdescription15.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        pannel_Juice5.add(pdescription15, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 790, 530, 90));

        jLabel22.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel22.setText("JUICES");
        pannel_Juice5.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, -1, -1));

        jLabel23.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel23.setText("5");
        pannel_Juice5.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(990, 30, -1, -1));

        jLabel24.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Juices/juices Assets/Juices Images/Item details bar.png"))); // NOI18N
        pannel_Juice5.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 90, -1, -1));

        jLabel25.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Juices/juices Assets/Juices Images/Item details bar.png"))); // NOI18N
        pannel_Juice5.add(jLabel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 370, -1, -1));

        jLabel26.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Juices/juices Assets/Juices Images/Item details bar.png"))); // NOI18N
        pannel_Juice5.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 650, -1, -1));

        button_next4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Juices/juices Assets/juices Buttons/backbtn.png"))); // NOI18N
        button_next4.setBorder(null);
        button_next4.setBorderPainted(false);
        button_next4.setContentAreaFilled(false);
        button_next4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_next4ActionPerformed(evt);
            }
        });
        pannel_Juice5.add(button_next4, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 940, -1, -1));

        button_back4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Juices/juices Assets/juices Buttons/nextbtn.png"))); // NOI18N
        button_back4.setBorder(null);
        button_back4.setBorderPainted(false);
        button_back4.setContentAreaFilled(false);
        button_back4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_back4ActionPerformed(evt);
            }
        });
        pannel_Juice5.add(button_back4, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 940, -1, -1));

        jPanel2.add(pannel_Juice5, "card3");

        pannel_juice6.setBackground(new java.awt.Color(255, 255, 255));
        pannel_juice6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        pannel_juice6.add(pphoto16, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 90, 240, 250));

        jLabel247.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel247.setText("PRODUCT NAME");
        pannel_juice6.add(jLabel247, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 100, -1, -1));

        jLabel248.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel248.setText("TYPE");
        pannel_juice6.add(jLabel248, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 130, -1, -1));

        jLabel249.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel249.setText("PRICE");
        pannel_juice6.add(jLabel249, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 160, -1, -1));

        jLabel250.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel250.setText("SUPPLIER");
        pannel_juice6.add(jLabel250, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 190, -1, -1));

        jLabel251.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel251.setText("DESCRIPTION");
        pannel_juice6.add(jLabel251, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 220, -1, -1));

        pname16.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pname16.setText("PRODUCT NAME");
        pannel_juice6.add(pname16, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 100, -1, -1));

        ptype16.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        ptype16.setText("TYPE");
        pannel_juice6.add(ptype16, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 130, -1, -1));

        pprice16.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pprice16.setText("PRICE");
        pannel_juice6.add(pprice16, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 160, -1, -1));

        psupplier16.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        psupplier16.setText("SUPPLIER");
        pannel_juice6.add(psupplier16, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 190, -1, -1));

        pdescription16.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pdescription16.setText("DESCRIPTION");
        pdescription16.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        pannel_juice6.add(pdescription16, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 220, 530, 90));
        pannel_juice6.add(pphoto17, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 370, 240, 250));

        jLabel253.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel253.setText("PRODUCT NAME");
        pannel_juice6.add(jLabel253, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 380, -1, -1));

        jLabel254.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel254.setText("TYPE");
        pannel_juice6.add(jLabel254, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 410, -1, -1));

        jLabel255.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel255.setText("PRICE");
        pannel_juice6.add(jLabel255, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 440, -1, -1));

        jLabel256.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel256.setText("SUPPLIER");
        pannel_juice6.add(jLabel256, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 470, -1, -1));

        jLabel257.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel257.setText("DESCRIPTION");
        pannel_juice6.add(jLabel257, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 500, -1, -1));

        pname17.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pname17.setText("PRODUCT NAME");
        pannel_juice6.add(pname17, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 380, -1, -1));

        ptype17.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        ptype17.setText("TYPE");
        pannel_juice6.add(ptype17, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 410, -1, -1));

        pprice17.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pprice17.setText("PRICE");
        pannel_juice6.add(pprice17, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 440, -1, -1));

        psupplier17.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        psupplier17.setText("SUPPLIER");
        pannel_juice6.add(psupplier17, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 470, -1, -1));

        pdescription17.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pdescription17.setText("DESCRIPTION");
        pdescription17.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        pannel_juice6.add(pdescription17, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 500, 530, 90));
        pannel_juice6.add(pphoto18, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 650, 240, 250));

        jLabel263.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel263.setText("PRODUCT NAME");
        pannel_juice6.add(jLabel263, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 660, -1, -1));

        jLabel262.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel262.setText("TYPE");
        pannel_juice6.add(jLabel262, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 690, -1, -1));

        jLabel261.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel261.setText("PRICE");
        pannel_juice6.add(jLabel261, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 720, -1, -1));

        jLabel260.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel260.setText("SUPPLIER");
        pannel_juice6.add(jLabel260, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 750, -1, -1));

        jLabel259.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel259.setText("DESCRIPTION");
        pannel_juice6.add(jLabel259, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 780, -1, -1));

        pname18.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pname18.setText("PRODUCT NAME");
        pannel_juice6.add(pname18, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 660, -1, -1));

        ptype18.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        ptype18.setText("TYPE");
        pannel_juice6.add(ptype18, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 690, -1, -1));

        pprice18.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pprice18.setText("PRICE");
        pannel_juice6.add(pprice18, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 720, -1, -1));

        psupplier18.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        psupplier18.setText("SUPPLIER");
        pannel_juice6.add(psupplier18, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 750, -1, -1));

        pdescription18.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        pdescription18.setText("DESCRIPTION");
        pdescription18.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        pannel_juice6.add(pdescription18, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 780, 530, 90));

        jLabel27.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel27.setText("JUICES");
        pannel_juice6.add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, -1, -1));

        jLabel28.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel28.setText("6");
        pannel_juice6.add(jLabel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(990, 30, -1, -1));

        jLabel29.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Juices/juices Assets/Juices Images/Item details bar.png"))); // NOI18N
        pannel_juice6.add(jLabel29, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 90, -1, -1));

        jLabel30.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Juices/juices Assets/Juices Images/Item details bar.png"))); // NOI18N
        pannel_juice6.add(jLabel30, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 370, -1, -1));

        jLabel31.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Juices/juices Assets/Juices Images/Item details bar.png"))); // NOI18N
        pannel_juice6.add(jLabel31, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 650, -1, -1));

        button_back5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Juices/juices Assets/juices Buttons/backbtn.png"))); // NOI18N
        button_back5.setBorder(null);
        button_back5.setBorderPainted(false);
        button_back5.setContentAreaFilled(false);
        button_back5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_back5ActionPerformed(evt);
            }
        });
        pannel_juice6.add(button_back5, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 940, -1, -1));

        jPanel2.add(pannel_juice6, "card2");

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 0, 1090, 1030));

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

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Juices/juices Assets/Juices Images/All_background.png"))); // NOI18N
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
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        E_Registration_juice  regjui = new E_Registration_juice ();
        regjui.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        E_Update_juice upjui = new E_Update_juice();
        upjui.setVisible(true);
        this.dispose();;
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        E_Delete_juice dejup = new  E_Delete_juice();
        dejup.setVisible(true);
        this.dispose();
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        Emp_dash edash = new  Emp_dash ();
        edash.setVisible(true);
        this.dispose();         // TODO add your handling code here:
    }//GEN-LAST:event_jButton7ActionPerformed

    private void button_back6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_back6ActionPerformed
        pannel_juice1.setVisible(false);
        pannel_juice2.setVisible(true);
        pannel_Juice3.setVisible(false);
        pannel_juice4.setVisible(false);
        pannel_Juice5.setVisible(false);
        pannel_juice6.setVisible(false);
        // TODO add your handling code here:
    }//GEN-LAST:event_button_back6ActionPerformed

    private void button_next1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_next1ActionPerformed
        pannel_juice1.setVisible(true);
        pannel_juice2.setVisible(false);
        pannel_Juice3.setVisible(false);
        pannel_juice4.setVisible(false);
        pannel_Juice5.setVisible(false);
        pannel_juice6.setVisible(false);         // TODO add your handling code here:
    }//GEN-LAST:event_button_next1ActionPerformed

    private void button_back1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_back1ActionPerformed
        pannel_juice1.setVisible(false);
        pannel_juice2.setVisible(false);
        pannel_Juice3.setVisible(true);
        pannel_juice4.setVisible(false);
        pannel_Juice5.setVisible(false);
        pannel_juice6.setVisible(false);        // TODO add your handling code here:
    }//GEN-LAST:event_button_back1ActionPerformed

    private void button_next2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_next2ActionPerformed
        pannel_juice1.setVisible(false);
        pannel_juice2.setVisible(true);
        pannel_Juice3.setVisible(false);
        pannel_juice4.setVisible(false);
        pannel_Juice5.setVisible(false);
        pannel_juice6.setVisible(false);         // TODO add your handling code here:
    }//GEN-LAST:event_button_next2ActionPerformed

    private void button_back2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_back2ActionPerformed
        pannel_juice1.setVisible(false);
        pannel_juice2.setVisible(false);
        pannel_Juice3.setVisible(false);
        pannel_juice4.setVisible(true);
        pannel_Juice5.setVisible(false);
        pannel_juice6.setVisible(false);        // TODO add your handling code here:
    }//GEN-LAST:event_button_back2ActionPerformed

    private void button_next3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_next3ActionPerformed
        pannel_juice1.setVisible(false);
        pannel_juice2.setVisible(false);
        pannel_Juice3.setVisible(true);
        pannel_juice4.setVisible(false);
        pannel_Juice5.setVisible(false);
        pannel_juice6.setVisible(false);         // TODO add your handling code here:
    }//GEN-LAST:event_button_next3ActionPerformed

    private void button_back3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_back3ActionPerformed
        pannel_juice1.setVisible(false);
        pannel_juice2.setVisible(false);
        pannel_Juice3.setVisible(false);
        pannel_juice4.setVisible(false);
        pannel_Juice5.setVisible(true);
        pannel_juice6.setVisible(false);        // TODO add your handling code here:
    }//GEN-LAST:event_button_back3ActionPerformed

    private void button_next4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_next4ActionPerformed
        pannel_juice1.setVisible(false);
        pannel_juice2.setVisible(false);
        pannel_Juice3.setVisible(false);
        pannel_juice4.setVisible(true);
        pannel_Juice5.setVisible(false);
        pannel_juice6.setVisible(false);        // TODO add your handling code here:
    }//GEN-LAST:event_button_next4ActionPerformed

    private void button_back4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_back4ActionPerformed
        pannel_juice1.setVisible(false);
        pannel_juice2.setVisible(false);
        pannel_Juice3.setVisible(false);
        pannel_juice4.setVisible(false);
        pannel_Juice5.setVisible(false);
        pannel_juice6.setVisible(true);        // TODO add your handling code here:
    }//GEN-LAST:event_button_back4ActionPerformed

    private void button_back5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_back5ActionPerformed
        pannel_juice1.setVisible(false);
        pannel_juice2.setVisible(false);
        pannel_Juice3.setVisible(false);
        pannel_juice4.setVisible(false);
        pannel_Juice5.setVisible(true);
        pannel_juice6.setVisible(false);         // TODO add your handling code here:
    }//GEN-LAST:event_button_back5ActionPerformed

    private void refreshbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_refreshbtnActionPerformed
        int response = JOptionPane.showConfirmDialog(null, "Are You Sure To Refresh The Application?", "Confirm",
            JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (response == JOptionPane.YES_OPTION) {

            dbresetsjuices();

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
            java.util.logging.Logger.getLogger(E_juices.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(E_juices.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(E_juices.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(E_juices.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new E_juices().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton button_back1;
    private javax.swing.JButton button_back2;
    private javax.swing.JButton button_back3;
    private javax.swing.JButton button_back4;
    private javax.swing.JButton button_back5;
    private javax.swing.JButton button_back6;
    private javax.swing.JButton button_next1;
    private javax.swing.JButton button_next2;
    private javax.swing.JButton button_next3;
    private javax.swing.JButton button_next4;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel100;
    private javax.swing.JLabel jLabel101;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel125;
    private javax.swing.JLabel jLabel126;
    private javax.swing.JLabel jLabel127;
    private javax.swing.JLabel jLabel128;
    private javax.swing.JLabel jLabel129;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel130;
    private javax.swing.JLabel jLabel131;
    private javax.swing.JLabel jLabel132;
    private javax.swing.JLabel jLabel133;
    private javax.swing.JLabel jLabel134;
    private javax.swing.JLabel jLabel135;
    private javax.swing.JLabel jLabel136;
    private javax.swing.JLabel jLabel137;
    private javax.swing.JLabel jLabel138;
    private javax.swing.JLabel jLabel139;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel143;
    private javax.swing.JLabel jLabel144;
    private javax.swing.JLabel jLabel145;
    private javax.swing.JLabel jLabel146;
    private javax.swing.JLabel jLabel147;
    private javax.swing.JLabel jLabel148;
    private javax.swing.JLabel jLabel149;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel150;
    private javax.swing.JLabel jLabel151;
    private javax.swing.JLabel jLabel152;
    private javax.swing.JLabel jLabel153;
    private javax.swing.JLabel jLabel154;
    private javax.swing.JLabel jLabel155;
    private javax.swing.JLabel jLabel156;
    private javax.swing.JLabel jLabel157;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel213;
    private javax.swing.JLabel jLabel214;
    private javax.swing.JLabel jLabel215;
    private javax.swing.JLabel jLabel216;
    private javax.swing.JLabel jLabel217;
    private javax.swing.JLabel jLabel218;
    private javax.swing.JLabel jLabel219;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel220;
    private javax.swing.JLabel jLabel221;
    private javax.swing.JLabel jLabel222;
    private javax.swing.JLabel jLabel223;
    private javax.swing.JLabel jLabel224;
    private javax.swing.JLabel jLabel225;
    private javax.swing.JLabel jLabel226;
    private javax.swing.JLabel jLabel227;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel247;
    private javax.swing.JLabel jLabel248;
    private javax.swing.JLabel jLabel249;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel250;
    private javax.swing.JLabel jLabel251;
    private javax.swing.JLabel jLabel253;
    private javax.swing.JLabel jLabel254;
    private javax.swing.JLabel jLabel255;
    private javax.swing.JLabel jLabel256;
    private javax.swing.JLabel jLabel257;
    private javax.swing.JLabel jLabel259;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel260;
    private javax.swing.JLabel jLabel261;
    private javax.swing.JLabel jLabel262;
    private javax.swing.JLabel jLabel263;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel72;
    private javax.swing.JLabel jLabel73;
    private javax.swing.JLabel jLabel74;
    private javax.swing.JLabel jLabel75;
    private javax.swing.JLabel jLabel76;
    private javax.swing.JLabel jLabel77;
    private javax.swing.JLabel jLabel78;
    private javax.swing.JLabel jLabel79;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel80;
    private javax.swing.JLabel jLabel81;
    private javax.swing.JLabel jLabel82;
    private javax.swing.JLabel jLabel83;
    private javax.swing.JLabel jLabel84;
    private javax.swing.JLabel jLabel85;
    private javax.swing.JLabel jLabel86;
    private javax.swing.JLabel jLabel87;
    private javax.swing.JLabel jLabel88;
    private javax.swing.JLabel jLabel89;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLabel jLabel90;
    private javax.swing.JLabel jLabel91;
    private javax.swing.JLabel jLabel92;
    private javax.swing.JLabel jLabel93;
    private javax.swing.JLabel jLabel94;
    private javax.swing.JLabel jLabel95;
    private javax.swing.JLabel jLabel96;
    private javax.swing.JLabel jLabel97;
    private javax.swing.JLabel jLabel98;
    private javax.swing.JLabel jLabel99;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel pannel_Juice3;
    private javax.swing.JPanel pannel_Juice5;
    private javax.swing.JPanel pannel_juice1;
    private javax.swing.JPanel pannel_juice2;
    private javax.swing.JPanel pannel_juice4;
    private javax.swing.JPanel pannel_juice6;
    private javax.swing.JLabel pdescription1;
    private javax.swing.JLabel pdescription10;
    private javax.swing.JLabel pdescription11;
    private javax.swing.JLabel pdescription12;
    private javax.swing.JLabel pdescription13;
    private javax.swing.JLabel pdescription14;
    private javax.swing.JLabel pdescription15;
    private javax.swing.JLabel pdescription16;
    private javax.swing.JLabel pdescription17;
    private javax.swing.JLabel pdescription18;
    private javax.swing.JLabel pdescription2;
    private javax.swing.JLabel pdescription3;
    private javax.swing.JLabel pdescription4;
    private javax.swing.JLabel pdescription5;
    private javax.swing.JLabel pdescription6;
    private javax.swing.JLabel pdescription7;
    private javax.swing.JLabel pdescription8;
    private javax.swing.JLabel pdescription9;
    private javax.swing.JLabel pname1;
    private javax.swing.JLabel pname10;
    private javax.swing.JLabel pname11;
    private javax.swing.JLabel pname12;
    private javax.swing.JLabel pname13;
    private javax.swing.JLabel pname14;
    private javax.swing.JLabel pname15;
    private javax.swing.JLabel pname16;
    private javax.swing.JLabel pname17;
    private javax.swing.JLabel pname18;
    private javax.swing.JLabel pname2;
    private javax.swing.JLabel pname3;
    private javax.swing.JLabel pname4;
    private javax.swing.JLabel pname5;
    private javax.swing.JLabel pname6;
    private javax.swing.JLabel pname7;
    private javax.swing.JLabel pname8;
    private javax.swing.JLabel pname9;
    private javax.swing.JLabel pphoto1;
    private javax.swing.JLabel pphoto10;
    private javax.swing.JLabel pphoto11;
    private javax.swing.JLabel pphoto12;
    private javax.swing.JLabel pphoto13;
    private javax.swing.JLabel pphoto14;
    private javax.swing.JLabel pphoto15;
    private javax.swing.JLabel pphoto16;
    private javax.swing.JLabel pphoto17;
    private javax.swing.JLabel pphoto18;
    private javax.swing.JLabel pphoto2;
    private javax.swing.JLabel pphoto3;
    private javax.swing.JLabel pphoto4;
    private javax.swing.JLabel pphoto5;
    private javax.swing.JLabel pphoto6;
    private javax.swing.JLabel pphoto7;
    private javax.swing.JLabel pphoto8;
    private javax.swing.JLabel pphoto9;
    private javax.swing.JLabel pprice1;
    private javax.swing.JLabel pprice10;
    private javax.swing.JLabel pprice11;
    private javax.swing.JLabel pprice12;
    private javax.swing.JLabel pprice13;
    private javax.swing.JLabel pprice14;
    private javax.swing.JLabel pprice15;
    private javax.swing.JLabel pprice16;
    private javax.swing.JLabel pprice17;
    private javax.swing.JLabel pprice18;
    private javax.swing.JLabel pprice2;
    private javax.swing.JLabel pprice3;
    private javax.swing.JLabel pprice4;
    private javax.swing.JLabel pprice5;
    private javax.swing.JLabel pprice6;
    private javax.swing.JLabel pprice7;
    private javax.swing.JLabel pprice8;
    private javax.swing.JLabel pprice9;
    private javax.swing.JLabel psupplier1;
    private javax.swing.JLabel psupplier10;
    private javax.swing.JLabel psupplier11;
    private javax.swing.JLabel psupplier12;
    private javax.swing.JLabel psupplier13;
    private javax.swing.JLabel psupplier14;
    private javax.swing.JLabel psupplier15;
    private javax.swing.JLabel psupplier16;
    private javax.swing.JLabel psupplier17;
    private javax.swing.JLabel psupplier18;
    private javax.swing.JLabel psupplier2;
    private javax.swing.JLabel psupplier3;
    private javax.swing.JLabel psupplier4;
    private javax.swing.JLabel psupplier5;
    private javax.swing.JLabel psupplier6;
    private javax.swing.JLabel psupplier7;
    private javax.swing.JLabel psupplier8;
    private javax.swing.JLabel psupplier9;
    private javax.swing.JLabel ptype1;
    private javax.swing.JLabel ptype10;
    private javax.swing.JLabel ptype11;
    private javax.swing.JLabel ptype12;
    private javax.swing.JLabel ptype13;
    private javax.swing.JLabel ptype14;
    private javax.swing.JLabel ptype15;
    private javax.swing.JLabel ptype16;
    private javax.swing.JLabel ptype17;
    private javax.swing.JLabel ptype18;
    private javax.swing.JLabel ptype2;
    private javax.swing.JLabel ptype3;
    private javax.swing.JLabel ptype4;
    private javax.swing.JLabel ptype5;
    private javax.swing.JLabel ptype6;
    private javax.swing.JLabel ptype7;
    private javax.swing.JLabel ptype8;
    private javax.swing.JLabel ptype9;
    private javax.swing.JButton refreshbtn;
    // End of variables declaration//GEN-END:variables
}
