/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package screens.Manaage_Employee_Screen;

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
import screens.DashBoard.Dashbaord;
import screens.Employee.Employee_delete;
import screens.Employee.Employee_reg;
import screens.Employee.Employee_update;

/**
 *
 * @author User1
 */
public class Manage_emp extends javax.swing.JFrame {

    /**
     * Creates new form Manage_emp
     */
    public Manage_emp() {
        initComponents();
        data1();
          
        data2();
        data3();
        data4();
        data5();
        data6();
       data7();
        data8();
        data9();
       data10();
    }
    
     public void dbresetsEmployees(){
        
       try {
        Connection con = Dbconnection.Dbconnection();
        Statement stmt = con.createStatement();

        String sqlSetNum = "SET @num := 0";
        stmt.execute(sqlSetNum);

        String sqlUpdateIds = "UPDATE employee SET empid = @num := (@num + 1)";
        stmt.execute(sqlUpdateIds);

        String sqlResetAutoIncrement = "ALTER TABLE employee AUTO_INCREMENT = 1";
        stmt.execute(sqlResetAutoIncrement);

//        JOptionPane.showMessageDialog(null, "Refresh SucessFul");
        

    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Error resetting database: " + e.getMessage());
    }

    }  
    public void data1(){
    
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
            empprofilephoto2.setIcon(imageIcon);
    
    empname1.setText(name);
    empage1.setText(String.valueOf(age));
    empgender1.setText(gender);
    empidno1.setText(idno); 
    empphoneno1.setText(String.valueOf(phoneNumber)); 
    empaddress1.setText(Address);
    empemailaddress1.setText(Email);
    empeducation1.setText(education);

   
    
    }
        } catch (Exception e) {
        }
    
    }
     public void data2(){
    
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
            empprofilephoto2.setIcon(imageIcon);
    
    empname1.setText(name);
    empage1.setText(String.valueOf(age));
    empgender1.setText(gender);
    empidno1.setText(idno); 
    empphoneno1.setText(String.valueOf(phoneNumber)); 
    empaddress1.setText(Address);
    empemailaddress1.setText(Email);

    empeducation1.setText(education);

   
    
    }
        } catch (Exception e) {
        }
    
    }
    
      public void data3(){
    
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
            empprofilephoto3.setIcon(imageIcon);
    
    empname2.setText(name);
    empage2.setText(String.valueOf(age));
    empgender2.setText(gender);
    empidno2.setText(idno); 
    empphoneno2.setText(String.valueOf(phoneNumber)); 
    empaddress2.setText(Address);
    empemailaddress2.setText(Email);

    empeducation2.setText(education);

   
    
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
     
      public void data4(){
    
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
            empprofilephoto1.setIcon(imageIcon);
    
    empname3.setText(name);
    empage3.setText(String.valueOf(age));
    empgender3.setText(gender);
    empidno3.setText(idno); 
    empphoneno3.setText(String.valueOf(phoneNumber)); 
    empaddress3.setText(Address);
    empemailaddress3.setText(Email);

    empeducation3.setText(education);

   
    
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
      
      public void data5(){
    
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
            empprofilephoto4.setIcon(imageIcon);
    
    empname4.setText(name);
    empage4.setText(String.valueOf(age));
    empgender4.setText(gender);
    empidno4.setText(idno); 
    empphoneno4.setText(String.valueOf(phoneNumber)); 
    empaddress4.setText(Address);
    empemailaddress4.setText(Email);

    empeducation4.setText(education);

   
    
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
      
      public void data6(){
    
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
            empprofilephoto5.setIcon(imageIcon);
    
    empname5.setText(name);
    empage5.setText(String.valueOf(age));
    empgender5.setText(gender);
    empidno5.setText(idno); 
    empphoneno5.setText(String.valueOf(phoneNumber)); 
    empaddress5.setText(Address);
    empemailaddress5.setText(Email);

    empeducation5.setText(education);

   
    
    }
        } catch (Exception e) {
            System.out.println(e);
        }
        
        
    
    }
      
      public void data7(){
    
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
            empprofilephoto6.setIcon(imageIcon);
    
    empname6.setText(name);
    empage6.setText(String.valueOf(age));
    empgender6.setText(gender);
    empidno6.setText(idno); 
    empphoneno6.setText(String.valueOf(phoneNumber)); 
    empaddress6.setText(Address);
    empemailaddress6.setText(Email);

    empeducation6.setText(education);

   
    
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
         public void data8(){
    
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
            empprofilephoto7.setIcon(imageIcon);
    
    empname7.setText(name);
    empage7.setText(String.valueOf(age));
    empgender7.setText(gender);
    empidno7.setText(idno); 
    empphoneno7.setText(String.valueOf(phoneNumber)); 
    empaddress7.setText(Address);
    empemailaddress7.setText(Email);
  
    empeducation7.setText(education);

   
    
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
      
      
      public void data9(){
    
        String sql = "Select * from employee where empid = 8";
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
            empprofilephoto8.setIcon(imageIcon);
    
    empname8.setText(name);
    empage8.setText(String.valueOf(age));
    empgender8.setText(gender);
    empidno8.setText(idno); 
    empphoneno8.setText(String.valueOf(phoneNumber)); 
    empaddress8.setText(Address);
    empemailaddress8.setText(Email);

    empeducation8.setText(education);

   
    
    }
        } catch (Exception e) {
            System.out.println(e);
        }
    
    }
      
      public void data10(){
    
        String sql = "Select * from employee where empid = 9";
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
            empprofilephoto9.setIcon(imageIcon);
    
    empname9.setText(name);
    empage9.setText(String.valueOf(age));
    empgender9.setText(gender);
    empidno9.setText(idno); 
    empphoneno9.setText(String.valueOf(phoneNumber)); 
    empaddress9.setText(Address);
    empemailaddress9.setText(Email);

    empeducation9.setText(education);

   
    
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
        closebtn = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        Epannel1 = new javax.swing.JPanel();
        empprofilephoto2 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        jLabel32 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();
        jLabel34 = new javax.swing.JLabel();
        jLabel35 = new javax.swing.JLabel();
        jLabel36 = new javax.swing.JLabel();
        jLabel179 = new javax.swing.JLabel();
        empname1 = new javax.swing.JLabel();
        empage1 = new javax.swing.JLabel();
        empgender1 = new javax.swing.JLabel();
        empidno1 = new javax.swing.JLabel();
        empphoneno1 = new javax.swing.JLabel();
        empaddress1 = new javax.swing.JLabel();
        empemailaddress1 = new javax.swing.JLabel();
        empeducation1 = new javax.swing.JLabel();
        empprofilephoto3 = new javax.swing.JLabel();
        jLabel37 = new javax.swing.JLabel();
        jLabel38 = new javax.swing.JLabel();
        jLabel39 = new javax.swing.JLabel();
        jLabel40 = new javax.swing.JLabel();
        jLabel41 = new javax.swing.JLabel();
        jLabel42 = new javax.swing.JLabel();
        jLabel43 = new javax.swing.JLabel();
        jLabel180 = new javax.swing.JLabel();
        empeducation2 = new javax.swing.JLabel();
        empemailaddress2 = new javax.swing.JLabel();
        empaddress2 = new javax.swing.JLabel();
        empphoneno2 = new javax.swing.JLabel();
        empidno2 = new javax.swing.JLabel();
        empgender2 = new javax.swing.JLabel();
        empage2 = new javax.swing.JLabel();
        empname2 = new javax.swing.JLabel();
        empprofilephoto1 = new javax.swing.JLabel();
        jLabel182 = new javax.swing.JLabel();
        jLabel183 = new javax.swing.JLabel();
        jLabel187 = new javax.swing.JLabel();
        jLabel181 = new javax.swing.JLabel();
        jLabel188 = new javax.swing.JLabel();
        jLabel184 = new javax.swing.JLabel();
        jLabel186 = new javax.swing.JLabel();
        jLabel185 = new javax.swing.JLabel();
        empeducation3 = new javax.swing.JLabel();
        empemailaddress3 = new javax.swing.JLabel();
        empaddress3 = new javax.swing.JLabel();
        empphoneno3 = new javax.swing.JLabel();
        empidno3 = new javax.swing.JLabel();
        empgender3 = new javax.swing.JLabel();
        empage3 = new javax.swing.JLabel();
        empname3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jButton16 = new javax.swing.JButton();
        Epannel2 = new javax.swing.JPanel();
        empprofilephoto4 = new javax.swing.JLabel();
        jLabel189 = new javax.swing.JLabel();
        jLabel190 = new javax.swing.JLabel();
        jLabel191 = new javax.swing.JLabel();
        jLabel192 = new javax.swing.JLabel();
        jLabel193 = new javax.swing.JLabel();
        jLabel194 = new javax.swing.JLabel();
        jLabel195 = new javax.swing.JLabel();
        jLabel196 = new javax.swing.JLabel();
        empeducation4 = new javax.swing.JLabel();
        empemailaddress4 = new javax.swing.JLabel();
        empaddress4 = new javax.swing.JLabel();
        empphoneno4 = new javax.swing.JLabel();
        empidno4 = new javax.swing.JLabel();
        empgender4 = new javax.swing.JLabel();
        empage4 = new javax.swing.JLabel();
        empname4 = new javax.swing.JLabel();
        empprofilephoto5 = new javax.swing.JLabel();
        jLabel200 = new javax.swing.JLabel();
        jLabel199 = new javax.swing.JLabel();
        jLabel203 = new javax.swing.JLabel();
        jLabel201 = new javax.swing.JLabel();
        jLabel197 = new javax.swing.JLabel();
        jLabel198 = new javax.swing.JLabel();
        jLabel202 = new javax.swing.JLabel();
        jLabel204 = new javax.swing.JLabel();
        empname5 = new javax.swing.JLabel();
        empage5 = new javax.swing.JLabel();
        empgender5 = new javax.swing.JLabel();
        empidno5 = new javax.swing.JLabel();
        empphoneno5 = new javax.swing.JLabel();
        empaddress5 = new javax.swing.JLabel();
        empemailaddress5 = new javax.swing.JLabel();
        empeducation5 = new javax.swing.JLabel();
        empprofilephoto6 = new javax.swing.JLabel();
        jLabel208 = new javax.swing.JLabel();
        jLabel209 = new javax.swing.JLabel();
        jLabel212 = new javax.swing.JLabel();
        jLabel210 = new javax.swing.JLabel();
        jLabel211 = new javax.swing.JLabel();
        jLabel207 = new javax.swing.JLabel();
        jLabel206 = new javax.swing.JLabel();
        jLabel205 = new javax.swing.JLabel();
        empname6 = new javax.swing.JLabel();
        empage6 = new javax.swing.JLabel();
        empgender6 = new javax.swing.JLabel();
        empidno6 = new javax.swing.JLabel();
        empphoneno6 = new javax.swing.JLabel();
        empaddress6 = new javax.swing.JLabel();
        empemailaddress6 = new javax.swing.JLabel();
        empeducation6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jButton9 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        Epannel3 = new javax.swing.JPanel();
        empprofilephoto9 = new javax.swing.JLabel();
        empgender9 = new javax.swing.JLabel();
        jLabel229 = new javax.swing.JLabel();
        jLabel230 = new javax.swing.JLabel();
        empemailaddress9 = new javax.swing.JLabel();
        jLabel231 = new javax.swing.JLabel();
        jLabel232 = new javax.swing.JLabel();
        jLabel233 = new javax.swing.JLabel();
        jLabel234 = new javax.swing.JLabel();
        empage9 = new javax.swing.JLabel();
        empidno9 = new javax.swing.JLabel();
        jLabel235 = new javax.swing.JLabel();
        empphoneno9 = new javax.swing.JLabel();
        empeducation9 = new javax.swing.JLabel();
        jLabel236 = new javax.swing.JLabel();
        empaddress9 = new javax.swing.JLabel();
        empname9 = new javax.swing.JLabel();
        jLabel221 = new javax.swing.JLabel();
        empaddress8 = new javax.swing.JLabel();
        empeducation8 = new javax.swing.JLabel();
        jLabel222 = new javax.swing.JLabel();
        empgender8 = new javax.swing.JLabel();
        empphoneno8 = new javax.swing.JLabel();
        jLabel223 = new javax.swing.JLabel();
        jLabel224 = new javax.swing.JLabel();
        jLabel225 = new javax.swing.JLabel();
        jLabel226 = new javax.swing.JLabel();
        jLabel227 = new javax.swing.JLabel();
        empage8 = new javax.swing.JLabel();
        empemailaddress8 = new javax.swing.JLabel();
        empidno8 = new javax.swing.JLabel();
        empname8 = new javax.swing.JLabel();
        jLabel228 = new javax.swing.JLabel();
        empprofilephoto8 = new javax.swing.JLabel();
        jLabel213 = new javax.swing.JLabel();
        jLabel214 = new javax.swing.JLabel();
        jLabel215 = new javax.swing.JLabel();
        jLabel216 = new javax.swing.JLabel();
        jLabel217 = new javax.swing.JLabel();
        jLabel218 = new javax.swing.JLabel();
        jLabel219 = new javax.swing.JLabel();
        jLabel220 = new javax.swing.JLabel();
        empname7 = new javax.swing.JLabel();
        empage7 = new javax.swing.JLabel();
        empgender7 = new javax.swing.JLabel();
        empidno7 = new javax.swing.JLabel();
        empphoneno7 = new javax.swing.JLabel();
        empaddress7 = new javax.swing.JLabel();
        empemailaddress7 = new javax.swing.JLabel();
        empeducation7 = new javax.swing.JLabel();
        empprofilephoto7 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jButton10 = new javax.swing.JButton();
        jButton11 = new javax.swing.JButton();
        Epannel4 = new javax.swing.JPanel();
        jLabel253 = new javax.swing.JLabel();
        empphoneno12 = new javax.swing.JLabel();
        empemailaddress12 = new javax.swing.JLabel();
        jLabel254 = new javax.swing.JLabel();
        jLabel255 = new javax.swing.JLabel();
        jLabel256 = new javax.swing.JLabel();
        empname12 = new javax.swing.JLabel();
        jLabel257 = new javax.swing.JLabel();
        jLabel258 = new javax.swing.JLabel();
        empage12 = new javax.swing.JLabel();
        jLabel259 = new javax.swing.JLabel();
        jLabel260 = new javax.swing.JLabel();
        empprofilephoto12 = new javax.swing.JLabel();
        empeducation12 = new javax.swing.JLabel();
        empaddress12 = new javax.swing.JLabel();
        empgender12 = new javax.swing.JLabel();
        empidno12 = new javax.swing.JLabel();
        empprofilephoto11 = new javax.swing.JLabel();
        empphoneno11 = new javax.swing.JLabel();
        empidno11 = new javax.swing.JLabel();
        jLabel245 = new javax.swing.JLabel();
        empage11 = new javax.swing.JLabel();
        empemailaddress11 = new javax.swing.JLabel();
        jLabel246 = new javax.swing.JLabel();
        empname11 = new javax.swing.JLabel();
        jLabel247 = new javax.swing.JLabel();
        jLabel248 = new javax.swing.JLabel();
        empeducation11 = new javax.swing.JLabel();
        jLabel249 = new javax.swing.JLabel();
        empgender11 = new javax.swing.JLabel();
        jLabel250 = new javax.swing.JLabel();
        jLabel251 = new javax.swing.JLabel();
        jLabel252 = new javax.swing.JLabel();
        empaddress11 = new javax.swing.JLabel();
        jLabel237 = new javax.swing.JLabel();
        empname10 = new javax.swing.JLabel();
        jLabel238 = new javax.swing.JLabel();
        jLabel239 = new javax.swing.JLabel();
        empgender10 = new javax.swing.JLabel();
        empemailaddress10 = new javax.swing.JLabel();
        jLabel240 = new javax.swing.JLabel();
        empphoneno10 = new javax.swing.JLabel();
        empeducation10 = new javax.swing.JLabel();
        empage10 = new javax.swing.JLabel();
        empidno10 = new javax.swing.JLabel();
        jLabel241 = new javax.swing.JLabel();
        jLabel242 = new javax.swing.JLabel();
        empprofilephoto10 = new javax.swing.JLabel();
        empaddress10 = new javax.swing.JLabel();
        jLabel243 = new javax.swing.JLabel();
        jLabel244 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jButton12 = new javax.swing.JButton();
        jButton13 = new javax.swing.JButton();
        Epannel5 = new javax.swing.JPanel();
        empeducation15 = new javax.swing.JLabel();
        jLabel277 = new javax.swing.JLabel();
        empidno15 = new javax.swing.JLabel();
        jLabel278 = new javax.swing.JLabel();
        empage15 = new javax.swing.JLabel();
        jLabel279 = new javax.swing.JLabel();
        empaddress15 = new javax.swing.JLabel();
        empphoneno15 = new javax.swing.JLabel();
        empemailaddress15 = new javax.swing.JLabel();
        empprofilephoto15 = new javax.swing.JLabel();
        jLabel280 = new javax.swing.JLabel();
        jLabel281 = new javax.swing.JLabel();
        jLabel282 = new javax.swing.JLabel();
        empname15 = new javax.swing.JLabel();
        empgender15 = new javax.swing.JLabel();
        jLabel283 = new javax.swing.JLabel();
        jLabel284 = new javax.swing.JLabel();
        jLabel269 = new javax.swing.JLabel();
        jLabel270 = new javax.swing.JLabel();
        empprofilephoto14 = new javax.swing.JLabel();
        jLabel271 = new javax.swing.JLabel();
        empname14 = new javax.swing.JLabel();
        empphoneno14 = new javax.swing.JLabel();
        empage14 = new javax.swing.JLabel();
        jLabel272 = new javax.swing.JLabel();
        empaddress14 = new javax.swing.JLabel();
        jLabel273 = new javax.swing.JLabel();
        jLabel274 = new javax.swing.JLabel();
        jLabel275 = new javax.swing.JLabel();
        empeducation14 = new javax.swing.JLabel();
        jLabel276 = new javax.swing.JLabel();
        empemailaddress14 = new javax.swing.JLabel();
        empidno14 = new javax.swing.JLabel();
        empgender14 = new javax.swing.JLabel();
        empprofilephoto13 = new javax.swing.JLabel();
        jLabel261 = new javax.swing.JLabel();
        jLabel262 = new javax.swing.JLabel();
        jLabel263 = new javax.swing.JLabel();
        jLabel264 = new javax.swing.JLabel();
        jLabel265 = new javax.swing.JLabel();
        jLabel266 = new javax.swing.JLabel();
        jLabel267 = new javax.swing.JLabel();
        jLabel268 = new javax.swing.JLabel();
        empname13 = new javax.swing.JLabel();
        empage13 = new javax.swing.JLabel();
        empgender13 = new javax.swing.JLabel();
        empidno13 = new javax.swing.JLabel();
        empphoneno13 = new javax.swing.JLabel();
        empaddress13 = new javax.swing.JLabel();
        empemailaddress13 = new javax.swing.JLabel();
        empeducation13 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jButton15 = new javax.swing.JButton();
        refreshbtn = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        closebtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/menu/Menu Buttons/closebutton.png"))); // NOI18N
        closebtn.setBorder(null);
        closebtn.setBorderPainted(false);
        closebtn.setContentAreaFilled(false);
        closebtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        closebtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                closebtnActionPerformed(evt);
            }
        });
        jPanel1.add(closebtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 700, -1, -1));

        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manaage_Employee_Screen/Manage_emp_Assets/buttons/dashbrdbtn.png"))); // NOI18N
        jButton2.setBorder(null);
        jButton2.setBorderPainted(false);
        jButton2.setContentAreaFilled(false);
        jButton2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 280, -1, -1));

        jButton5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manaage_Employee_Screen/Manage_emp_Assets/buttons/registerbtn.png"))); // NOI18N
        jButton5.setBorder(null);
        jButton5.setBorderPainted(false);
        jButton5.setContentAreaFilled(false);
        jButton5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 500, -1, -1));

        jButton6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manaage_Employee_Screen/Manage_emp_Assets/buttons/updatebtn.png"))); // NOI18N
        jButton6.setBorder(null);
        jButton6.setBorderPainted(false);
        jButton6.setContentAreaFilled(false);
        jButton6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 560, -1, -1));

        jButton7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manaage_Employee_Screen/Manage_emp_Assets/buttons/deletebtn.png"))); // NOI18N
        jButton7.setBorder(null);
        jButton7.setBorderPainted(false);
        jButton7.setContentAreaFilled(false);
        jButton7.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton7, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 620, -1, -1));

        jPanel2.setLayout(new java.awt.CardLayout());

        Epannel1.setBackground(new java.awt.Color(255, 255, 255));
        Epannel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        empprofilephoto2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        empprofilephoto2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        empprofilephoto2.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
        Epannel1.add(empprofilephoto2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 110, 240, 260));

        jLabel30.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel30.setText("NAME");
        Epannel1.add(jLabel30, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 110, -1, -1));

        jLabel31.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel31.setText("AGE");
        Epannel1.add(jLabel31, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 140, -1, -1));

        jLabel32.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel32.setText("GENDER");
        Epannel1.add(jLabel32, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 170, -1, -1));

        jLabel33.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel33.setText("ID NO");
        Epannel1.add(jLabel33, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 200, -1, -1));

        jLabel34.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel34.setText("PHONE NO");
        Epannel1.add(jLabel34, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 230, -1, -1));

        jLabel35.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel35.setText("ADDRESS");
        Epannel1.add(jLabel35, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 260, -1, -1));

        jLabel36.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel36.setText("E-MAIL ADDRESS");
        Epannel1.add(jLabel36, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 290, -1, -1));

        jLabel179.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel179.setText("EDUCATION");
        Epannel1.add(jLabel179, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 320, -1, -1));

        empname1.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        empname1.setText("Sadun");
        Epannel1.add(empname1, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 110, -1, -1));

        empage1.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empage1.setText("AGE");
        Epannel1.add(empage1, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 140, -1, -1));

        empgender1.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empgender1.setText("GENDER");
        Epannel1.add(empgender1, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 170, -1, -1));

        empidno1.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empidno1.setText("ID NO");
        empidno1.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        Epannel1.add(empidno1, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 200, -1, -1));

        empphoneno1.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empphoneno1.setText("PHONE NO");
        Epannel1.add(empphoneno1, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 230, -1, -1));

        empaddress1.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empaddress1.setText("ADDRESS");
        Epannel1.add(empaddress1, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 260, -1, -1));

        empemailaddress1.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empemailaddress1.setText("E-MAIL ADDRESS");
        Epannel1.add(empemailaddress1, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 290, -1, -1));

        empeducation1.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empeducation1.setText("EDUCATION");
        Epannel1.add(empeducation1, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 320, -1, -1));

        empprofilephoto3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        empprofilephoto3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        empprofilephoto3.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
        Epannel1.add(empprofilephoto3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 400, 240, 250));

        jLabel37.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel37.setText("NAME");
        Epannel1.add(jLabel37, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 390, -1, -1));

        jLabel38.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel38.setText("AGE");
        Epannel1.add(jLabel38, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 420, -1, -1));

        jLabel39.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel39.setText("GENDER");
        Epannel1.add(jLabel39, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 450, -1, -1));

        jLabel40.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel40.setText("ID NO");
        Epannel1.add(jLabel40, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 480, -1, -1));

        jLabel41.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel41.setText("PHONE NO");
        Epannel1.add(jLabel41, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 510, -1, -1));

        jLabel42.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel42.setText("ADDRESS");
        Epannel1.add(jLabel42, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 540, -1, -1));

        jLabel43.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel43.setText("E-MAIL ADDRESS");
        Epannel1.add(jLabel43, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 570, -1, -1));

        jLabel180.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel180.setText("EDUCATION");
        Epannel1.add(jLabel180, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 600, -1, -1));

        empeducation2.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empeducation2.setText("EDUCATION");
        Epannel1.add(empeducation2, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 600, -1, -1));

        empemailaddress2.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empemailaddress2.setText("E-MAIL ADDRESS");
        Epannel1.add(empemailaddress2, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 570, -1, -1));

        empaddress2.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empaddress2.setText("ADDRESS");
        Epannel1.add(empaddress2, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 540, -1, -1));

        empphoneno2.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empphoneno2.setText("PHONE NO");
        Epannel1.add(empphoneno2, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 510, -1, -1));

        empidno2.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empidno2.setText("ID NO");
        empidno2.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        Epannel1.add(empidno2, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 480, -1, -1));

        empgender2.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empgender2.setText("GENDER");
        Epannel1.add(empgender2, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 450, -1, -1));

        empage2.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empage2.setText("AGE");
        Epannel1.add(empage2, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 420, -1, -1));

        empname2.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        empname2.setText("NAME");
        Epannel1.add(empname2, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 390, -1, -1));

        empprofilephoto1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        empprofilephoto1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        empprofilephoto1.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
        Epannel1.add(empprofilephoto1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 670, 240, 250));

        jLabel182.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel182.setText("NAME");
        Epannel1.add(jLabel182, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 680, -1, -1));

        jLabel183.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel183.setText("AGE");
        Epannel1.add(jLabel183, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 710, -1, -1));

        jLabel187.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel187.setText("GENDER");
        Epannel1.add(jLabel187, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 740, -1, -1));

        jLabel181.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel181.setText("ID NO");
        Epannel1.add(jLabel181, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 770, -1, -1));

        jLabel188.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel188.setText("PHONE NO");
        Epannel1.add(jLabel188, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 800, -1, -1));

        jLabel184.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel184.setText("ADDRESS");
        Epannel1.add(jLabel184, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 830, -1, -1));

        jLabel186.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel186.setText("E-MAIL ADDRESS");
        Epannel1.add(jLabel186, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 860, -1, -1));

        jLabel185.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel185.setText("EDUCATION");
        Epannel1.add(jLabel185, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 890, -1, -1));

        empeducation3.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empeducation3.setText("EDUCATION");
        Epannel1.add(empeducation3, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 890, -1, -1));

        empemailaddress3.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empemailaddress3.setText("E-MAIL ADDRESS");
        Epannel1.add(empemailaddress3, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 860, -1, -1));

        empaddress3.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empaddress3.setText("ADDRESS");
        Epannel1.add(empaddress3, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 830, -1, -1));

        empphoneno3.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empphoneno3.setText("PHONE NO");
        Epannel1.add(empphoneno3, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 800, -1, -1));

        empidno3.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empidno3.setText("ID NO");
        empidno3.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        Epannel1.add(empidno3, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 770, -1, -1));

        empgender3.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empgender3.setText("GENDER");
        Epannel1.add(empgender3, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 740, -1, -1));

        empage3.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empage3.setText("AGE");
        Epannel1.add(empage3, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 710, -1, -1));

        empname3.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        empname3.setText("NAME");
        Epannel1.add(empname3, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 680, -1, -1));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manaage_Employee_Screen/Manage_emp_Assets/background_images/employees detalis bar2.png"))); // NOI18N
        Epannel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 380, -1, -1));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manaage_Employee_Screen/Manage_emp_Assets/background_images/employees detalis bar2.png"))); // NOI18N
        Epannel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 100, -1, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manaage_Employee_Screen/Manage_emp_Assets/background_images/employees detalis bar2.png"))); // NOI18N
        Epannel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 670, -1, -1));

        jLabel5.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel5.setText("1");
        Epannel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(990, 30, -1, -1));

        jLabel6.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel6.setText("EMPLOYEE");
        Epannel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, -1, -1));

        jButton16.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manaage_Employee_Screen/Manage_emp_Assets/buttons/nextbtn.png"))); // NOI18N
        jButton16.setBorder(null);
        jButton16.setBorderPainted(false);
        jButton16.setContentAreaFilled(false);
        jButton16.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton16ActionPerformed(evt);
            }
        });
        Epannel1.add(jButton16, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 960, -1, -1));

        jPanel2.add(Epannel1, "card2");

        Epannel2.setBackground(new java.awt.Color(255, 255, 255));
        Epannel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        empprofilephoto4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        empprofilephoto4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        empprofilephoto4.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
        Epannel2.add(empprofilephoto4, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 100, 240, 250));

        jLabel189.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel189.setText("NAME");
        Epannel2.add(jLabel189, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 110, -1, -1));

        jLabel190.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel190.setText("AGE");
        Epannel2.add(jLabel190, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 140, -1, -1));

        jLabel191.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel191.setText("GENDER");
        Epannel2.add(jLabel191, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 170, -1, -1));

        jLabel192.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel192.setText("ID NO");
        Epannel2.add(jLabel192, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 200, -1, -1));

        jLabel193.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel193.setText("PHONE NO");
        Epannel2.add(jLabel193, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 230, -1, -1));

        jLabel194.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel194.setText("ADDRESS");
        Epannel2.add(jLabel194, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 260, -1, -1));

        jLabel195.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel195.setText("E-MAIL ADDRESS");
        Epannel2.add(jLabel195, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 290, -1, -1));

        jLabel196.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel196.setText("EDUCATION");
        Epannel2.add(jLabel196, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 320, -1, -1));

        empeducation4.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empeducation4.setText("EDUCATION");
        Epannel2.add(empeducation4, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 320, -1, -1));

        empemailaddress4.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empemailaddress4.setText("E-MAIL ADDRESS");
        Epannel2.add(empemailaddress4, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 290, -1, -1));

        empaddress4.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empaddress4.setText("ADDRESS");
        Epannel2.add(empaddress4, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 260, -1, -1));

        empphoneno4.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empphoneno4.setText("PHONE NO");
        Epannel2.add(empphoneno4, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 230, -1, -1));

        empidno4.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empidno4.setText("ID NO");
        empidno4.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        Epannel2.add(empidno4, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 200, -1, -1));

        empgender4.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empgender4.setText("GENDER");
        Epannel2.add(empgender4, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 170, -1, -1));

        empage4.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empage4.setText("AGE");
        Epannel2.add(empage4, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 140, -1, -1));

        empname4.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        empname4.setText("NAME");
        Epannel2.add(empname4, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 110, -1, -1));

        empprofilephoto5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        empprofilephoto5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        empprofilephoto5.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
        Epannel2.add(empprofilephoto5, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 370, 240, 250));

        jLabel200.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel200.setText("NAME");
        Epannel2.add(jLabel200, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 390, -1, -1));

        jLabel199.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel199.setText("AGE");
        Epannel2.add(jLabel199, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 420, -1, -1));

        jLabel203.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel203.setText("GENDER");
        Epannel2.add(jLabel203, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 450, -1, -1));

        jLabel201.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel201.setText("ID NO");
        Epannel2.add(jLabel201, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 480, -1, -1));

        jLabel197.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel197.setText("PHONE NO");
        Epannel2.add(jLabel197, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 510, -1, -1));

        jLabel198.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel198.setText("ADDRESS");
        Epannel2.add(jLabel198, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 540, -1, -1));

        jLabel202.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel202.setText("E-MAIL ADDRESS");
        Epannel2.add(jLabel202, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 570, -1, -1));

        jLabel204.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel204.setText("EDUCATION");
        Epannel2.add(jLabel204, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 600, -1, -1));

        empname5.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        empname5.setText("NAME");
        Epannel2.add(empname5, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 390, -1, -1));

        empage5.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empage5.setText("AGE");
        Epannel2.add(empage5, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 420, -1, -1));

        empgender5.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empgender5.setText("GENDER");
        Epannel2.add(empgender5, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 450, -1, -1));

        empidno5.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empidno5.setText("ID NO");
        empidno5.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        Epannel2.add(empidno5, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 480, -1, -1));

        empphoneno5.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empphoneno5.setText("PHONE NO");
        Epannel2.add(empphoneno5, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 510, -1, -1));

        empaddress5.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empaddress5.setText("ADDRESS");
        Epannel2.add(empaddress5, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 540, -1, -1));

        empemailaddress5.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empemailaddress5.setText("E-MAIL ADDRESS");
        Epannel2.add(empemailaddress5, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 570, -1, -1));

        empeducation5.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empeducation5.setText("EDUCATION");
        Epannel2.add(empeducation5, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 600, -1, -1));

        empprofilephoto6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        empprofilephoto6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        empprofilephoto6.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
        Epannel2.add(empprofilephoto6, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 670, 240, 250));

        jLabel208.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel208.setText("NAME");
        Epannel2.add(jLabel208, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 680, -1, -1));

        jLabel209.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel209.setText("AGE");
        Epannel2.add(jLabel209, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 710, -1, -1));

        jLabel212.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel212.setText("GENDER");
        Epannel2.add(jLabel212, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 740, -1, -1));

        jLabel210.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel210.setText("ID NO");
        Epannel2.add(jLabel210, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 770, -1, -1));

        jLabel211.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel211.setText("PHONE NO");
        Epannel2.add(jLabel211, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 800, -1, -1));

        jLabel207.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel207.setText("ADDRESS");
        Epannel2.add(jLabel207, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 830, -1, -1));

        jLabel206.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel206.setText("E-MAIL ADDRESS");
        Epannel2.add(jLabel206, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 860, -1, -1));

        jLabel205.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel205.setText("EDUCATION");
        Epannel2.add(jLabel205, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 890, -1, -1));

        empname6.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        empname6.setText("NAME");
        Epannel2.add(empname6, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 680, -1, -1));

        empage6.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empage6.setText("AGE");
        Epannel2.add(empage6, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 710, -1, -1));

        empgender6.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empgender6.setText("GENDER");
        Epannel2.add(empgender6, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 740, -1, -1));

        empidno6.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empidno6.setText("ID NO");
        empidno6.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        Epannel2.add(empidno6, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 770, -1, -1));

        empphoneno6.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empphoneno6.setText("PHONE NO");
        Epannel2.add(empphoneno6, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 800, -1, -1));

        empaddress6.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empaddress6.setText("ADDRESS");
        Epannel2.add(empaddress6, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 830, -1, -1));

        empemailaddress6.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empemailaddress6.setText("E-MAIL ADDRESS");
        Epannel2.add(empemailaddress6, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 860, -1, -1));

        empeducation6.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empeducation6.setText("EDUCATION");
        Epannel2.add(empeducation6, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 890, -1, -1));

        jLabel7.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel7.setText("EMPLOYEE");
        Epannel2.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, -1, -1));

        jLabel8.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel8.setText("2");
        Epannel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(990, 30, -1, -1));

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manaage_Employee_Screen/Manage_emp_Assets/background_images/employees detalis bar2.png"))); // NOI18N
        Epannel2.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 100, -1, -1));

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manaage_Employee_Screen/Manage_emp_Assets/background_images/employees detalis bar2.png"))); // NOI18N
        Epannel2.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 380, -1, -1));

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manaage_Employee_Screen/Manage_emp_Assets/background_images/employees detalis bar2.png"))); // NOI18N
        Epannel2.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 670, -1, -1));

        jButton9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manaage_Employee_Screen/Manage_emp_Assets/buttons/backbtn.png"))); // NOI18N
        jButton9.setBorder(null);
        jButton9.setBorderPainted(false);
        jButton9.setContentAreaFilled(false);
        jButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton9ActionPerformed(evt);
            }
        });
        Epannel2.add(jButton9, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 960, -1, -1));

        jButton4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manaage_Employee_Screen/Manage_emp_Assets/buttons/nextbtn.png"))); // NOI18N
        jButton4.setBorder(null);
        jButton4.setBorderPainted(false);
        jButton4.setContentAreaFilled(false);
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        Epannel2.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 960, -1, -1));

        jPanel2.add(Epannel2, "card3");

        Epannel3.setBackground(new java.awt.Color(255, 255, 255));
        Epannel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        empprofilephoto9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        empprofilephoto9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        empprofilephoto9.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
        Epannel3.add(empprofilephoto9, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 670, 240, 250));

        empgender9.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empgender9.setText("GENDER");
        Epannel3.add(empgender9, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 740, -1, -1));

        jLabel229.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel229.setText("ID NO");
        Epannel3.add(jLabel229, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 770, -1, -1));

        jLabel230.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel230.setText("GENDER");
        Epannel3.add(jLabel230, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 740, -1, -1));

        empemailaddress9.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empemailaddress9.setText("E-MAIL ADDRESS");
        Epannel3.add(empemailaddress9, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 860, -1, -1));

        jLabel231.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel231.setText("EDUCATION");
        Epannel3.add(jLabel231, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 890, -1, -1));

        jLabel232.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel232.setText("NAME");
        Epannel3.add(jLabel232, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 680, -1, -1));

        jLabel233.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel233.setText("PHONE NO");
        Epannel3.add(jLabel233, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 800, -1, -1));

        jLabel234.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel234.setText("AGE");
        Epannel3.add(jLabel234, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 710, -1, -1));

        empage9.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empage9.setText("AGE");
        Epannel3.add(empage9, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 710, -1, -1));

        empidno9.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empidno9.setText("ID NO");
        empidno9.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        Epannel3.add(empidno9, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 770, -1, -1));

        jLabel235.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel235.setText("ADDRESS");
        Epannel3.add(jLabel235, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 830, -1, -1));

        empphoneno9.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empphoneno9.setText("PHONE NO");
        Epannel3.add(empphoneno9, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 800, -1, -1));

        empeducation9.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empeducation9.setText("EDUCATION");
        Epannel3.add(empeducation9, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 890, -1, -1));

        jLabel236.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel236.setText("E-MAIL ADDRESS");
        Epannel3.add(jLabel236, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 860, -1, -1));

        empaddress9.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empaddress9.setText("ADDRESS");
        Epannel3.add(empaddress9, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 830, -1, -1));

        empname9.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        empname9.setText("NAME");
        Epannel3.add(empname9, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 680, -1, -1));

        jLabel221.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel221.setText("ID NO");
        Epannel3.add(jLabel221, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 480, -1, -1));

        empaddress8.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empaddress8.setText("ADDRESS");
        Epannel3.add(empaddress8, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 540, -1, -1));

        empeducation8.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empeducation8.setText("EDUCATION");
        Epannel3.add(empeducation8, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 600, -1, -1));

        jLabel222.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel222.setText("GENDER");
        Epannel3.add(jLabel222, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 450, -1, -1));

        empgender8.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empgender8.setText("GENDER");
        Epannel3.add(empgender8, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 450, -1, -1));

        empphoneno8.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empphoneno8.setText("PHONE NO");
        Epannel3.add(empphoneno8, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 510, -1, -1));

        jLabel223.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel223.setText("PHONE NO");
        Epannel3.add(jLabel223, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 510, -1, -1));

        jLabel224.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel224.setText("E-MAIL ADDRESS");
        Epannel3.add(jLabel224, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 570, -1, -1));

        jLabel225.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel225.setText("ADDRESS");
        Epannel3.add(jLabel225, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 540, -1, -1));

        jLabel226.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel226.setText("EDUCATION");
        Epannel3.add(jLabel226, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 600, -1, -1));

        jLabel227.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel227.setText("NAME");
        Epannel3.add(jLabel227, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 390, -1, -1));

        empage8.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empage8.setText("AGE");
        Epannel3.add(empage8, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 420, -1, -1));

        empemailaddress8.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empemailaddress8.setText("E-MAIL ADDRESS");
        Epannel3.add(empemailaddress8, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 570, -1, -1));

        empidno8.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empidno8.setText("ID NO");
        empidno8.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        Epannel3.add(empidno8, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 480, -1, -1));

        empname8.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        empname8.setText("NAME");
        Epannel3.add(empname8, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 390, -1, -1));

        jLabel228.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel228.setText("AGE");
        Epannel3.add(jLabel228, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 420, -1, -1));

        empprofilephoto8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        empprofilephoto8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        empprofilephoto8.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
        Epannel3.add(empprofilephoto8, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 380, 240, 250));

        jLabel213.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel213.setText("NAME");
        Epannel3.add(jLabel213, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 110, -1, -1));

        jLabel214.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel214.setText("AGE");
        Epannel3.add(jLabel214, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 140, -1, -1));

        jLabel215.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel215.setText("GENDER");
        Epannel3.add(jLabel215, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 170, -1, -1));

        jLabel216.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel216.setText("ID NO");
        Epannel3.add(jLabel216, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 200, -1, -1));

        jLabel217.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel217.setText("PHONE NO");
        Epannel3.add(jLabel217, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 230, -1, -1));

        jLabel218.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel218.setText("ADDRESS");
        Epannel3.add(jLabel218, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 260, -1, -1));

        jLabel219.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel219.setText("E-MAIL ADDRESS");
        Epannel3.add(jLabel219, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 290, -1, -1));

        jLabel220.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel220.setText("EDUCATION");
        Epannel3.add(jLabel220, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 320, -1, -1));

        empname7.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        empname7.setText("NAME");
        Epannel3.add(empname7, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 110, -1, -1));

        empage7.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empage7.setText("AGE");
        Epannel3.add(empage7, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 140, -1, -1));

        empgender7.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empgender7.setText("GENDER");
        Epannel3.add(empgender7, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 170, -1, -1));

        empidno7.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empidno7.setText("ID NO");
        empidno7.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        Epannel3.add(empidno7, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 200, -1, -1));

        empphoneno7.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empphoneno7.setText("PHONE NO");
        Epannel3.add(empphoneno7, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 230, -1, -1));

        empaddress7.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empaddress7.setText("ADDRESS");
        Epannel3.add(empaddress7, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 260, -1, -1));

        empemailaddress7.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empemailaddress7.setText("E-MAIL ADDRESS");
        Epannel3.add(empemailaddress7, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 290, -1, -1));

        empeducation7.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empeducation7.setText("EDUCATION");
        Epannel3.add(empeducation7, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 320, -1, -1));

        empprofilephoto7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        empprofilephoto7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        empprofilephoto7.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
        Epannel3.add(empprofilephoto7, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 100, 240, 250));

        jLabel12.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel12.setText("EMPLOYEE");
        Epannel3.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, -1, -1));

        jLabel13.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel13.setText("3");
        Epannel3.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(990, 30, -1, -1));

        jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manaage_Employee_Screen/Manage_emp_Assets/background_images/employees detalis bar2.png"))); // NOI18N
        Epannel3.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 100, -1, -1));

        jLabel15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manaage_Employee_Screen/Manage_emp_Assets/background_images/employees detalis bar2.png"))); // NOI18N
        Epannel3.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 380, -1, -1));

        jLabel16.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manaage_Employee_Screen/Manage_emp_Assets/background_images/employees detalis bar2.png"))); // NOI18N
        Epannel3.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 670, -1, -1));

        jButton10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manaage_Employee_Screen/Manage_emp_Assets/buttons/backbtn.png"))); // NOI18N
        jButton10.setBorder(null);
        jButton10.setBorderPainted(false);
        jButton10.setContentAreaFilled(false);
        jButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton10ActionPerformed(evt);
            }
        });
        Epannel3.add(jButton10, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 960, -1, -1));

        jButton11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manaage_Employee_Screen/Manage_emp_Assets/buttons/nextbtn.png"))); // NOI18N
        jButton11.setBorder(null);
        jButton11.setBorderPainted(false);
        jButton11.setContentAreaFilled(false);
        jButton11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton11ActionPerformed(evt);
            }
        });
        Epannel3.add(jButton11, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 960, -1, -1));

        jPanel2.add(Epannel3, "card4");

        Epannel4.setBackground(new java.awt.Color(255, 255, 255));
        Epannel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel253.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel253.setText("EDUCATION");
        Epannel4.add(jLabel253, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 890, -1, -1));

        empphoneno12.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empphoneno12.setText("PHONE NO");
        Epannel4.add(empphoneno12, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 800, -1, -1));

        empemailaddress12.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empemailaddress12.setText("E-MAIL ADDRESS");
        Epannel4.add(empemailaddress12, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 860, -1, -1));

        jLabel254.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel254.setText("E-MAIL ADDRESS");
        Epannel4.add(jLabel254, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 860, -1, -1));

        jLabel255.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel255.setText("ADDRESS");
        Epannel4.add(jLabel255, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 830, -1, -1));

        jLabel256.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel256.setText("GENDER");
        Epannel4.add(jLabel256, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 740, -1, -1));

        empname12.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        empname12.setText("NAME");
        Epannel4.add(empname12, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 680, -1, -1));

        jLabel257.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel257.setText("PHONE NO");
        Epannel4.add(jLabel257, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 800, -1, -1));

        jLabel258.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel258.setText("NAME");
        Epannel4.add(jLabel258, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 680, -1, -1));

        empage12.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empage12.setText("AGE");
        Epannel4.add(empage12, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 710, -1, -1));

        jLabel259.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel259.setText("ID NO");
        Epannel4.add(jLabel259, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 770, -1, -1));

        jLabel260.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel260.setText("AGE");
        Epannel4.add(jLabel260, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 710, -1, -1));

        empprofilephoto12.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        empprofilephoto12.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        empprofilephoto12.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
        Epannel4.add(empprofilephoto12, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 670, 240, 250));

        empeducation12.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empeducation12.setText("EDUCATION");
        Epannel4.add(empeducation12, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 890, -1, -1));

        empaddress12.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empaddress12.setText("ADDRESS");
        Epannel4.add(empaddress12, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 830, -1, -1));

        empgender12.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empgender12.setText("GENDER");
        Epannel4.add(empgender12, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 740, -1, -1));

        empidno12.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empidno12.setText("ID NO");
        Epannel4.add(empidno12, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 770, -1, -1));

        empprofilephoto11.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        empprofilephoto11.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        empprofilephoto11.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
        Epannel4.add(empprofilephoto11, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 380, 240, 250));

        empphoneno11.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empphoneno11.setText("PHONE NO");
        Epannel4.add(empphoneno11, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 510, -1, -1));

        empidno11.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empidno11.setText("ID NO");
        Epannel4.add(empidno11, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 480, -1, -1));

        jLabel245.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel245.setText("NAME");
        Epannel4.add(jLabel245, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 390, -1, -1));

        empage11.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empage11.setText("AGE");
        Epannel4.add(empage11, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 420, -1, -1));

        empemailaddress11.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empemailaddress11.setText("E-MAIL ADDRESS");
        Epannel4.add(empemailaddress11, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 570, -1, -1));

        jLabel246.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel246.setText("GENDER");
        Epannel4.add(jLabel246, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 450, -1, -1));

        empname11.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        empname11.setText("NAME");
        Epannel4.add(empname11, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 390, -1, -1));

        jLabel247.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel247.setText("EDUCATION");
        Epannel4.add(jLabel247, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 600, -1, -1));

        jLabel248.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel248.setText("AGE");
        Epannel4.add(jLabel248, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 420, -1, -1));

        empeducation11.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empeducation11.setText("EDUCATION");
        Epannel4.add(empeducation11, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 600, -1, -1));

        jLabel249.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel249.setText("E-MAIL ADDRESS");
        Epannel4.add(jLabel249, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 570, -1, -1));

        empgender11.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empgender11.setText("GENDER");
        Epannel4.add(empgender11, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 450, -1, -1));

        jLabel250.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel250.setText("PHONE NO");
        Epannel4.add(jLabel250, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 510, -1, -1));

        jLabel251.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel251.setText("ID NO");
        Epannel4.add(jLabel251, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 480, -1, -1));

        jLabel252.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel252.setText("ADDRESS");
        Epannel4.add(jLabel252, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 540, -1, -1));

        empaddress11.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empaddress11.setText("ADDRESS");
        Epannel4.add(empaddress11, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 540, -1, -1));

        jLabel237.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel237.setText("GENDER");
        Epannel4.add(jLabel237, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 170, -1, -1));

        empname10.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        empname10.setText("NAME");
        Epannel4.add(empname10, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 110, -1, -1));

        jLabel238.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel238.setText("EDUCATION");
        Epannel4.add(jLabel238, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 320, -1, -1));

        jLabel239.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel239.setText("NAME");
        Epannel4.add(jLabel239, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 110, -1, -1));

        empgender10.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empgender10.setText("GENDER");
        Epannel4.add(empgender10, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 170, -1, -1));

        empemailaddress10.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empemailaddress10.setText("E-MAIL ADDRESS");
        Epannel4.add(empemailaddress10, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 290, -1, -1));

        jLabel240.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel240.setText("PHONE NO");
        Epannel4.add(jLabel240, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 230, -1, -1));

        empphoneno10.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empphoneno10.setText("PHONE NO");
        Epannel4.add(empphoneno10, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 230, -1, -1));

        empeducation10.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empeducation10.setText("EDUCATION");
        Epannel4.add(empeducation10, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 320, -1, -1));

        empage10.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empage10.setText("AGE");
        Epannel4.add(empage10, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 140, -1, -1));

        empidno10.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empidno10.setText("ID NO");
        Epannel4.add(empidno10, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 200, -1, -1));

        jLabel241.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel241.setText("ADDRESS");
        Epannel4.add(jLabel241, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 260, -1, -1));

        jLabel242.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel242.setText("E-MAIL ADDRESS");
        Epannel4.add(jLabel242, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 290, -1, -1));

        empprofilephoto10.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        empprofilephoto10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        empprofilephoto10.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
        Epannel4.add(empprofilephoto10, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 100, 240, 250));

        empaddress10.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empaddress10.setText("ADDRESS");
        Epannel4.add(empaddress10, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 260, -1, -1));

        jLabel243.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel243.setText("AGE");
        Epannel4.add(jLabel243, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 140, -1, -1));

        jLabel244.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel244.setText("ID NO");
        Epannel4.add(jLabel244, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 200, -1, -1));

        jLabel17.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel17.setText("EMPLOYEE");
        Epannel4.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, -1, -1));

        jLabel18.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel18.setText("4");
        Epannel4.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(990, 30, -1, -1));

        jLabel19.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manaage_Employee_Screen/Manage_emp_Assets/background_images/employees detalis bar2.png"))); // NOI18N
        Epannel4.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 100, -1, -1));

        jLabel20.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manaage_Employee_Screen/Manage_emp_Assets/background_images/employees detalis bar2.png"))); // NOI18N
        Epannel4.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 380, -1, -1));

        jLabel21.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manaage_Employee_Screen/Manage_emp_Assets/background_images/employees detalis bar2.png"))); // NOI18N
        Epannel4.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 670, -1, -1));

        jButton12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manaage_Employee_Screen/Manage_emp_Assets/buttons/backbtn.png"))); // NOI18N
        jButton12.setBorder(null);
        jButton12.setBorderPainted(false);
        jButton12.setContentAreaFilled(false);
        jButton12.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton12ActionPerformed(evt);
            }
        });
        Epannel4.add(jButton12, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 960, -1, -1));

        jButton13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manaage_Employee_Screen/Manage_emp_Assets/buttons/nextbtn.png"))); // NOI18N
        jButton13.setBorder(null);
        jButton13.setBorderPainted(false);
        jButton13.setContentAreaFilled(false);
        jButton13.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton13ActionPerformed(evt);
            }
        });
        Epannel4.add(jButton13, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 960, -1, -1));

        jPanel2.add(Epannel4, "card5");

        Epannel5.setBackground(new java.awt.Color(255, 255, 255));
        Epannel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        empeducation15.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empeducation15.setText("EDUCATION");
        Epannel5.add(empeducation15, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 890, -1, -1));

        jLabel277.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel277.setText("ID NO");
        Epannel5.add(jLabel277, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 770, -1, -1));

        empidno15.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empidno15.setText("ID NO");
        Epannel5.add(empidno15, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 770, -1, -1));

        jLabel278.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel278.setText("EDUCATION");
        Epannel5.add(jLabel278, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 890, -1, -1));

        empage15.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empage15.setText("AGE");
        Epannel5.add(empage15, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 710, -1, -1));

        jLabel279.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel279.setText("PHONE NO");
        Epannel5.add(jLabel279, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 800, -1, -1));

        empaddress15.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empaddress15.setText("ADDRESS");
        Epannel5.add(empaddress15, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 830, -1, -1));

        empphoneno15.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empphoneno15.setText("PHONE NO");
        Epannel5.add(empphoneno15, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 800, -1, -1));

        empemailaddress15.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empemailaddress15.setText("E-MAIL ADDRESS");
        Epannel5.add(empemailaddress15, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 860, -1, -1));

        empprofilephoto15.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        empprofilephoto15.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        empprofilephoto15.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
        Epannel5.add(empprofilephoto15, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 670, 240, 250));

        jLabel280.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel280.setText("E-MAIL ADDRESS");
        Epannel5.add(jLabel280, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 860, -1, -1));

        jLabel281.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel281.setText("ADDRESS");
        Epannel5.add(jLabel281, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 830, -1, -1));

        jLabel282.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel282.setText("GENDER");
        Epannel5.add(jLabel282, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 740, -1, -1));

        empname15.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        empname15.setText("NAME");
        Epannel5.add(empname15, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 680, -1, -1));

        empgender15.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empgender15.setText("GENDER");
        Epannel5.add(empgender15, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 740, -1, -1));

        jLabel283.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel283.setText("NAME");
        Epannel5.add(jLabel283, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 680, -1, -1));

        jLabel284.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel284.setText("AGE");
        Epannel5.add(jLabel284, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 710, -1, -1));

        jLabel269.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel269.setText("NAME");
        Epannel5.add(jLabel269, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 390, -1, -1));

        jLabel270.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel270.setText("EDUCATION");
        Epannel5.add(jLabel270, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 600, -1, -1));

        empprofilephoto14.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        empprofilephoto14.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        empprofilephoto14.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
        Epannel5.add(empprofilephoto14, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 380, 240, 250));

        jLabel271.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel271.setText("ID NO");
        Epannel5.add(jLabel271, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 480, -1, -1));

        empname14.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        empname14.setText("NAME");
        Epannel5.add(empname14, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 390, -1, -1));

        empphoneno14.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empphoneno14.setText("PHONE NO");
        Epannel5.add(empphoneno14, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 510, -1, -1));

        empage14.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empage14.setText("AGE");
        Epannel5.add(empage14, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 420, -1, -1));

        jLabel272.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel272.setText("PHONE NO");
        Epannel5.add(jLabel272, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 510, -1, -1));

        empaddress14.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empaddress14.setText("ADDRESS");
        Epannel5.add(empaddress14, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 540, -1, -1));

        jLabel273.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel273.setText("E-MAIL ADDRESS");
        Epannel5.add(jLabel273, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 570, -1, -1));

        jLabel274.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel274.setText("ADDRESS");
        Epannel5.add(jLabel274, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 540, -1, -1));

        jLabel275.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel275.setText("GENDER");
        Epannel5.add(jLabel275, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 450, -1, -1));

        empeducation14.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empeducation14.setText("EDUCATION");
        Epannel5.add(empeducation14, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 600, -1, -1));

        jLabel276.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel276.setText("AGE");
        Epannel5.add(jLabel276, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 420, -1, -1));

        empemailaddress14.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empemailaddress14.setText("E-MAIL ADDRESS");
        Epannel5.add(empemailaddress14, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 570, -1, -1));

        empidno14.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empidno14.setText("ID NO");
        Epannel5.add(empidno14, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 480, -1, -1));

        empgender14.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empgender14.setText("GENDER");
        Epannel5.add(empgender14, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 450, -1, -1));

        empprofilephoto13.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        empprofilephoto13.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        empprofilephoto13.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
        Epannel5.add(empprofilephoto13, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 100, 240, 250));

        jLabel261.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel261.setText("NAME");
        Epannel5.add(jLabel261, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 110, -1, -1));

        jLabel262.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel262.setText("AGE");
        Epannel5.add(jLabel262, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 140, -1, -1));

        jLabel263.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel263.setText("GENDER");
        Epannel5.add(jLabel263, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 170, -1, -1));

        jLabel264.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel264.setText("ID NO");
        Epannel5.add(jLabel264, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 200, -1, -1));

        jLabel265.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel265.setText("PHONE NO");
        Epannel5.add(jLabel265, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 230, -1, -1));

        jLabel266.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel266.setText("ADDRESS");
        Epannel5.add(jLabel266, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 260, -1, -1));

        jLabel267.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel267.setText("E-MAIL ADDRESS");
        Epannel5.add(jLabel267, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 290, -1, -1));

        jLabel268.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel268.setText("EDUCATION");
        Epannel5.add(jLabel268, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 320, -1, -1));

        empname13.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        empname13.setText("NAME");
        Epannel5.add(empname13, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 110, -1, -1));

        empage13.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empage13.setText("AGE");
        Epannel5.add(empage13, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 140, -1, -1));

        empgender13.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empgender13.setText("GENDER");
        Epannel5.add(empgender13, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 170, -1, -1));

        empidno13.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empidno13.setText("ID NO");
        Epannel5.add(empidno13, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 200, -1, -1));

        empphoneno13.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empphoneno13.setText("PHONE NO");
        Epannel5.add(empphoneno13, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 230, -1, -1));

        empaddress13.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empaddress13.setText("ADDRESS");
        Epannel5.add(empaddress13, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 260, -1, -1));

        empemailaddress13.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empemailaddress13.setText("E-MAIL ADDRESS");
        Epannel5.add(empemailaddress13, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 290, -1, -1));

        empeducation13.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        empeducation13.setText("EDUCATION");
        Epannel5.add(empeducation13, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 320, -1, -1));

        jLabel22.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel22.setText("EMPLOYEE");
        Epannel5.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, -1, -1));

        jLabel23.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        jLabel23.setText("5");
        Epannel5.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(990, 30, -1, -1));

        jLabel24.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manaage_Employee_Screen/Manage_emp_Assets/background_images/employees detalis bar2.png"))); // NOI18N
        Epannel5.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 100, -1, -1));

        jLabel25.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manaage_Employee_Screen/Manage_emp_Assets/background_images/employees detalis bar2.png"))); // NOI18N
        Epannel5.add(jLabel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 380, -1, -1));

        jLabel26.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manaage_Employee_Screen/Manage_emp_Assets/background_images/employees detalis bar2.png"))); // NOI18N
        Epannel5.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 670, -1, -1));

        jButton15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manaage_Employee_Screen/Manage_emp_Assets/buttons/backbtn.png"))); // NOI18N
        jButton15.setBorder(null);
        jButton15.setBorderPainted(false);
        jButton15.setContentAreaFilled(false);
        jButton15.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton15ActionPerformed(evt);
            }
        });
        Epannel5.add(jButton15, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 960, -1, -1));

        jPanel2.add(Epannel5, "card6");

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 0, 1100, 1030));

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
        jPanel1.add(refreshbtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 840, -1, -1));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manaage_Employee_Screen/Manage_emp_Assets/background_images/All_background.png"))); // NOI18N
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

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
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
  Dashbaord dash = new Dashbaord ();
       dash.setVisible(true);
       this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
       Employee_reg ereg = new Employee_reg();
       ereg.setVisible(true);
       this.dispose();
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
Employee_update emup = new Employee_update(); 
emup.setVisible(true);
this.dispose();// TODO add your handling code here:
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
Employee_delete emdel = new  Employee_delete();
emdel.setVisible(true);
this.dispose();// TODO add your handling code here:
    }//GEN-LAST:event_jButton7ActionPerformed

    private void closebtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_closebtnActionPerformed
int response = JOptionPane.showConfirmDialog(null, "Are You Sure To Close The Application?", "Confirm",
            JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (response == JOptionPane.YES_OPTION) {

            System.exit(0);

        }else if (response == JOptionPane.NO_OPTION) {

        }else{} 
             

        // TODO add your handling code here:
    }//GEN-LAST:event_closebtnActionPerformed

    private void jButton16ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton16ActionPerformed
Epannel1.setVisible(false);
Epannel2.setVisible(true);    
Epannel3.setVisible(false);    
Epannel4.setVisible(false);    
Epannel5.setVisible(false);    
// TODO add your handling code here:
    }//GEN-LAST:event_jButton16ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
Epannel1.setVisible(false);
Epannel2.setVisible(false);    
Epannel3.setVisible(true);    
Epannel4.setVisible(false);    
Epannel5.setVisible(false);         // TODO add your handling code here:
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton11ActionPerformed
Epannel1.setVisible(false);
Epannel2.setVisible(false);    
Epannel3.setVisible(false);    
Epannel4.setVisible(true);    
Epannel5.setVisible(false);         // TODO add your handling code here:
    }//GEN-LAST:event_jButton11ActionPerformed

    private void jButton13ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton13ActionPerformed
Epannel1.setVisible(false);
Epannel2.setVisible(false);    
Epannel3.setVisible(false);    
Epannel4.setVisible(false);    
Epannel5.setVisible(true);         // TODO add your handling code here:
    }//GEN-LAST:event_jButton13ActionPerformed

    private void jButton15ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton15ActionPerformed
       Epannel1.setVisible(false);
Epannel2.setVisible(false);    
Epannel3.setVisible(false);    
Epannel4.setVisible(true);    
Epannel5.setVisible(false);  // TODO add your handling code here:
    }//GEN-LAST:event_jButton15ActionPerformed

    private void jButton12ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton12ActionPerformed
   Epannel1.setVisible(false);
Epannel2.setVisible(false);    
Epannel3.setVisible(true);    
Epannel4.setVisible(false);    
Epannel5.setVisible(false);      // TODO add your handling code here:
    }//GEN-LAST:event_jButton12ActionPerformed

    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton10ActionPerformed
    Epannel1.setVisible(false);
Epannel2.setVisible(true);    
Epannel3.setVisible(false);    
Epannel4.setVisible(false);    
Epannel5.setVisible(false);    // TODO add your handling code here:
    }//GEN-LAST:event_jButton10ActionPerformed

    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton9ActionPerformed
      Epannel1.setVisible(true);
Epannel2.setVisible(false);    
Epannel3.setVisible(false);    
Epannel4.setVisible(false);    
Epannel5.setVisible(false);  // TODO add your handling code here:
    }//GEN-LAST:event_jButton9ActionPerformed

    private void refreshbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_refreshbtnActionPerformed
int response = JOptionPane.showConfirmDialog(null, "Are You Sure To Refresh The Application?", "Confirm",
            JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (response == JOptionPane.YES_OPTION) {

            dbresetsEmployees();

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
            java.util.logging.Logger.getLogger(Manage_emp.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Manage_emp.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Manage_emp.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Manage_emp.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Manage_emp().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Epannel1;
    private javax.swing.JPanel Epannel2;
    private javax.swing.JPanel Epannel3;
    private javax.swing.JPanel Epannel4;
    private javax.swing.JPanel Epannel5;
    private javax.swing.JButton closebtn;
    public javax.swing.JLabel empaddress1;
    public javax.swing.JLabel empaddress10;
    public javax.swing.JLabel empaddress11;
    public javax.swing.JLabel empaddress12;
    public javax.swing.JLabel empaddress13;
    public javax.swing.JLabel empaddress14;
    public javax.swing.JLabel empaddress15;
    public javax.swing.JLabel empaddress2;
    public javax.swing.JLabel empaddress3;
    public javax.swing.JLabel empaddress4;
    public javax.swing.JLabel empaddress5;
    public javax.swing.JLabel empaddress6;
    public javax.swing.JLabel empaddress7;
    public javax.swing.JLabel empaddress8;
    public javax.swing.JLabel empaddress9;
    public javax.swing.JLabel empage1;
    public javax.swing.JLabel empage10;
    public javax.swing.JLabel empage11;
    public javax.swing.JLabel empage12;
    public javax.swing.JLabel empage13;
    public javax.swing.JLabel empage14;
    public javax.swing.JLabel empage15;
    public javax.swing.JLabel empage2;
    public javax.swing.JLabel empage3;
    public javax.swing.JLabel empage4;
    public javax.swing.JLabel empage5;
    public javax.swing.JLabel empage6;
    public javax.swing.JLabel empage7;
    public javax.swing.JLabel empage8;
    public javax.swing.JLabel empage9;
    public javax.swing.JLabel empeducation1;
    public javax.swing.JLabel empeducation10;
    public javax.swing.JLabel empeducation11;
    public javax.swing.JLabel empeducation12;
    public javax.swing.JLabel empeducation13;
    public javax.swing.JLabel empeducation14;
    public javax.swing.JLabel empeducation15;
    public javax.swing.JLabel empeducation2;
    public javax.swing.JLabel empeducation3;
    public javax.swing.JLabel empeducation4;
    public javax.swing.JLabel empeducation5;
    public javax.swing.JLabel empeducation6;
    public javax.swing.JLabel empeducation7;
    public javax.swing.JLabel empeducation8;
    public javax.swing.JLabel empeducation9;
    public javax.swing.JLabel empemailaddress1;
    public javax.swing.JLabel empemailaddress10;
    public javax.swing.JLabel empemailaddress11;
    public javax.swing.JLabel empemailaddress12;
    public javax.swing.JLabel empemailaddress13;
    public javax.swing.JLabel empemailaddress14;
    public javax.swing.JLabel empemailaddress15;
    public javax.swing.JLabel empemailaddress2;
    public javax.swing.JLabel empemailaddress3;
    public javax.swing.JLabel empemailaddress4;
    public javax.swing.JLabel empemailaddress5;
    public javax.swing.JLabel empemailaddress6;
    public javax.swing.JLabel empemailaddress7;
    public javax.swing.JLabel empemailaddress8;
    public javax.swing.JLabel empemailaddress9;
    public javax.swing.JLabel empgender1;
    public javax.swing.JLabel empgender10;
    public javax.swing.JLabel empgender11;
    public javax.swing.JLabel empgender12;
    public javax.swing.JLabel empgender13;
    public javax.swing.JLabel empgender14;
    public javax.swing.JLabel empgender15;
    public javax.swing.JLabel empgender2;
    public javax.swing.JLabel empgender3;
    public javax.swing.JLabel empgender4;
    public javax.swing.JLabel empgender5;
    public javax.swing.JLabel empgender6;
    public javax.swing.JLabel empgender7;
    public javax.swing.JLabel empgender8;
    public javax.swing.JLabel empgender9;
    public javax.swing.JLabel empidno1;
    public javax.swing.JLabel empidno10;
    public javax.swing.JLabel empidno11;
    public javax.swing.JLabel empidno12;
    public javax.swing.JLabel empidno13;
    public javax.swing.JLabel empidno14;
    public javax.swing.JLabel empidno15;
    public javax.swing.JLabel empidno2;
    public javax.swing.JLabel empidno3;
    public javax.swing.JLabel empidno4;
    public javax.swing.JLabel empidno5;
    public javax.swing.JLabel empidno6;
    public javax.swing.JLabel empidno7;
    public javax.swing.JLabel empidno8;
    public javax.swing.JLabel empidno9;
    public javax.swing.JLabel empname1;
    public javax.swing.JLabel empname10;
    public javax.swing.JLabel empname11;
    public javax.swing.JLabel empname12;
    public javax.swing.JLabel empname13;
    public javax.swing.JLabel empname14;
    public javax.swing.JLabel empname15;
    public javax.swing.JLabel empname2;
    public javax.swing.JLabel empname3;
    public javax.swing.JLabel empname4;
    public javax.swing.JLabel empname5;
    public javax.swing.JLabel empname6;
    public javax.swing.JLabel empname7;
    public javax.swing.JLabel empname8;
    public javax.swing.JLabel empname9;
    public javax.swing.JLabel empphoneno1;
    public javax.swing.JLabel empphoneno10;
    public javax.swing.JLabel empphoneno11;
    public javax.swing.JLabel empphoneno12;
    public javax.swing.JLabel empphoneno13;
    public javax.swing.JLabel empphoneno14;
    public javax.swing.JLabel empphoneno15;
    public javax.swing.JLabel empphoneno2;
    public javax.swing.JLabel empphoneno3;
    public javax.swing.JLabel empphoneno4;
    public javax.swing.JLabel empphoneno5;
    public javax.swing.JLabel empphoneno6;
    public javax.swing.JLabel empphoneno7;
    public javax.swing.JLabel empphoneno8;
    public javax.swing.JLabel empphoneno9;
    public javax.swing.JLabel empprofilephoto1;
    public javax.swing.JLabel empprofilephoto10;
    public javax.swing.JLabel empprofilephoto11;
    public javax.swing.JLabel empprofilephoto12;
    public javax.swing.JLabel empprofilephoto13;
    public javax.swing.JLabel empprofilephoto14;
    public javax.swing.JLabel empprofilephoto15;
    public javax.swing.JLabel empprofilephoto2;
    public javax.swing.JLabel empprofilephoto3;
    public javax.swing.JLabel empprofilephoto4;
    public javax.swing.JLabel empprofilephoto5;
    public javax.swing.JLabel empprofilephoto6;
    public javax.swing.JLabel empprofilephoto7;
    public javax.swing.JLabel empprofilephoto8;
    public javax.swing.JLabel empprofilephoto9;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton12;
    private javax.swing.JButton jButton13;
    private javax.swing.JButton jButton15;
    private javax.swing.JButton jButton16;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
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
    private javax.swing.JLabel jLabel179;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel180;
    private javax.swing.JLabel jLabel181;
    private javax.swing.JLabel jLabel182;
    private javax.swing.JLabel jLabel183;
    private javax.swing.JLabel jLabel184;
    private javax.swing.JLabel jLabel185;
    private javax.swing.JLabel jLabel186;
    private javax.swing.JLabel jLabel187;
    private javax.swing.JLabel jLabel188;
    private javax.swing.JLabel jLabel189;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel190;
    private javax.swing.JLabel jLabel191;
    private javax.swing.JLabel jLabel192;
    private javax.swing.JLabel jLabel193;
    private javax.swing.JLabel jLabel194;
    private javax.swing.JLabel jLabel195;
    private javax.swing.JLabel jLabel196;
    private javax.swing.JLabel jLabel197;
    private javax.swing.JLabel jLabel198;
    private javax.swing.JLabel jLabel199;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel200;
    private javax.swing.JLabel jLabel201;
    private javax.swing.JLabel jLabel202;
    private javax.swing.JLabel jLabel203;
    private javax.swing.JLabel jLabel204;
    private javax.swing.JLabel jLabel205;
    private javax.swing.JLabel jLabel206;
    private javax.swing.JLabel jLabel207;
    private javax.swing.JLabel jLabel208;
    private javax.swing.JLabel jLabel209;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel210;
    private javax.swing.JLabel jLabel211;
    private javax.swing.JLabel jLabel212;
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
    private javax.swing.JLabel jLabel228;
    private javax.swing.JLabel jLabel229;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel230;
    private javax.swing.JLabel jLabel231;
    private javax.swing.JLabel jLabel232;
    private javax.swing.JLabel jLabel233;
    private javax.swing.JLabel jLabel234;
    private javax.swing.JLabel jLabel235;
    private javax.swing.JLabel jLabel236;
    private javax.swing.JLabel jLabel237;
    private javax.swing.JLabel jLabel238;
    private javax.swing.JLabel jLabel239;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel240;
    private javax.swing.JLabel jLabel241;
    private javax.swing.JLabel jLabel242;
    private javax.swing.JLabel jLabel243;
    private javax.swing.JLabel jLabel244;
    private javax.swing.JLabel jLabel245;
    private javax.swing.JLabel jLabel246;
    private javax.swing.JLabel jLabel247;
    private javax.swing.JLabel jLabel248;
    private javax.swing.JLabel jLabel249;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel250;
    private javax.swing.JLabel jLabel251;
    private javax.swing.JLabel jLabel252;
    private javax.swing.JLabel jLabel253;
    private javax.swing.JLabel jLabel254;
    private javax.swing.JLabel jLabel255;
    private javax.swing.JLabel jLabel256;
    private javax.swing.JLabel jLabel257;
    private javax.swing.JLabel jLabel258;
    private javax.swing.JLabel jLabel259;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel260;
    private javax.swing.JLabel jLabel261;
    private javax.swing.JLabel jLabel262;
    private javax.swing.JLabel jLabel263;
    private javax.swing.JLabel jLabel264;
    private javax.swing.JLabel jLabel265;
    private javax.swing.JLabel jLabel266;
    private javax.swing.JLabel jLabel267;
    private javax.swing.JLabel jLabel268;
    private javax.swing.JLabel jLabel269;
    private javax.swing.JLabel jLabel270;
    private javax.swing.JLabel jLabel271;
    private javax.swing.JLabel jLabel272;
    private javax.swing.JLabel jLabel273;
    private javax.swing.JLabel jLabel274;
    private javax.swing.JLabel jLabel275;
    private javax.swing.JLabel jLabel276;
    private javax.swing.JLabel jLabel277;
    private javax.swing.JLabel jLabel278;
    private javax.swing.JLabel jLabel279;
    private javax.swing.JLabel jLabel280;
    private javax.swing.JLabel jLabel281;
    private javax.swing.JLabel jLabel282;
    private javax.swing.JLabel jLabel283;
    private javax.swing.JLabel jLabel284;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JButton refreshbtn;
    // End of variables declaration//GEN-END:variables
}
