package com.inventory;
import org.hibernate.Session;
import org.hibernate.Transaction;
public class MainApp {

	public static void main(String[] args) {

	Session session = HibernateUtil.getSessionFactory().openSession();
	Transaction tx = session.beginTransaction();

	Product p1 = new Product("Laptop","Dell Laptop",55000,10);
	Product p2 = new Product("Mouse","Wireless Mouse",500,50);

	session.save(p1);
	session.save(p2);

	Product p = session.get(Product.class,1);
	System.out.println(p.getName()+" "+p.getPrice());

	p.setPrice(53000);
	session.update(p);

	Product d = session.get(Product.class,2);
	session.delete(d);

	tx.commit();
	session.close();
	}
}
