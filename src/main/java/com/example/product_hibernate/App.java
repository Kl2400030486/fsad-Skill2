package com.example.product_hibernate;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class App {

public static void main(String[] args) {

insertProducts();
getProduct();
updateProduct();
deleteProduct();
}

// INSERT
public static void insertProducts(){

Session session = HibernateUtil.getSessionFactory().openSession();
Transaction tx = session.beginTransaction();

Product p1 = new Product("Laptop","Dell i5",55000,10);
Product p2 = new Product("Mobile","Samsung",20000,15);

session.save(p1);
session.save(p2);

tx.commit();
session.close();

System.out.println("Inserted Successfully");
}

// RETRIEVE
public static void getProduct(){

Session session = HibernateUtil.getSessionFactory().openSession();

Product p = session.get(Product.class,1);

if(p!=null)
System.out.println("Product: "+p.getName()+" "+p.getPrice());

session.close();
}

// UPDATE
public static void updateProduct(){

Session session = HibernateUtil.getSessionFactory().openSession();
Transaction tx = session.beginTransaction();

Product p = session.get(Product.class,1);

if(p!=null){
p.setPrice(60000);
session.update(p);
}

tx.commit();
session.close();

System.out.println("Updated Successfully");
}

// DELETE
public static void deleteProduct(){

Session session = HibernateUtil.getSessionFactory().openSession();
Transaction tx = session.beginTransaction();

Product p = session.get(Product.class,2);

if(p!=null){
session.delete(p);
}

tx.commit();
session.close();

System.out.println("Deleted Successfully");
}
}