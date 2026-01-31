import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

public class DataBaseConnection {
    
    /*public static void main(String[] args) {
        // Test the connection
        Connection conn = DataBaseConnection.conn();
        if (conn != null) {
            JOptionPane.showMessageDialog(null, "Connection Successful");
        } else {
            JOptionPane.showMessageDialog(null, "Connection Failed");
        }
    }*/

    public static Connection conn() {
        Connection conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Correct the driver class name
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/librarydb", "root", ""); // Ensure the URL and credentials are correct
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Connection Failed: " + e.getMessage());
        }
        return conn;
    }
}
