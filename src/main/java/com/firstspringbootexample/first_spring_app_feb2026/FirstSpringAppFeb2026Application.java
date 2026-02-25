package com.firstspringbootexample.first_spring_app_feb2026;

import com.firstspringbootexample.first_spring_app_feb2026.controller.DemoController;
import com.firstspringbootexample.first_spring_app_feb2026.model.Address;
import com.firstspringbootexample.first_spring_app_feb2026.model.Employee;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication

public class FirstSpringAppFeb2026Application {

	public static void main(String[] args) {
		SpringApplication.run(FirstSpringAppFeb2026Application.class, args);
		System.out.println("Hello all, this is our first spring boot application");

		//tight coupling
//			Employee emp1=new Employee();
//			emp1.id=123;
//			emp1.name="ajay";
//			emp1.email="ajay123@gmail.com";
//			emp1.designation="developer";
//
//			Address address=new Address();
//			address.doorNo=444;
//			address.streetName="old street";
//			address.city="old city";
//
//			emp1.address=address;
//			System.out.println("Employee is  "+emp1);
//			System.out.println("address is  "+address);
//
//			address.doorNo=444;
//			address.streetName="new street";
//			address.city="new city";
//
//			System.out.println("Employee is  "+emp1);
//			System.out.println("address is  "+address);


		//loose coupling
//			Employee employee2=new Employee();
//			employee2.setId(222);
//			employee2.setEmail("vijay@gmail.com");
//			employee2.setDesignation("tester");
//			employee2.setName("vijay");
//
//			Address address2=new Address();
//			address2.setDoorNo(222);
//			address2.setStreetName("old street");
//			address2.setCity("old city");
//
//			employee2.setAddress(address2);
//
//			System.out.println("Employee is  "+employee2);
//			System.out.println("address is  "+address2);
//
//			employee2.getAddress().setDoorNo(333);
//			employee2.getAddress().setStreetName("new street");
//			employee2.getAddress().setCity("new city");

	}

}
