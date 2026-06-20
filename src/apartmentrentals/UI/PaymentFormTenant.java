/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package apartmentrentals.UI;
import connections.db_connections;
import java.sql.*;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.JOptionPane;

public class PaymentFormTenant extends javax.swing.JFrame {
Connection conn;
PreparedStatement pst;
ResultSet rst;
PreparedStatement ps;
   
    public PaymentFormTenant() {
        initComponents();
        db_connections dbconn = new db_connections();
        conn = dbconn.getConnection();
        fetch();
              
    }
     String bahay;
    String upa;
    String idd;
    String apateu;

      LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("MMMM dd, yyyy");
        String formattedDateTime = now.format(dateTimeFormatter);
    
   
    
    public PaymentFormTenant(String apt, String rt, String id, String apid) {
        initComponents();
        db_connections dbconn = new db_connections();
        conn = dbconn.getConnection();
        this.bahay = apt;
        this.upa = rt;
        this.idd = id;
        this.apateu = apid;
        
        txtapt.setText(bahay);
        txtrent.setText(upa);
        txtdate.setText(formattedDateTime);
        txt.setText(idd);
         fetch();
    }
        
    private void fetch(){
        String id = txt.getText();
        try{
            pst = conn.prepareStatement("SELECT * FROM tenants WHERE tid = ?");
            pst.setString(1, id);
            rst = pst.executeQuery();
            while(rst.next()){
                txtname.setText(rst.getString("name"));
                txtnum.setText(rst.getString("contact_no"));
                
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
    
       public void print()
    {
        String tid = txt.getText();
        String tname = txtname.getText();
        String tnum = txtnum.getText();
        String tapt = txtapt.getText();
        String trent = txtrent.getText();
        String tpay = txtpay.getText();
        String tdate = txtdate.getText();
        new print1(tname, tnum, tapt, trent, tpay, tdate).setVisible(true);      
        
    }
       
       private void trylang(){
            LocalDate currentDate = LocalDate.now();
            LocalDate futureDate = currentDate.plusDays(30);
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            String dateRange = currentDate.format(formatter) + " to " + futureDate.format(formatter);
          String tid = txt.getText();
        String tname = txtname.getText();
        //String tnum = txtnum.getText();
        //String tapt = txtapt.getText();
        String trent = txtrent.getText();
        //String ufee = txtfee.getText();
        String tpay = txtpay.getText();
        String tdate = txtdate.getText();
           try {
        pst = conn.prepareStatement("INSERT INTO payment(tenant_id, name, rent, balance, amount_paid, payment_date, date_covered) VALUES(?,?,?,?,?,?,?)");
        pst.setString(1, tid);
        pst.setString(2, tname);
        pst.setString(3, trent);
        pst.setString(4, trent);
        pst.setString(5, tpay);
        pst.setString(6, tdate);
        pst.setString(7, dateRange);
        pst.executeUpdate();
        occupy();
        rentalang();
        
        JOptionPane.showMessageDialog(this, "Payment Successful!");
        PaymentInformation p = new PaymentInformation(tid);
        p.setVisible(true);
        this.dispose();
    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Failed to process payment. Please try again.");
    }
       }
       private void occupy(){
           
           String selectquery = "SELECT capacity FROM apartments where id = ?";
           String sql = "UPDATE apartments SET capacity = ?, status = ? WHERE id = ?";

            try{
     pst = conn.prepareStatement(selectquery);
    pst.setString(1, apateu); 
    rst = pst.executeQuery();
    if(rst.next()){
        int maxcap = rst.getInt("capacity");
        if(maxcap > 0){
            maxcap--;
            
            String newstat = (maxcap==0)?"Occupied":"Available";
            
            ps = conn.prepareStatement(sql);
            ps.setInt(1, maxcap);
            ps.setString(2, newstat);
            ps.setString(3, apateu);
            
            int rowsupdated = ps.executeUpdate();
            if(rowsupdated > 0){
                System.out.println("Apartment saved!");
            }
            ps.close();
        }
    }  
  
    pst.close();
} catch (SQLException e) {
    e.printStackTrace();
    JOptionPane.showMessageDialog(null, "Error updating apartments: " + e.getMessage());
}
       }

              private void rentalang(){
        String tid = txt.getText();
        String tname = txtname.getText();
        String tnum = txtnum.getText();
        String tapt = txtapt.getText();
        String trent = txtrent.getText();
        String tpay = txtpay.getText();
        String tdate = txtdate.getText();
           try {
        pst = conn.prepareStatement("INSERT INTO `occupied_apartments`(`t_id`, `apartment`, `rent`, `name`, `contact`, `move_in`) VALUES(?,?,?,?,?,?)");
        pst.setString(1, tid);
        pst.setString(2, tapt);
        pst.setString(3, trent);
        pst.setString(4, tname);
        pst.setString(5, tnum);
        pst.setString(6, tdate);
        pst.executeUpdate();
    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Failed to process payment. Please try again.");
    }
       }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jLabel12 = new javax.swing.JLabel();
        txtnum = new javax.swing.JTextField();
        txtapt = new javax.swing.JTextField();
        txtrent = new javax.swing.JTextField();
        txtdate = new javax.swing.JTextField();
        txtname = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        txtpay = new javax.swing.JTextField();
        jButton2 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        txt = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("ARFBS");
        getContentPane().add(jLabel3);
        jLabel3.setBounds(20, 0, 190, 80);

        jLabel4.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Apartment Rental and Facilities Billing System");
        getContentPane().add(jLabel4);
        jLabel4.setBounds(180, 26, 250, 30);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("PAYMENT FORM");
        getContentPane().add(jLabel2);
        jLabel2.setBounds(390, 80, 160, 40);

        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton1.setText("Generate Receipt");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1);
        jButton1.setBounds(220, 440, 180, 30);

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jLabel12.setText("ID");
        getContentPane().add(jLabel12);
        jLabel12.setBounds(420, 140, 20, 16);

        txtnum.setEditable(false);
        txtnum.setBackground(new java.awt.Color(255, 255, 255));
        txtnum.setEnabled(false);
        txtnum.setFocusable(false);
        getContentPane().add(txtnum);
        txtnum.setBounds(350, 220, 240, 30);

        txtapt.setEditable(false);
        txtapt.setFocusable(false);
        txtapt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtaptActionPerformed(evt);
            }
        });
        getContentPane().add(txtapt);
        txtapt.setBounds(350, 260, 240, 30);

        txtrent.setEditable(false);
        txtrent.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtrentActionPerformed(evt);
            }
        });
        getContentPane().add(txtrent);
        txtrent.setBounds(350, 300, 240, 30);

        txtdate.setEditable(false);
        txtdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtdateActionPerformed(evt);
            }
        });
        getContentPane().add(txtdate);
        txtdate.setBounds(350, 380, 240, 30);

        txtname.setEditable(false);
        txtname.setBackground(new java.awt.Color(255, 255, 255));
        txtname.setFocusable(false);
        txtname.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtnameActionPerformed(evt);
            }
        });
        getContentPane().add(txtname);
        txtname.setBounds(350, 180, 240, 30);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Contact:");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(290, 220, 50, 30);

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Occupied Apartment:");
        getContentPane().add(jLabel6);
        jLabel6.setBounds(220, 260, 140, 30);

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Apartment Rent:");
        getContentPane().add(jLabel7);
        jLabel7.setBounds(240, 300, 110, 30);

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Date of Payment:");
        getContentPane().add(jLabel9);
        jLabel9.setBounds(240, 386, 110, 20);

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("Tenant Name:");
        getContentPane().add(jLabel10);
        jLabel10.setBounds(260, 180, 90, 30);

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("Amount of Payment:");
        getContentPane().add(jLabel11);
        jLabel11.setBounds(220, 350, 130, 16);

        txtpay.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtpayActionPerformed(evt);
            }
        });
        getContentPane().add(txtpay);
        txtpay.setBounds(350, 340, 240, 30);

        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton2.setText("Pay");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton2);
        jButton2.setBounds(420, 440, 130, 30);

        jButton4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton4.setText("Back");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton4);
        jButton4.setBounds(570, 440, 130, 30);

        txt.setEditable(false);
        txt.setFocusable(false);
        txt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtActionPerformed(evt);
            }
        });
        getContentPane().add(txt);
        txt.setBounds(440, 130, 50, 30);

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/apartmentrentals/UI/Apartment Design.png"))); // NOI18N
        jLabel5.setText("jLabel1");
        getContentPane().add(jLabel5);
        jLabel5.setBounds(0, 0, 900, 600);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void txtaptActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtaptActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtaptActionPerformed

    private void txtrentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtrentActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtrentActionPerformed

    private void txtdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtdateActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtdateActionPerformed

    private void txtpayActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtpayActionPerformed
 
    }//GEN-LAST:event_txtpayActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        String idexit = txt.getText();
        TenantOverviewDashboard over = new TenantOverviewDashboard();
        over.settext(idexit);
        over.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
print();  
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
trylang();


    }//GEN-LAST:event_jButton2ActionPerformed

    private void txtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtActionPerformed

    private void txtnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtnameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtnameActionPerformed

    public static void main(String args[]) {
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JTextField txt;
    private javax.swing.JTextField txtapt;
    private javax.swing.JTextField txtdate;
    private javax.swing.JTextField txtname;
    private javax.swing.JTextField txtnum;
    private javax.swing.JTextField txtpay;
    private javax.swing.JTextField txtrent;
    // End of variables declaration//GEN-END:variables
}
