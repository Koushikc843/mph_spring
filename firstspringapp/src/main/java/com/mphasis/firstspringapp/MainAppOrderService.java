package com.mphasis.firstspringapp;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.mphasis.firstspringapp.service.OrderService;

public class MainAppOrderService {
	public static void main(String[] args) {
		ClassPathXmlApplicationContext container = new ClassPathXmlApplicationContext("spring-config.xml");

		OrderService orderService = container.getBean("orderService", OrderService.class);
		orderService.placeOrder();

		container.close();
		container.registerShutdownHook();
	}

}
