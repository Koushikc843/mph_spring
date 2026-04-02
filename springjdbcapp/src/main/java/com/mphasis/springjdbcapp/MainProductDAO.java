package com.mphasis.springjdbcapp;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.mphasis.springjdbcapp.dao.ProductDAO;
import com.mphasis.springjdbcapp.model.Product;

public class MainProductDAO {
	public static void main(String[] args) {
//		save();
//		findAll();
//		findById();
//		update();
//		delete(1);
		findByName();
	}

	private static void save() {
		AnnotationConfigApplicationContext container = new AnnotationConfigApplicationContext(SpringConfig.class);
		ProductDAO productDAO = container.getBean("productDAO", ProductDAO.class);

		int n = productDAO.save(new Product(1, "pen", 100, 20));
		System.out.println(n + " record(s) saved...");
		container.close();
	}

	private static void findById() {
		AnnotationConfigApplicationContext container = new AnnotationConfigApplicationContext(SpringConfig.class);
		ProductDAO productDAO = container.getBean("productDAO", ProductDAO.class);
		Product p = productDAO.findById(1);
		System.out.println(p.getName() + "," + p.getPrice() + "," + p.getQuantity());
		container.close();
	}

	private static void findAll() {
		AnnotationConfigApplicationContext container = new AnnotationConfigApplicationContext(SpringConfig.class);
		ProductDAO productDAO = container.getBean("productDAO", ProductDAO.class);
		productDAO.findAll().stream()
				.forEach(p -> System.out.println(p.getName() + "," + p.getPrice() + "," + p.getQuantity()));
		container.close();
	}

	private static void update() {
		AnnotationConfigApplicationContext container = new AnnotationConfigApplicationContext(SpringConfig.class);
		ProductDAO productDAO = container.getBean("productDAO", ProductDAO.class);

		Product product = new Product();
		product.setId(1);
		product.setName("book");
		product.setPrice(57.3);
		product.setQuantity(10);

		int u = productDAO.update(product);
		System.out.println("Rows updated: " + u);

		container.close();
	}

	private static void delete(int id) {
		AnnotationConfigApplicationContext container = new AnnotationConfigApplicationContext(SpringConfig.class);
		ProductDAO productDAO = container.getBean("productDAO", ProductDAO.class);
		int n = productDAO.delete(id);
		System.out.println(n + " record(s) deleted...");
		container.close();
	}

	private static void findByName() {
		AnnotationConfigApplicationContext container = new AnnotationConfigApplicationContext(SpringConfig.class);
		ProductDAO productDAO = container.getBean("productDAO", ProductDAO.class);
		Product p = productDAO.findByName("pen");
		System.out.println(p.getName() + "," + p.getPrice() + "," + p.getQuantity());
		container.close();
	}

}
