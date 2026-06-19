package App;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        SessionFactory sessionFactory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Order.class)
                .buildSessionFactory();

        System.out.println("Hibernate Connected Successfully!");

        OrderDAO dao = new OrderDAO(sessionFactory);

        while (true) {

            System.out.println("1. Insert Order");
            System.out.println("2. View All Orders");
            System.out.println("3. Find Order By ID");
            System.out.println("4. Update Order");
            System.out.println("5. Delete Order");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");

            int input = sc.nextInt();

            switch (input) {

                case 1:

                    sc.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String customerName = sc.nextLine();

                    System.out.print("Enter Food Item: ");
                    String foodItem = sc.nextLine();

                    System.out.print("Enter Quantity: ");
                    int quantity = sc.nextInt();

                    System.out.print("Enter Total Amount: ");
                    double totalAmount = sc.nextDouble();

                    System.out.print("Enter Order Status (true/false): ");
                    boolean orderStatus = sc.nextBoolean();

                    Order order = new Order(
                            0,
                            customerName,
                            foodItem,
                            quantity,
                            totalAmount,
                            new Date(),
                            orderStatus
                    );

                    dao.insert(order);
                    System.out.println("Order Inserted Successfully!");
                    break;

                case 2:

                    dao.getAll();
                    break;

                case 3:

                    System.out.print("Enter Order ID: ");
                    int searchId = sc.nextInt();

                    System.out.println(dao.getById(searchId));
                    break;

                case 4:

                    System.out.print("Enter Order ID to Update: ");
                    int orderId = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String updatedCustomer = sc.nextLine();

                    System.out.print("Enter Food Item: ");
                    String updatedFood = sc.nextLine();

                    System.out.print("Enter Quantity: ");
                    int updatedQuantity = sc.nextInt();

                    System.out.print("Enter Total Amount: ");
                    double updatedAmount = sc.nextDouble();

                    System.out.print("Enter Order Status (true/false): ");
                    boolean updatedStatus = sc.nextBoolean();

                    Order updatedOrder = new Order(
                            orderId,
                            updatedCustomer,
                            updatedFood,
                            updatedQuantity,
                            updatedAmount,
                            new Date(),
                            updatedStatus
                    );

                    dao.Update(updatedOrder);

                    System.out.println("Order Updated Successfully!");
                    break;

                case 5:

                    System.out.print("Enter Order ID to Delete: ");
                    int deleteId = sc.nextInt();

                    dao.Delete(deleteId);

                   // System.out.println("Order Deleted Successfully!");
                    break;

                case 6:

                    sessionFactory.close();
                    sc.close();
                    System.out.println("Application Closed.");
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice!");
            }
        }
    }
}