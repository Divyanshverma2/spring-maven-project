package com.demo.model;

import org.springframework.stereotype.Component;

@Component
public class Student {
	
	public String display(String name)
	{
		return "===hello===="+name;
	}

}
