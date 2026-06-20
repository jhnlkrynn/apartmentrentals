/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connections;
import java.awt.HeadlessException;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.sql.*;
import java.sql.DriverManager;
import javax.swing.JOptionPane;


/**
 *
 * @author GERALD RUIZ
 */
public class db_connections {
    private static String url = "jdbc:mysql://localhost:3306/arfbs1";
    private static String username = "root";
    private static String password = "";
    
    private static Connection conn;
    private static db_connections db;
    


public db_connections(){
conn=null;
try{
    try{
    Class.forName("com.mysql.cj.jdbc.Driver");
    }catch(ClassNotFoundException ex){
    Logger.getLogger(db_connections.class .getName()).log(Level.SEVERE, null, ex);
}
    conn= DriverManager.getConnection(url, username, password);
}catch(SQLException e){
JOptionPane.showMessageDialog(null, "Failed:"+ e.getMessage());

}
}


public static db_connections getDBConnection(){
if(db==null){
db = new db_connections();
}
return db;

}
public Connection getConnection(){
    return conn;
}

  public static void updateApartmentStatus(String apartmentID, String status) {
        try {
            String query = "UPDATE apartments SET status = ? WHERE apartment_id = ?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, status);
            stmt.setString(2, apartmentID);
            stmt.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

 public static void insertApartmentHistory(String apartmentID, String tenantID, String tenantName, 
                                              String apartmentName, String rentPrice, String transactionDate) {
        try {
            String query = "INSERT INTO apartment_history (apartment_id, tenant_id, tenant_name, " +
                           "apartment_name, rent_price, transaction_date) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, apartmentID);
            stmt.setString(2, tenantID);
            stmt.setString(3, tenantName);
            stmt.setString(4, apartmentName);
            stmt.setString(5, rentPrice);
            stmt.setString(6, transactionDate);
            stmt.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

public static void main(String[]args){
}

}

 

