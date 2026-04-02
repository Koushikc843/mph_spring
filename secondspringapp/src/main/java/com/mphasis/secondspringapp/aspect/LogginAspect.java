package com.mphasis.secondspringapp.aspect;

import java.time.LocalDateTime;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LogginAspect {
	@Before("execution   (* com.mphasis.secondspringapp.service.OrderService.placeOrder(..))")
	public void before() {
		System.out.println("Loggin Metrics...");
		System.out.println("Before : " + LocalDateTime.now());
	}

	@After("execution (* com.mphasis.secondspringapp.service.OrderService.placeOrder(..))")
	public void after() {
		System.out.println("After : " + LocalDateTime.now());
	}

}