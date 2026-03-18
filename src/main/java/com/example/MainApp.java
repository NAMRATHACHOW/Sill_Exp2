package com.example;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class MainApp {

    public static void main(String[] args) {

        // INSERT
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Product p = new Product();
        p.setName("Pen");
        p.setDescription("Blue Pen");
        p.setPrice(10);
        p.setQuantity(5);

        session.save(p);

        tx.commit();
        session.close();

        System.out.println("Inserted!");

        // READ
        session = HibernateUtil.getSessionFactory().openSession();
        Product p1 = session.get(Product.class, 1);
        System.out.println("Product Name: " + p1.getName());
        session.close();

        // UPDATE
        session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx2 = session.beginTransaction();

        Product p2 = session.get(Product.class, 1);
        p2.setPrice(20);
        session.update(p2);

        tx2.commit();
        session.close();

        System.out.println("Updated!");

        // DELETE
        session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx3 = session.beginTransaction();

        Product p3 = session.get(Product.class, 1);
        session.delete(p3);

        tx3.commit();
        session.close();

        System.out.println("Deleted!");
    }
}