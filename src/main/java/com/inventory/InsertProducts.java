package com.inventory;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
public class InsertProducts {
	public static void main(String[] args) {
		SessionFactory factory = new Configuration()
		        .configure("hibernate.cfg.xml")
		        .addAnnotatedClass(Product.class)
		        .buildSessionFactory();

		Session session = factory.openSession();
		Transaction tx = session.beginTransaction();
		session.save(new Product("Laptop","Electronics",55000,5));
		session.save(new Product("Mouse","Electronics",500,20));
		session.save(new Product("Keyboard","Electronics",1500,10));
		session.save(new Product("Notebook","Stationery",50,100));
		session.save(new Product("Pen","Stationery",20,200));
		session.save(new Product("Monitor","Electronics",12000,7));
		session.save(new Product("Printer","Electronics",8000,3));
		session.save(new Product("Desk Lamp","Furniture",900,12));
		tx.commit();
		session.close();
		factory.close();
		System.out.println("Products inserted successfully!");
    }
}
