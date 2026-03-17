package com.example.product_hibernate;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import java.util.List;

public class App {

    public static void main(String[] args) {

        insertProducts();
        hqlOperations();
    }

    // Insert multiple products
    public static void insertProducts() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(new Product("Laptop", "Electronics", 55000, 10));
        session.save(new Product("Phone", "Electronics", 30000, 20));
        session.save(new Product("Shoes", "Fashion", 2000, 50));
        session.save(new Product("Watch", "Accessories", 5000, 15));
        session.save(new Product("Bag", "Fashion", 1500, 25));
        session.save(new Product("Headphones", "Electronics", 2500, 30));
        session.save(new Product("Tablet", "Electronics", 20000, 12));
        session.save(new Product("Sunglasses", "Accessories", 1200, 40));

        tx.commit();
        session.close();

        System.out.println("Products Inserted Successfully\n");
    }

    // All HQL operations
    public static void hqlOperations() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        // 1. Sort by price ASC
        System.out.println("Price ASC:");
        Query<Product> q1 = session.createQuery("from Product order by price asc", Product.class);
        q1.list().forEach(p -> System.out.println(p.getName() + " " + p.getPrice()));

        // 2. Sort by price DESC
        System.out.println("\nPrice DESC:");
        Query<Product> q2 = session.createQuery("from Product order by price desc", Product.class);
        q2.list().forEach(p -> System.out.println(p.getName() + " " + p.getPrice()));

        // 3. Sort by quantity DESC
        System.out.println("\nQuantity DESC:");
        Query<Product> q3 = session.createQuery("from Product order by quantity desc", Product.class);
        q3.list().forEach(p -> System.out.println(p.getName() + " " + p.getQuantity()));

        // 4. Pagination - First 3
        System.out.println("\nFirst 3 Products:");
        Query<Product> q4 = session.createQuery("from Product", Product.class);
        q4.setFirstResult(0);
        q4.setMaxResults(3);
        q4.list().forEach(p -> System.out.println(p.getName()));

        // 5. Pagination - Next 3
        System.out.println("\nNext 3 Products:");
        Query<Product> q5 = session.createQuery("from Product", Product.class);
        q5.setFirstResult(3);
        q5.setMaxResults(3);
        q5.list().forEach(p -> System.out.println(p.getName()));

        // 6. Aggregate - Total count
        Long total = (Long) session.createQuery("select count(*) from Product").uniqueResult();
        System.out.println("\nTotal Products: " + total);

        // 7. Aggregate - Quantity > 0
        Long available = (Long) session.createQuery("select count(*) from Product where quantity > 0").uniqueResult();
        System.out.println("Available Products: " + available);

        // 8. Group by description
        System.out.println("\nCount by Description:");
        List<Object[]> group = session.createQuery("select description, count(*) from Product group by description").list();
        for(Object[] row : group) {
            System.out.println(row[0] + " -> " + row[1]);
        }

        // 9. Min and Max price
        Object[] result = (Object[]) session.createQuery("select min(price), max(price) from Product").uniqueResult();
        System.out.println("\nMin Price: " + result[0]);
        System.out.println("Max Price: " + result[1]);

        // 10. Price range
        System.out.println("\nPrice between 2000 and 50000:");
        Query<Product> q6 = session.createQuery("from Product where price between 2000 and 50000", Product.class);
        q6.list().forEach(p -> System.out.println(p.getName() + " " + p.getPrice()));

        // 11. LIKE queries

        System.out.println("\nStarts with 'L':");
        session.createQuery("from Product where name like 'L%'", Product.class)
                .list().forEach(p -> System.out.println(p.getName()));

        System.out.println("\nEnds with 'e':");
        session.createQuery("from Product where name like '%e'", Product.class)
                .list().forEach(p -> System.out.println(p.getName()));

        System.out.println("\nContains 'at':");
        session.createQuery("from Product where name like '%at%'", Product.class)
                .list().forEach(p -> System.out.println(p.getName()));

        System.out.println("\nName length = 5:");
        session.createQuery("from Product where length(name) = 5", Product.class)
                .list().forEach(p -> System.out.println(p.getName()));

        session.close();
    }
}