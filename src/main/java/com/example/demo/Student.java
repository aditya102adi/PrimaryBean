package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {
	
	private String name;
	
	ElectronicDevice device;
	
	public void workingDevice() {
		device.useDevice();
	}
	
	public Student() {
		// TODO Auto-generated constructor stub
	}

	@Autowired
	public Student(ElectronicDevice device) {
		this.device = device;
	}
	
}
