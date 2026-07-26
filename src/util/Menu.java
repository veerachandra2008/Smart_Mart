package util;

import java.sql.Date;
import java.util.Scanner;

import dao.CustomerDAO;
import dao.ProductDAO;
import dao.OrderDAO;
import dao.ReportDAO;

import model.Customer;
import model.Product;
import model.Order;
import model.OrderItem;


public class Menu {

    Scanner sc = new Scanner(System.in);

    CustomerDAO customerDAO = new CustomerDAO();
    ProductDAO productDAO = new ProductDAO();
    OrderDAO orderDAO = new OrderDAO();
    ReportDAO reportDAO = new ReportDAO();

    public void start() {

        int choice;

        do {

            System.out.println("\n========== SMART MART ==========");
            System.out.println("1. Customer Management");
            System.out.println("2. Product Management");
            System.out.println("3. Order Management");
            System.out.println("4. Reports");
            System.out.println("5. Exit");
            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    customerMenu();
                    break;

                case 2:
                    productMenu();
                    break;

                case 3:
                    orderMenu();
                    break;

                case 4:
                    reportMenu();
                    break;

                case 5:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");

            }

        } while (choice != 5);
    }
    private void customerMenu() {

    int ch;

    do {

        System.out.println("\n------ CUSTOMER MENU ------");
        System.out.println("1. Add Customer");
        System.out.println("2. Update Customer");
        System.out.println("3. Delete Customer");
        System.out.println("4. Search Customer");
        System.out.println("5. View All Customers");
        System.out.println("6. Back");
        System.out.print("Enter Choice : ");

        ch = sc.nextInt();

        switch (ch) {

            case 1:

                sc.nextLine();

                System.out.print("Name : ");
                String name = sc.nextLine();

                System.out.print("Phone : ");
                String phone = sc.nextLine();

                System.out.print("Email : ");
                String email = sc.nextLine();

                System.out.print("City : ");
                String city = sc.nextLine();

                Customer customer =
                        new Customer(0, name, phone, email, city);

                customerDAO.addCustomer(customer);

                break;

            case 2:

                sc.nextLine();

                System.out.print("Customer ID : ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("New Name : ");
                String newName = sc.nextLine();

                System.out.print("New Phone : ");
                String newPhone = sc.nextLine();

                System.out.print("New Email : ");
                String newEmail = sc.nextLine();

                System.out.print("New City : ");
                String newCity = sc.nextLine();

                Customer updateCustomer =
                        new Customer(id, newName, newPhone, newEmail, newCity);

                customerDAO.updateCustomer(updateCustomer);

                break;

            case 3:

                System.out.print("Customer ID : ");
                int deleteId = sc.nextInt();

                customerDAO.deleteCustomer(deleteId);

                break;

            case 4:

                System.out.print("Customer ID : ");
                int searchId = sc.nextInt();

                Customer c = customerDAO.searchCustomer(searchId);

                if (c != null)
                    System.out.println(c);
                else
                    System.out.println("Customer Not Found!");

                break;

            case 5:

                customerDAO.viewAllCustomers();

                break;

            case 6:

                return;

            default:

                System.out.println("Invalid Choice!");

        }

    } while (ch != 6);
}private void productMenu() {

    int ch;

    do {

        System.out.println("\n------ PRODUCT MENU ------");
        System.out.println("1. Add Product");
        System.out.println("2. Update Product");
        System.out.println("3. Delete Product");
        System.out.println("4. Search Product");
        System.out.println("5. View All Products");
        System.out.println("6. Back");
        System.out.print("Enter Choice : ");

        ch = sc.nextInt();

        switch (ch) {

            case 1:

                sc.nextLine();

                System.out.print("Product Name : ");
                String name = sc.nextLine();

                System.out.print("Category : ");
                String category = sc.nextLine();

                System.out.print("Price : ");
                double price = sc.nextDouble();

                System.out.print("Stock : ");
                int stock = sc.nextInt();

                Product product = new Product(
                        0,
                        name,
                        category,
                        price,
                        stock
                );

                productDAO.addProduct(product);

                break;

            case 2:

                System.out.print("Product ID : ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Product Name : ");
                String newName = sc.nextLine();

                System.out.print("Category : ");
                String newCategory = sc.nextLine();

                System.out.print("Price : ");
                double newPrice = sc.nextDouble();

                System.out.print("Stock : ");
                int newStock = sc.nextInt();

                Product updateProduct = new Product(
                        id,
                        newName,
                        newCategory,
                        newPrice,
                        newStock
                );

                productDAO.updateProduct(updateProduct);

                break;

            case 3:

                System.out.print("Product ID : ");
                int deleteId = sc.nextInt();

                productDAO.deleteProduct(deleteId);

                break;

            case 4:

                System.out.print("Product ID : ");
                int searchId = sc.nextInt();

                Product p = productDAO.searchProduct(searchId);

                if (p != null) {
                    System.out.println(p);
                } else {
                    System.out.println("Product Not Found!");
                }

                break;

            case 5:

                productDAO.viewAllProducts();

                break;

            case 6:

                return;

            default:

                System.out.println("Invalid Choice!");

        }

    } while (ch != 6);
}private void orderMenu() {

    int ch;

    do {

        System.out.println("\n------ ORDER MENU ------");
        System.out.println("1. Create Order");
        System.out.println("2. Add Order Item");
        System.out.println("3. Search Order");
        System.out.println("4. Delete Order");
        System.out.println("5. View All Orders");
        System.out.println("6. Back");
        System.out.print("Enter Choice : ");

        ch = sc.nextInt();

        switch (ch) {

            case 1:

                System.out.print("Customer ID : ");
                int customerId = sc.nextInt();

                Date date = new Date(System.currentTimeMillis());

                Order order = new Order(
                        0,
                        customerId,
                        date
                );

                orderDAO.createOrder(order);

                break;

            case 2:

                System.out.print("Item ID : ");
                int itemId = sc.nextInt();

                System.out.print("Order ID : ");
                int orderId = sc.nextInt();

                System.out.print("Product ID : ");
                int productId = sc.nextInt();

                System.out.print("Quantity : ");
                int quantity = sc.nextInt();

                System.out.print("Price : ");
                double price = sc.nextDouble();

                OrderItem item = new OrderItem(
                        itemId,
                        orderId,
                        productId,
                        quantity,
                        price
                );

                orderDAO.addOrderItem(item);

                break;

            case 3:

                System.out.print("Order ID : ");
                int searchId = sc.nextInt();

                Order o = orderDAO.searchOrder(searchId);

                if (o != null) {
                    System.out.println(o);
                } else {
                    System.out.println("Order Not Found!");
                }

                break;

            case 4:

                System.out.print("Order ID : ");
                int deleteId = sc.nextInt();

                orderDAO.deleteOrder(deleteId);

                break;

            case 5:

                orderDAO.viewAllOrders();

                break;

            case 6:

                return;

            default:

                System.out.println("Invalid Choice!");

        }

    } while (ch != 6);
}private void reportMenu() {

    int ch;

    do {

        System.out.println("\n------ REPORT MENU ------");
        System.out.println("1. Total Sales");
        System.out.println("2. Best Selling Product");
        System.out.println("3. Customer Purchase Report");
        System.out.println("4. Customers Without Orders");
        System.out.println("5. Top Customers");
        System.out.println("6. Back");
        System.out.print("Enter Choice : ");

        ch = sc.nextInt();

        switch (ch) {

            case 1:

                reportDAO.totalSales();

                break;

            case 2:

                reportDAO.bestSellingProduct();

                break;

            case 3:

                reportDAO.customerPurchaseReport();

                break;

            case 4:

                reportDAO.customersWithoutOrders();

                break;

            case 5:

                reportDAO.topCustomers();

                break;

            case 6:

                return;

            default:

                System.out.println("Invalid Choice!");

        }

    } while (ch != 6);

}
}