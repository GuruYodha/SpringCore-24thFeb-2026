package com.training.spring;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages="com.training.spring")
public class AppConfig {
	@Bean
	Person person() {
		Person person = new Person(50);
		person.setFirstName("John");
		person.setLastName("Abhraham");
		return person;
	}
	
	@Bean
	Car car() {
		Car car = new Car();
		car.setMake("Toyota");
		car.setModel("Camry");
		car.setYear(2020);
		return car;
		
	}
}
