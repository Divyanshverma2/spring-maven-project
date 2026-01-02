package com.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.model.Student;
@Service
public class HelloService implements Message{
	
	@Autowired
	private Student st;
	
	@Override
	public void display() {
		String msg=st.display("Ellen");
		System.out.println(msg);
	}

}
