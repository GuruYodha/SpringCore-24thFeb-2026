package com.training.spring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class SpringDemo {

	public static void main(String[] args) {
		
		ApplicationContext context = new ClassPathXmlApplicationContext("ApplicationContext.xml");
		Person person=(Person)context.getBean("person");
		
		System.out.println("First Name is: " + person.getFirstName());
		
		Person person2=(Person)context.getBean("person");
		person2.setFirstName("Peter");
		System.out.println("1st person :"+person.getFirstName());
		System.out.println("2nd person :"+person2.getFirstName());
		
		Car car=(Car)context.getBean("carId");
		
		System.out.println(car.getMake()+"\n"+car.getModel()+"\n"+car.getYear());
		
		System.out.println(person.getPersonDetails());
		
	}

}
