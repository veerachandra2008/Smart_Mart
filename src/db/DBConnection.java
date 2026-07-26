package db;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class DBConnection {
  private static final String URL = "jdbc:mysql://localhost:3306/smartmart_db";
    private static final String USER = "root";
    private static final String PASSWORD = "Veera@2008";
    public static Connection getConnection() {
      try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            System.out.println("Database Connection Failed!");
            e.printStackTrace();
            return null;
        }
    }
}
