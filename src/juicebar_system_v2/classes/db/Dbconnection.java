/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package juicebar_system_v2.classes.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author User1
 */
public class Dbconnection {

    public static Connection Dbconnection() {

        String url = "jdbc:mysql://localhost:3306/juicebar_system";
        String password = "";
        String user = "root";

      
        try {
            Connection con = DriverManager.getConnection(url, user, password);
            return con;
        } catch (Exception e) {
            return null;
        }
     
    }
    
}