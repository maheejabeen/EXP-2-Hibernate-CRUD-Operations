package com.inventory;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
public class RetrieveProducts {
	public static void main(String[] args) {
		SessionFactory factory = new Configuration()
		        .configure("hibernate.cfg.xml")
		        .addAnnotatedClass(Product.class)
		        .buildSessionFactory();

		Session session = factory.openSession();
		Query<Product> query = session.createQuery(
		        "from Product order by price asc", Product.class);

		List<Product> products = query.list();

		for(Product p : products)
		{
		    System.out.println(p.getName()+" "+p.getPrice());
		}
		Query<Product> query2 = session.createQuery(
		        "from Product order by price desc", Product.class);

		List<Product> list2 = query2.list();

		for(Product p : list2)
		{
		    System.out.println(p.getName()+" "+p.getPrice());
		}
		Query<Product> query3 = session.createQuery(
		        "from Product order by quantity desc", Product.class);

		List<Product> list3 = query3.list();

		for(Product p : list3)
		{
		    System.out.println(p.getName()+" "+p.getQuantity());
		}
		Query<Product> query4 = session.createQuery(
		        "from Product", Product.class);

		query4.setFirstResult(0);
		query4.setMaxResults(3);

		List<Product> page1 = query4.list();

		for(Product p : page1)
		{
		    System.out.println(p.getName());
		}
		Query<Product> query5 = session.createQuery(
		        "from Product", Product.class);

		query5.setFirstResult(3);
		query5.setMaxResults(3);

		List<Product> page2 = query5.list();

		for(Product p : page2)
		{
		    System.out.println(p.getName());
		}
		Query count = session.createQuery(
		        "select count(*) from Product");

		System.out.println("Total Products: "+count.uniqueResult());
		Query q = session.createQuery(
		        "select min(price), max(price) from Product");

		Object[] result = (Object[]) q.uniqueResult();

		System.out.println("Min Price: "+result[0]);
		System.out.println("Max Price: "+result[1]);
		Query<Product> q1 = session.createQuery(
		        "from Product where name like 'L%'", Product.class);

		List<Product> list = q1.list();
		Query<Product> q2 = session.createQuery(
		        "from Product where name like '%r'", Product.class);
		Query<Product> q3 = session.createQuery(
		        "from Product where name like '%top%'", Product.class);
		Query<Product> q4 = session.createQuery(
		        "from Product where length(name)=5", Product.class);
		session.close();
		factory.close();
	}
}
