
package service;

import dao.CustomerDAO;
import dao.OrderDAO;
import dao.ProductDAO;

public class SalesService {

    private CustomerDAO customerDAO = new CustomerDAO();
    private ProductDAO productDAO = new ProductDAO();
    private OrderDAO orderDAO = new OrderDAO();
    public double calculateBill(double price, int quantity) {

    return price * quantity;

}
public boolean isStockAvailable(int stock, int quantity){

    return stock >= quantity;

}
public int updateStock(int stock,int quantity){

    return stock - quantity;

}
public void printInvoice(String customerName,
                         String productName,
                         int quantity,
                         double price){

    double total = calculateBill(price, quantity);

    System.out.println("\n========== INVOICE ==========");
    System.out.println("Customer : " + customerName);
    System.out.println("Product  : " + productName);
    System.out.println("Quantity : " + quantity);
    System.out.println("Price    : " + price);
    System.out.println("-----------------------------");
    System.out.println("Total    : " + total);
    System.out.println("=============================");
}

}
