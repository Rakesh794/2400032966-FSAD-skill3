package com.klu;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

public class HQLDemo {

    public static void main(String[] args) {

        SessionFactory factory = HibernateUtil.getSessionFactory();
        Session session = factory.openSession();

        try {

            sortProductsByPriceAscending(session);
            sortProductsByPriceDescending(session);
            sortProductsByQuantityDescending(session);
            getFirstThreeProducts(session);
            getNextThreeProducts(session);
            countTotalProducts(session);
            countProductsInStock(session);
            countProductsByDescription(session);
            findMinMaxPrice(session);
            groupProductsByDescription(session);
            filterProductsByPriceRange(session, 20.0, 100.0);
            findProductsStartingWith(session, "D");
            findProductsEndingWith(session, "p");
            findProductsContaining(session, "Desk");
            findProductsByNameLength(session, 5);

        } finally {
            session.close();
            factory.close();
        }
    }

    // Sort by price ASC
    public static void sortProductsByPriceAscending(Session session) {
        Query<Product> query = session.createQuery("FROM Product ORDER BY price ASC", Product.class);
        List<Product> list = query.list();
        System.out.println("Price Ascending:");
        list.forEach(System.out::println);
    }

    // Sort by price DESC
    public static void sortProductsByPriceDescending(Session session) {
        Query<Product> query = session.createQuery("FROM Product ORDER BY price DESC", Product.class);
        List<Product> list = query.list();
        System.out.println("Price Descending:");
        list.forEach(System.out::println);
    }

    // Sort by quantity DESC
    public static void sortProductsByQuantityDescending(Session session) {
        Query<Product> query = session.createQuery("FROM Product ORDER BY quantity DESC", Product.class);
        List<Product> list = query.list();
        System.out.println("Quantity Descending:");
        list.forEach(System.out::println);
    }

    // First 3 products
    public static void getFirstThreeProducts(Session session) {
        Query<Product> query = session.createQuery("FROM Product", Product.class);
        query.setMaxResults(3);
        System.out.println("First 3 Products:");
        query.list().forEach(System.out::println);
    }

    // Next 3 products
    public static void getNextThreeProducts(Session session) {
        Query<Product> query = session.createQuery("FROM Product", Product.class);
        query.setFirstResult(3);
        query.setMaxResults(3);
        System.out.println("Next 3 Products:");
        query.list().forEach(System.out::println);
    }

    // Count total products
    public static void countTotalProducts(Session session) {
        Query<Long> query = session.createQuery("SELECT COUNT(*) FROM Product", Long.class);
        System.out.println("Total Products: " + query.uniqueResult());
    }

    // Count products in stock
    public static void countProductsInStock(Session session) {
        Query<Long> query = session.createQuery("SELECT COUNT(*) FROM Product WHERE quantity > 0", Long.class);
        System.out.println("Products In Stock: " + query.uniqueResult());
    }

    // Count by description
    public static void countProductsByDescription(Session session) {
        Query<Long> query = session.createQuery(
                "SELECT COUNT(*) FROM Product WHERE description='Electronics'", Long.class);
        System.out.println("Electronics Products: " + query.uniqueResult());
    }

    // Min / Max price
    public static void findMinMaxPrice(Session session) {
        Query<Object[]> query = session.createQuery(
                "SELECT MIN(price), MAX(price) FROM Product", Object[].class);

        Object[] result = query.uniqueResult();
        System.out.println("Min Price: " + result[0]);
        System.out.println("Max Price: " + result[1]);
    }

    // Group by description
    public static void groupProductsByDescription(Session session) {
        Query<Object[]> query = session.createQuery(
                "SELECT description, COUNT(*) FROM Product GROUP BY description",
                Object[].class);

        List<Object[]> list = query.list();

        System.out.println("Grouped By Description:");
        for (Object[] row : list) {
            System.out.println(row[0] + " : " + row[1]);
        }
    }

    // Filter by price range
    public static void filterProductsByPriceRange(Session session, double min, double max) {
        Query<Product> query = session.createQuery(
                "FROM Product WHERE price BETWEEN :min AND :max", Product.class);

        query.setParameter("min", min);
        query.setParameter("max", max);

        System.out.println("Products in Price Range:");
        query.list().forEach(System.out::println);
    }

    // Name starting with
    public static void findProductsStartingWith(Session session, String letter) {
        Query<Product> query = session.createQuery(
                "FROM Product WHERE name LIKE :letter", Product.class);

        query.setParameter("letter", letter + "%");

        System.out.println("Starting With " + letter + ":");
        query.list().forEach(System.out::println);
    }

    // Name ending with
    public static void findProductsEndingWith(Session session, String letter) {
        Query<Product> query = session.createQuery(
                "FROM Product WHERE name LIKE :letter", Product.class);

        query.setParameter("letter", "%" + letter);

        System.out.println("Ending With " + letter + ":");
        query.list().forEach(System.out::println);
    }

    // Name containing
    public static void findProductsContaining(Session session, String word) {
        Query<Product> query = session.createQuery(
                "FROM Product WHERE name LIKE :word", Product.class);

        query.setParameter("word", "%" + word + "%");

        System.out.println("Containing " + word + ":");
        query.list().forEach(System.out::println);
    }

    // Name length
    public static void findProductsByNameLength(Session session, int length) {
        Query<Product> query = session.createQuery(
                "FROM Product WHERE LENGTH(name)=:len", Product.class);

        query.setParameter("len", length);

        System.out.println("Name Length " + length + ":");
        query.list().forEach(System.out::println);
    }
}