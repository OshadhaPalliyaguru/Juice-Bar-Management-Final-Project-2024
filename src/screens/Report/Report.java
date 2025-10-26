/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package screens.Report;

import com.itextpdf.text.Chunk;
import java.sql.*;
import com.mysql.cj.protocol.Resultset;
import java.awt.Component;
//import com.mysql.cj.xdevapi.Statement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import net.proteanit.sql.DbUtils;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.pdf.draw.VerticalPositionMark;
import java.io.File;

import javax.swing.*;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.table.TableColumn;
import javax.swing.table.TableModel;
import juicebar_system_v2.classes.db.Dbconnection;
import screens.DashBoard.Dashbaord;

/**
 *
 * @author User1
 */
public class Report extends javax.swing.JFrame {

    /**
     * Creates new form Report
     */
    public Report() {
        initComponents();
    }
private String getStringOrPlaceholder(Object value) {
    return (value == null || value.toString().trim().isEmpty()) ? ".........." : value.toString();
}

// Utility method to handle null or empty values for numeric fields
private String getNumericOrDefault(Object value) {
    return (value == null || value.toString().trim().isEmpty()) ? "0" : value.toString();
}
    public void pdf() throws IOException, SQLException {

        String fld = txt1.getText();

        try {

        } catch (Exception e) {
        }

        Document document = new Document();
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save PDF");

        int userSelection = fileChooser.showSaveDialog(null);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToSave = fileChooser.getSelectedFile();

            try {
                String filePath = fileToSave.getAbsolutePath();
                if (!filePath.endsWith(".pdf")) {
                    filePath += ".pdf";
                }

                Connection con = Dbconnection.Dbconnection();
                Statement ste = con.createStatement();

                int r = tble1.getSelectedRow();
                
String orderid = getStringOrPlaceholder(tble1.getValueAt(r, 0));
String item1name = getStringOrPlaceholder(tble1.getValueAt(r, 1));
String item1qty = getNumericOrDefault(tble1.getValueAt(r, 2));
String itemUprice = getNumericOrDefault(tble1.getValueAt(r, 3));
String item1price = getNumericOrDefault(tble1.getValueAt(r, 4));

String item2name = getStringOrPlaceholder(tble1.getValueAt(r, 5));
String item2qty = getNumericOrDefault(tble1.getValueAt(r, 6));
String itemUprice2 = getNumericOrDefault(tble1.getValueAt(r, 7));
String item2price = getNumericOrDefault(tble1.getValueAt(r, 8));

String item3name = getStringOrPlaceholder(tble1.getValueAt(r, 9));
String item3qty = getNumericOrDefault(tble1.getValueAt(r, 10));
String itemUprice3 = getNumericOrDefault(tble1.getValueAt(r, 11));
String item3price = getNumericOrDefault(tble1.getValueAt(r, 12));

String item4name = getStringOrPlaceholder(tble1.getValueAt(r, 13));
String item4qty = getNumericOrDefault(tble1.getValueAt(r, 14));
String itemUprice4 = getNumericOrDefault(tble1.getValueAt(r, 15));
String item4price = getNumericOrDefault(tble1.getValueAt(r, 16));

String item5name = getStringOrPlaceholder(tble1.getValueAt(r, 17));
String item5qty = getNumericOrDefault(tble1.getValueAt(r, 18));
String itemUprice5 = getNumericOrDefault(tble1.getValueAt(r, 19));
String item5price = getNumericOrDefault(tble1.getValueAt(r, 20));

String item6name = getStringOrPlaceholder(tble1.getValueAt(r, 21));
String item6qty = getNumericOrDefault(tble1.getValueAt(r, 22));
String itemUprice6 = getNumericOrDefault(tble1.getValueAt(r, 23));
String item6price = getNumericOrDefault(tble1.getValueAt(r, 24));

String cash = getNumericOrDefault(tble1.getValueAt(r, 25));
String total = getNumericOrDefault(tble1.getValueAt(r, 26));
String date = getStringOrPlaceholder(tble1.getValueAt(r, 27));


                PdfWriter.getInstance(document, new FileOutputStream(filePath));

                document.open();

                String imagePath = getClass().getResource("/assets/images/header001.png").getPath();

                com.itextpdf.text.Image img = com.itextpdf.text.Image.getInstance(imagePath);
                float pageWidth = document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin();
                img.scaleToFit(pageWidth, 150);
                img.setAlignment(com.itextpdf.text.Image.ALIGN_CENTER);

                String imagePath2 = getClass().getResource("/assets/images/footer01.png").getPath(); 

                com.itextpdf.text.Image img2 = com.itextpdf.text.Image.getInstance(imagePath2);
                img2.scaleToFit(pageWidth, 150);
                img2.setAlignment(com.itextpdf.text.Image.ALIGN_CENTER);

                com.itextpdf.text.Font fontLarge = FontFactory.getFont(FontFactory.HELVETICA, 18);
                // Add item details inline
                Paragraph itemRowWithTabs = new Paragraph();
                itemRowWithTabs.add(new Chunk("     " + item1name));
                itemRowWithTabs.add(new Chunk(new VerticalPositionMark(), 150, true)); // Tab stop for unit price
                itemRowWithTabs.add(new Chunk("Rs " + itemUprice));
                itemRowWithTabs.add(new Chunk(new VerticalPositionMark(), 250, true)); // Tab stop for quantity
                itemRowWithTabs.add(new Chunk(item1qty));
                itemRowWithTabs.add(new Chunk(new VerticalPositionMark(), 350, true)); // Tab stop for total
                itemRowWithTabs.add(new Chunk("Rs " + (Integer.parseInt(item1qty) * Double.parseDouble(itemUprice))));

                Paragraph itemRowWithTabs1 = new Paragraph();
                itemRowWithTabs1.add(new Chunk("     " + item2name));
                itemRowWithTabs1.add(new Chunk(new VerticalPositionMark(), 150, true)); // Tab stop for unit price
                itemRowWithTabs1.add(new Chunk("Rs " + itemUprice2));
                itemRowWithTabs1.add(new Chunk(new VerticalPositionMark(), 250, true)); // Tab stop for quantity
                itemRowWithTabs1.add(new Chunk(item2qty));
                itemRowWithTabs1.add(new Chunk(new VerticalPositionMark(), 350, true)); // Tab stop for total
                itemRowWithTabs1.add(new Chunk("Rs " + (Integer.parseInt(item2qty) * Double.parseDouble(itemUprice2))));

                Paragraph itemRowWithTabs2 = new Paragraph();
                itemRowWithTabs2.add(new Chunk("     " + item3name));
                itemRowWithTabs2.add(new Chunk(new VerticalPositionMark(), 150, true)); // Tab stop for unit price
                itemRowWithTabs2.add(new Chunk("Rs " + itemUprice3));
                itemRowWithTabs2.add(new Chunk(new VerticalPositionMark(), 250, true)); // Tab stop for quantity
                itemRowWithTabs2.add(new Chunk(item3qty));
                itemRowWithTabs2.add(new Chunk(new VerticalPositionMark(), 350, true)); // Tab stop for total
                itemRowWithTabs2.add(new Chunk("Rs " + (Integer.parseInt(item3qty) * Double.parseDouble(itemUprice3))));

                Paragraph itemRowWithTabs3 = new Paragraph();
                itemRowWithTabs3.add(new Chunk("     " + item4name));
                itemRowWithTabs3.add(new Chunk(new VerticalPositionMark(), 150, true)); // Tab stop for unit price
                itemRowWithTabs3.add(new Chunk("Rs " + itemUprice4));
                itemRowWithTabs3.add(new Chunk(new VerticalPositionMark(), 250, true)); // Tab stop for quantity
                itemRowWithTabs3.add(new Chunk(item4qty));
                itemRowWithTabs3.add(new Chunk(new VerticalPositionMark(), 350, true)); // Tab stop for total
                itemRowWithTabs3.add(new Chunk("Rs " + (Integer.parseInt(item4qty) * Double.parseDouble(itemUprice4))));
                
                Paragraph itemRowWithTabs04 = new Paragraph();
                itemRowWithTabs04.add(new Chunk("     " + item5name));
                itemRowWithTabs04.add(new Chunk(new VerticalPositionMark(), 150, true)); // Tab stop for unit price
                itemRowWithTabs04.add(new Chunk("Rs " + itemUprice5));
                itemRowWithTabs04.add(new Chunk(new VerticalPositionMark(), 250, true)); // Tab stop for quantity
                itemRowWithTabs04.add(new Chunk(item5qty));
                itemRowWithTabs04.add(new Chunk(new VerticalPositionMark(), 350, true)); // Tab stop for total
                itemRowWithTabs04.add(new Chunk("Rs " + (Integer.parseInt(item5qty) * Double.parseDouble(itemUprice5))));
                
                Paragraph itemRowWithTabs05 = new Paragraph();
                itemRowWithTabs05.add(new Chunk("     " + item6name));
                itemRowWithTabs05.add(new Chunk(new VerticalPositionMark(), 150, true)); // Tab stop for unit price
                itemRowWithTabs05.add(new Chunk("Rs " + itemUprice6));
                itemRowWithTabs05.add(new Chunk(new VerticalPositionMark(), 250, true)); // Tab stop for quantity
                itemRowWithTabs05.add(new Chunk(item6qty));
                itemRowWithTabs05.add(new Chunk(new VerticalPositionMark(), 350, true)); // Tab stop for total
                itemRowWithTabs05.add(new Chunk("Rs " + (Integer.parseInt(item6qty) * Double.parseDouble(itemUprice6))));
                
                Font boldFont = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD);
                Paragraph itemRowWithTabs4 = new Paragraph();
                itemRowWithTabs4.add(new Chunk("     "));
                itemRowWithTabs4.add(new Chunk(new VerticalPositionMark(), 150, true)); // Tab stop for unit price
                itemRowWithTabs4.add(new Chunk("TOTAL "));
                itemRowWithTabs4.add(new Chunk(new VerticalPositionMark(), 250, true)); // Tab stop for quantity

                itemRowWithTabs4.add(new Chunk(new VerticalPositionMark(), 350, true)); // Tab stop for total
                itemRowWithTabs4.add(new Chunk("Rs " + total, boldFont));

                Font italicFont = new Font(Font.FontFamily.HELVETICA, 12, Font.ITALIC);
                Paragraph itemRowWithTabs5 = new Paragraph();
                itemRowWithTabs5.add(new Chunk("     "));
                itemRowWithTabs5.add(new Chunk(new VerticalPositionMark(), 150, true)); // Tab stop for unit price
                itemRowWithTabs5.add(new Chunk("CASH "));
                itemRowWithTabs5.add(new Chunk(new VerticalPositionMark(), 250, true)); // Tab stop for quantity

                itemRowWithTabs5.add(new Chunk(new VerticalPositionMark(), 350, true)); // Tab stop for total
                itemRowWithTabs5.add(new Chunk("Rs " + cash, italicFont));

                document.add(img);
                document.add(new Paragraph("    "));
                document.add(new Paragraph("PAYMENT REPORT", fontLarge));
                document.add(new Paragraph("    "));
                document.add(new Paragraph("                                                                                                 Date & Time:  " + date));
                document.add(new Paragraph("                                                                                                 Order No :  GNTOD_" + orderid));
                document.add(new Paragraph("    "));
                document.add(new Paragraph("    "));
                document.add(new Paragraph("     Item                               Unit Price            Quantity                   Amount ", boldFont));
                document.add(new Paragraph("    "));
                document.add(itemRowWithTabs);
                document.add(new Paragraph("    "));
                document.add(itemRowWithTabs1);
                document.add(new Paragraph("    "));
                document.add(itemRowWithTabs2);
                document.add(new Paragraph("    "));
                document.add(itemRowWithTabs3);
                document.add(new Paragraph("    "));
                document.add(itemRowWithTabs04);
                document.add(new Paragraph("    "));
                document.add(itemRowWithTabs05);
                document.add(new Paragraph("    "));
                document.add(itemRowWithTabs4);
                document.add(new Paragraph("    "));
                document.add(itemRowWithTabs5);
                document.add(new Paragraph("    "));
                document.add(new Paragraph("    "));
                document.add(new Paragraph("    "));
                document.add(new Paragraph("    "));
                document.add(img2);

                document.close();

                JOptionPane.showMessageDialog(null, "PDF Saved Sucessfuly");

            } catch (FileNotFoundException | DocumentException e) {
                e.printStackTrace();
            }

        }

    }

    public void hideEmptyColumns(JTable table) {
        TableModel model = table.getModel();

        // Loop through each column starting from the last to avoid index shifting issues
        for (int col = model.getColumnCount() - 1; col >= 0; col--) {
            boolean isEmpty = true;

            // Check each row in the column
            for (int row = 0; row < model.getRowCount(); row++) {
                Object value = model.getValueAt(row, col);
                if (value != null && !value.toString().trim().isEmpty()) {
                    isEmpty = false;  // Column has some data
                    break;
                }
            }

            // If the entire column is empty, hide it
            if (isEmpty) {
                TableColumn tableColumn = table.getColumnModel().getColumn(col);
                table.removeColumn(tableColumn);  // This hides the column from the JTable view
            }
        }
    }

    public void saveTableAsPDF(JTable table, String filePath) {
        // Create a new document in landscape mode (A4 rotated)
        Document document = new Document(PageSize.A4.rotate());

        try {
            // Create a PdfWriter instance
            PdfWriter.getInstance(document, new FileOutputStream(filePath));

            // Open the document
            document.open();

            // Check if the table has data
            if (table.getRowCount() == 0) {
                JOptionPane.showMessageDialog(null, "Table is empty. Cannot export to PDF.");
                return; // Exit the method if there is no data
            }

            // Create a PDF table with the same number of columns as the JTable
            PdfPTable pdfTable = new PdfPTable(table.getColumnCount());

            // Add table headers
            for (int i = 0; i < table.getColumnCount(); i++) {
                pdfTable.addCell(new PdfPCell(new Phrase(table.getColumnName(i))));
            }

            // Add table rows
            for (int rows = 0; rows < table.getRowCount(); rows++) {
                for (int cols = 0; cols < table.getColumnCount(); cols++) {
                    Object value = table.getValueAt(rows, cols);
                    if (value != null) {
                        pdfTable.addCell(new PdfPCell(new Phrase(value.toString())));
                    } else {
                        pdfTable.addCell(""); // Add an empty cell if value is null
                    }
                }
            }

            // Add the PDF table to the document
            document.add(pdfTable);

        } catch (DocumentException | FileNotFoundException e) {
            e.printStackTrace();
        } finally {
            // Close the document only if it was opened and content was added
            if (document.isOpen()) {
                document.close();
            }
        }
    }

    Statement ste = null;

    public void tble() {
        try {

            Connection con = Dbconnection.Dbconnection();
            Statement ste = con.createStatement();
            String sql = "SELECT `Orderid`, `Name_of_Item`, `item1_qty`, `item1_price`, `item2`, `item2_qty`, `item2_price`, `item3`, `item3_qty`, `item3_price`, `item4`, `item4_qty`, `item4_price`, `item5`, `item5_qty`, `item5_price`, `item6`, `item6_qty`, `item6_price`, `cash`, `total`, `change`, `Date_n_time`  FROM order_info";

            ResultSet rs = ste.executeQuery(sql);
            tble1.setModel(DbUtils.resultSetToTableModel(rs));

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
        txt1 = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tble1 = new javax.swing.JTable();
        jButton3 = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Report/payment Report/payment_report buttons/searchbtn.png"))); // NOI18N
        jButton1.setBorder(null);
        jButton1.setBorderPainted(false);
        jButton1.setContentAreaFilled(false);
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(1250, 390, -1, -1));

        txt1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt1.setBorder(null);
        jPanel1.add(txt1, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 400, 580, 30));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Report/payment Report/payment report images/Text area.png"))); // NOI18N
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 390, -1, -1));

        tble1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tble1);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 550, 1910, 440));

        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Report/payment Report/payment_report buttons/dwnload.png"))); // NOI18N
        jButton3.setBorder(null);
        jButton3.setBorderPainted(false);
        jButton3.setContentAreaFilled(false);
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(1440, 390, -1, -1));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Report/payment Report/payment report images/Search Payments.png"))); // NOI18N
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 290, -1, -1));

        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Manage_Items/Smoothies/Smoothies assets/smoothies buttons/dashbrdbtn.png"))); // NOI18N
        jButton2.setBorder(null);
        jButton2.setBorderPainted(false);
        jButton2.setContentAreaFilled(false);
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 310, -1, -1));

        jButton8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/menu/Menu Buttons/closebutton.png"))); // NOI18N
        jButton8.setBorder(null);
        jButton8.setBorderPainted(false);
        jButton8.setContentAreaFilled(false);
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton8, new org.netbeans.lib.awtextra.AbsoluteConstraints(1820, 0, -1, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/screens/Report/payment Report/payment report images/All_background.png"))); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 1914, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        String fld = txt1.getText();

// Modify the SQL query to retrieve rows where at least one column has data (not NULL or empty)
String sql = "SELECT `Orderid`, `Name_of_Item`, `item1_qty`, `unit_price1`, `item1_price`, "
           + "`item2`, `item2_qty`, `unit_price2`, `item2_price`, "
           + "`item3`, `item3_qty`, `unit_price3`, `item3_price`, "
           + "`item4`, `item4_qty`, `unit_price4`, `item4_price`, "
           + "`item5`, `item5_qty`, `unit_price5`, `item5_price`, "
           + "`item6`, `item6_qty`, `unit_price6`, `item6_price`, "
           + "`cash`, `total`, `Date_n_time` "
           + "FROM `order_info` "
           + "WHERE CAST(`Date_n_time` AS CHAR) LIKE '" + fld + "%' "
           + "AND ("
           + "(`Orderid` IS NOT NULL AND `Orderid` <> '') OR "
           + "(`Name_of_Item` IS NOT NULL AND `Name_of_Item` <> '') OR "
           + "(`item1_qty` IS NOT NULL AND `item1_qty` <> '') OR "
           + "(`unit_price1` IS NOT NULL AND `unit_price1` <> '') OR "
           + "(`item1_price` IS NOT NULL AND `item1_price` <> '') OR "
           + "(`item2` IS NOT NULL AND `item2` <> '') OR "
           + "(`item2_qty` IS NOT NULL AND `item2_qty` <> '') OR "
           + "(`unit_price2` IS NOT NULL AND `unit_price2` <> '') OR "
           + "(`item2_price` IS NOT NULL AND `item2_price` <> '') OR "
           + "(`item3` IS NOT NULL AND `item3` <> '') OR "
           + "(`item3_qty` IS NOT NULL AND `item3_qty` <> '') OR "
           + "(`unit_price3` IS NOT NULL AND `unit_price3` <> '') OR "
           + "(`item3_price` IS NOT NULL AND `item3_price` <> '') OR "
           + "(`item4` IS NOT NULL AND `item4` <> '') OR "
           + "(`item4_qty` IS NOT NULL AND `item4_qty` <> '') OR "
           + "(`unit_price4` IS NOT NULL AND `unit_price4` <> '') OR "
           + "(`item4_price` IS NOT NULL AND `item4_price` <> '') OR "
           + "(`item5` IS NOT NULL AND `item5` <> '') OR "
           + "(`item5_qty` IS NOT NULL AND `item5_qty` <> '') OR "
           + "(`unit_price5` IS NOT NULL AND `unit_price5` <> '') OR "
           + "(`item5_price` IS NOT NULL AND `item5_price` <> '') OR "
           + "(`item6` IS NOT NULL AND `item6` <> '') OR "
           + "(`item6_qty` IS NOT NULL AND `item6_qty` <> '') OR "
           + "(`unit_price6` IS NOT NULL AND `unit_price6` <> '') OR "
           + "(`item6_price` IS NOT NULL AND `item6_price` <> '') OR "
           + "(`unit_price8` IS NOT NULL AND `unit_price8` <> '') OR "
           + "(`item8_price` IS NOT NULL AND `item8_price` <> '') OR "
           + "(`cash` IS NOT NULL AND `cash` <> '') OR "
           + "(`total` IS NOT NULL AND `total` <> '')"
           + ");";


//String sql = "SELECT `Orderid`, `Name_of_Item`, `item1_qty`, `unit_price1`, `item1_price`, "
//           + "`item2`, `item2_qty`, `unit_price2`, `item2_price`, "
//           + "`item3`, `item3_qty`, `unit_price3`, `item3_price`, "
//           + "`item4`, `item4_qty`, `unit_price4`, `item4_price`, "
//           + "`item5`, `item5_qty`, `unit_price5`, `item5_price`, "
//           + "`item6`, `item6_qty`, `unit_price6`, `item6_price`, "
//           + "`item7`, `item7_qty`, `unit_price7`, `item7_price`, "
//           + "`item8`, `item8_qty`, `unit_price8`, `item8_price`, "
//           + "`cash`, `total`, `Date_n_time` "
//           + "FROM `order_info` "
//           + "WHERE CAST(`Date_n_time` AS CHAR) LIKE '" + fld + "%' "
//           + "AND ("
//           + "(`Orderid` IS NOT NULL AND `Orderid` <> '') OR "
//           + "(`Name_of_Item` IS NOT NULL AND `Name_of_Item` <> '') OR "
//           + "(`item1_qty` IS NOT NULL AND `item1_qty` <> '') OR "
//           + "(`unit_price1` IS NOT NULL AND `unit_price1` <> '') OR "
//           + "(`item1_price` IS NOT NULL AND `item1_price` <> '') OR "
//           + "(`item2` IS NOT NULL AND `item2` <> '') OR "
//           + "(`item2_qty` IS NOT NULL AND `item2_qty` <> '') OR "
//           + "(`unit_price2` IS NOT NULL AND `unit_price2` <> '') OR "
//           + "(`item2_price` IS NOT NULL AND `item2_price` <> '') OR "
//           + "(`item3` IS NOT NULL AND `item3` <> '') OR "
//           + "(`item3_qty` IS NOT NULL AND `item3_qty` <> '') OR "
//           + "(`unit_price3` IS NOT NULL AND `unit_price3` <> '') OR "
//           + "(`item3_price` IS NOT NULL AND `item3_price` <> '') OR "
//           + "(`item4` IS NOT NULL AND `item4` <> '') OR "
//           + "(`item4_qty` IS NOT NULL AND `item4_qty` <> '') OR "
//           + "(`unit_price4` IS NOT NULL AND `unit_price4` <> '') OR "
//           + "(`item4_price` IS NOT NULL AND `item4_price` <> '') OR "
//           + "(`item5` IS NOT NULL AND `item5` <> '') OR "
//           + "(`item5_qty` IS NOT NULL AND `item5_qty` <> '') OR "
//           + "(`unit_price5` IS NOT NULL AND `unit_price5` <> '') OR "
//           + "(`item5_price` IS NOT NULL AND `item5_price` <> '') OR "
//           + "(`item6` IS NOT NULL AND `item6` <> '') OR "
//           + "(`item6_qty` IS NOT NULL AND `item6_qty` <> '') OR "
//           + "(`unit_price6` IS NOT NULL AND `unit_price6` <> '') OR "
//           + "(`item6_price` IS NOT NULL AND `item6_price` <> '') OR "
//           + "(`item7` IS NOT NULL AND `item7` <> '') OR "
//           + "(`item7_qty` IS NOT NULL AND `item7_qty` <> '') OR "
//           + "(`unit_price7` IS NOT NULL AND `unit_price7` <> '') OR "
//           + "(`item7_price` IS NOT NULL AND `item7_price` <> '') OR "
//           + "(`item8` IS NOT NULL AND `item8` <> '') OR "
//           + "(`item8_qty` IS NOT NULL AND `item8_qty` <> '') OR "
//           + "(`unit_price8` IS NOT NULL AND `unit_price8` <> '') OR "
//           + "(`item8_price` IS NOT NULL AND `item8_price` <> '') OR "
//           + "(`cash` IS NOT NULL AND `cash` <> '') OR "
//           + "(`total` IS NOT NULL AND `total` <> '')"
//           + ");";


        System.out.println(fld);

        try {
            // Database connection
            Connection con = Dbconnection.Dbconnection();
            Statement ste = con.createStatement();

            // Execute the query
            ResultSet rs = ste.executeQuery(sql);

            // Set the table model with the retrieved data
            tble1.setModel(DbUtils.resultSetToTableModel(rs));

            // Hide columns that are entirely empty
            hideEmptyColumns(tble1);

        } catch (Exception e) {
            e.printStackTrace();
        }        // TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        try {
            pdf();
        } catch (IOException ex) {
            Logger.getLogger(Report.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(Report.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        Dashbaord dash = new Dashbaord();
        dash.setVisible(true);
        this.dispose();         // TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed

        int response = JOptionPane.showConfirmDialog(null, "Are You Sure To Close The Application?", "Confirm",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (response == JOptionPane.YES_OPTION) {

            System.exit(0);

        } else if (response == JOptionPane.NO_OPTION) {

        } else {
        }
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton8ActionPerformed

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
            java.util.logging.Logger.getLogger(Report.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Report.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Report.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Report.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Report().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton8;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tble1;
    private javax.swing.JTextField txt1;
    // End of variables declaration//GEN-END:variables
}
