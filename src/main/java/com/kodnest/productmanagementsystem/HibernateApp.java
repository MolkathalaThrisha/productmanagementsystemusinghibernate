package com.kodnest.productmanagementsystem;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class HibernateApp {

    SessionFactory factory;
    Scanner scan = new Scanner(System.in);

    public HibernateApp() {
        factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();
    }

    public void addProduct() {
        System.out.println("Enter productName, productPrice, productStock, productDescription and productImageUrl");

        Product product = new Product(
                scan.next(),
                scan.nextInt(),
                scan.nextInt(),
                scan.next(),
                scan.next()
        );

        Session session = factory.openSession();
        Transaction transaction = session.beginTransaction();

        session.persist(product);

        transaction.commit();
        session.close();
    }

    public void getProductById() {
        System.out.println("Enter product Id to fetch the product");
        int pid = scan.nextInt();

        Session session = factory.openSession();
        Transaction transaction = session.beginTransaction();

        Product product = session.get(Product.class, pid);

        if (product != null) {
            System.out.println(product);
        } else {
            System.out.println("Invalid product Id. Please try again.");
        }

        transaction.commit();
        session.close();
    }

    public void deleteProduct() {
        System.out.println("Enter product Id to delete the product");
        int pid = scan.nextInt();

        Session session = factory.openSession();
        Transaction transaction = session.beginTransaction();

        Product product = session.get(Product.class, pid);

        if (product != null) {
            session.remove(product);
            System.out.println("Product deleted successfully");
        } else {
            System.out.println("Invalid product Id. Please try again.");
        }

        transaction.commit();
        session.close();
    }

    public void updateProduct() {
        System.out.println("Enter product Id to update the product");
        int pid = scan.nextInt();

        Session session = factory.openSession();
        Transaction transaction = session.beginTransaction();

        Product product = session.get(Product.class, pid);

        if (product != null) {

            while (true) {
                System.out.println("Press 1 to update name");
                System.out.println("Press 2 to update price");
                System.out.println("Press 3 to update stock");
                System.out.println("Press 4 to update description");
                System.out.println("Press 5 to update imageUrl");
                System.out.println("Press 6 to update and close");

                int choice = scan.nextInt();

                if (choice == 6) {
                    break;
                }

                switch (choice) {

                case 1:
                    System.out.println("Enter new name");
                    product.setProductName(scan.next());
                    break;

                case 2:
                    System.out.println("Enter new price");
                    product.setProductPrice(scan.nextInt());
                    break;

                case 3:
                    System.out.println("Enter new stock");
                    product.setProductStock(scan.nextInt());
                    break;

                case 4:
                    System.out.println("Enter new description");
                    product.setDescription(scan.next());
                    break;

                case 5:
                    System.out.println("Enter new imageUrl");
                    product.setProductImageUrl(scan.next());
                    break;

                case 6:
                    // handled outside switch
                    break;

                default:
                    System.out.println("Invalid choice");
            }

            }

            // No need to call persist/update — Hibernate auto-detects changes
            System.out.println("Product updated successfully");
        } else {
            System.out.println("Invalid product Id. Please try again.");
        }

        transaction.commit();
        session.close();
    }

    public void resourceCleanUp() {
        factory.close();
        scan.close();
    }
}
