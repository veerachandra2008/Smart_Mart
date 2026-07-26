package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import db.DBConnection;
public class ReportDAO {
    public void totalSales() {

    Connection con = DBConnection.getConnection();

    String sql = "SELECT SUM(price * quantity) AS total_sales FROM order_items";

    try {

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Total Sales : ₹" + rs.getDouble("total_sales"));
        }

        rs.close();
        ps.close();
        con.close();

    } catch (SQLException e) {
        e.printStackTrace();
    }
}public void bestSellingProduct() {

    Connection con = DBConnection.getConnection();

    String sql = """
            SELECT product_id,
                   SUM(quantity) AS total_quantity
            FROM order_items
            GROUP BY product_id
            ORDER BY total_quantity DESC
            LIMIT 1
            """;

    try {

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            System.out.println("Best Selling Product ID : "
                    + rs.getInt("product_id"));

            System.out.println("Quantity Sold : "
                    + rs.getInt("total_quantity"));

        }

        rs.close();
        ps.close();
        con.close();

    } catch (SQLException e) {
        e.printStackTrace();
    }

}public void customerPurchaseReport() {

    Connection con = DBConnection.getConnection();

    String sql = """
            SELECT c.customer_name,
                   o.order_id,
                   o.order_date
            FROM customers c
            INNER JOIN orders o
            ON c.customer_id = o.customer_id
            """;

    try {

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            System.out.println(
                    rs.getString("customer_name")
                            + " | Order : "
                            + rs.getInt("order_id")
                            + " | "
                            + rs.getDate("order_date"));

        }

        rs.close();
        ps.close();
        con.close();

    } catch (SQLException e) {
        e.printStackTrace();
    }

}public void customersWithoutOrders() {

    Connection con = DBConnection.getConnection();

    String sql = """
            SELECT c.customer_name
            FROM customers c
            LEFT JOIN orders o
            ON c.customer_id = o.customer_id
            WHERE o.order_id IS NULL
            """;

    try {

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            System.out.println(rs.getString("customer_name"));

        }

        rs.close();
        ps.close();
        con.close();

    } catch (SQLException e) {
        e.printStackTrace();
    }

}public void topCustomers() {

    Connection con = DBConnection.getConnection();

    String sql = """
            SELECT c.customer_name,
                   SUM(oi.price * oi.quantity) AS total_purchase
            FROM customers c
            INNER JOIN orders o
                ON c.customer_id = o.customer_id
            INNER JOIN order_items oi
                ON o.order_id = oi.order_id
            GROUP BY c.customer_name
            ORDER BY total_purchase DESC
            """;

    try {

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            System.out.println(
                    rs.getString("customer_name")
                            + " : ₹"
                            + rs.getDouble("total_purchase"));

        }

        rs.close();
        ps.close();
        con.close();

    } catch (SQLException e) {
        e.printStackTrace();
    }

}
}
