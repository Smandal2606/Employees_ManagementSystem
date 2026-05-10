package com.telesko.myApp;

import org.springframework.boot.SpringApplication;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class MyAppApplication {

	public static void main(String[] args) {
	ApplicationContext obj = SpringApplication.run(MyAppApplication.class, args);
		
		Dev ref = obj.getBean(Dev.class);
		ref.build();
	}

}
