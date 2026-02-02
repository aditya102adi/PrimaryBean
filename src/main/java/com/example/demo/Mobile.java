package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class Mobile implements ElectronicDevice {
	
	String name;
	
	public void useDevice() {
		System.out.println("Mobile is Being Used");
	}
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
}
