package com.mphasis.springjdbcapp;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.mphasis.springjdbcapp.dao.ContactDAO;
import com.mphasis.springjdbcapp.model.Contact;

public class MainContactDAO {

	public static void main(String[] args) {
//		save();
		findAll();
	}

	private static void save() {
		AnnotationConfigApplicationContext container = new AnnotationConfigApplicationContext(SpringConfig.class);
		ContactDAO contactDAO = container.getBean("contactDAO", ContactDAO.class);

		int n = contactDAO.save(new Contact("c3", "Jain", "jain@msn.com"));
		System.out.println(n + " record(s) saved...");
		container.close();
	}

	private static void findAll() {
		AnnotationConfigApplicationContext container = new AnnotationConfigApplicationContext(SpringConfig.class);
		ContactDAO contactDAO = container.getBean("contactDAO", ContactDAO.class);
		contactDAO.findAll().stream().forEach(c -> System.out.println(c.getName() + "," + c.getEmail()));
		container.close();
	}
}
