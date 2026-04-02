package com.mphasis.firstspringapp;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.mphasis.firstspringapp.service.CarService;

public class MainAppCar {
	public static void main(String[] args) {

		ClassPathXmlApplicationContext container = new ClassPathXmlApplicationContext("spring-config.xml");

		CarService carService = container.getBean("carService", CarService.class);
		carService.display();

		container.close();
		container.registerShutdownHook();
	}

}
