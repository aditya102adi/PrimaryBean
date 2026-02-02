package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class PrimaryBeanApplication {

	public static void main(String[] args) {
		
		ApplicationContext ioc = SpringApplication.run(PrimaryBeanApplication.class, args);
		
		Student student = ioc.getBean(Student.class);
		
		student.workingDevice();
		
	}

}
