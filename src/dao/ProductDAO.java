package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import db.DBConnection;
import model.Product;

public class ProductDAO {

    // Add Product
    public void addProduct(Product product) {

        Connection con = DBConnection.getConnection();

        String sql = "INSERT INTO products(product_name, category, price, stock) VALUES (?, ?, ?, ?)";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, product.getProductName());
            ps.setString(2, product.getCategory());
            ps.setDouble(3, product.getPrice());
            ps.setInt(4, product.getStock());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product Added Successfully!");
            } else {
                System.out.println("Product Not Added!");
            }

            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Update Product
    public void updateProduct(Product product) {

        Connection con = DBConnection.getConnection();

        String sql = "UPDATE products SET product_name = ?, category = ?, price = ?, stock = ? WHERE product_id = ?";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, product.getProductName());
            ps.setString(2, product.getCategory());
            ps.setDouble(3, product.getPrice());
            ps.setInt(4, product.getStock());
            ps.setInt(5, product.getProductId());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product Updated Successfully!");
            } else {
                System.out.println("Product Not Found!");
            }

            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Delete Product
    public void deleteProduct(int productId) {

        Connection con = DBConnection.getConnection();

        String sql = "DELETE FROM products WHERE product_id = ?";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, productId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product Deleted Successfully!");
            } else {
                System.out.println("Product Not Found!");
            }

            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Search Product
    public Product searchProduct(int productId) {

        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM products WHERE product_id = ?";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, productId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Product product = new Product(
                        rs.getInt("product_id"),
                        rs.getString("product_name"),
                        rs.getString("category"),
                        rs.getDouble("price"),
                        rs.getInt("stock")
                );

                rs.close();
                ps.close();
                con.close();

                return product;
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // View One Product
    public void viewProduct(int productId) {

        Product product = searchProduct(productId);

        if (product != null) {
            System.out.println(product);
        } else {
            System.out.println("Product Not Found!");
        }
    }

    // View All Products
    public void viewAllProducts() {

        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM products";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Product product = new Product(
                        rs.getInt("product_id"),
                        rs.getString("product_name"),
                        rs.getString("category"),
                        rs.getDouble("price"),
                        rs.getInt("stock")
                );

                System.out.println(product);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}