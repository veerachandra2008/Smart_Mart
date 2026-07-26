package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import db.DBConnection;
import model.Customer;

public class CustomerDAO {

    // Add Customer
    public void addCustomer(Customer customer) {

        Connection con = DBConnection.getConnection();

        String sql = "INSERT INTO customers(customer_name, phone, email, city) VALUES (?, ?, ?, ?)";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, customer.getCustomerName());
            ps.setString(2, customer.getPhone());
            ps.setString(3, customer.getEmail());
            ps.setString(4, customer.getCity());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Customer Added Successfully!");
            } else {
                System.out.println("Customer Not Added!");
            }

            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Update Customer
    public void updateCustomer(Customer customer) {

        Connection con = DBConnection.getConnection();

        String sql = "UPDATE customers SET customer_name = ?, phone = ?, email = ?, city = ? WHERE customer_id = ?";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, customer.getCustomerName());
            ps.setString(2, customer.getPhone());
            ps.setString(3, customer.getEmail());
            ps.setString(4, customer.getCity());
            ps.setInt(5, customer.getCustomerId());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Customer Updated Successfully!");
            } else {
                System.out.println("Customer Not Found!");
            }

            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Delete Customer
    public void deleteCustomer(int customerId) {

        Connection con = DBConnection.getConnection();

        String sql = "DELETE FROM customers WHERE customer_id = ?";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, customerId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Customer Deleted Successfully!");
            } else {
                System.out.println("Customer Not Found!");
            }

            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Search Customer
    public Customer searchCustomer(int customerId) {

        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM customers WHERE customer_id = ?";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, customerId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Customer customer = new Customer(
                        rs.getInt("customer_id"),
                        rs.getString("customer_name"),
                        rs.getString("phone"),
                        rs.getString("email"),
                        rs.getString("city")
                );

                rs.close();
                ps.close();
                con.close();

                return customer;
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();

        }

        return null;
    }
    public void viewAllCustomers() {

        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM customers";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Customer customer = new Customer(
                        rs.getInt("customer_id"),
                        rs.getString("customer_name"),
                        rs.getString("phone"),
                        rs.getString("email"),
                        rs.getString("city")
                );

                System.out.println(customer);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}