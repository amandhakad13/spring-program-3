package com.practice.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.practice.model.Car;

public class Test {
	
	public static void main(String[] args) {
		
		AnnotationConfigApplicationContext container = new AnnotationConfigApplicationContext();	
		
		container.register(Car.class);
		
		container.refresh();
		
		Car c = container.getBean("car", Car.class);
		
		System.out.println(c);
	}
}
