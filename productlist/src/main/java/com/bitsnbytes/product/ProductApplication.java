package com.bitsnbytes.product;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ProductApplication {

	public static void main(String[] args) {
		org.springframework.context.ApplicationContext context = SpringApplication.run(ProductApplication.class, args);
		/* This is the traditional method to use the other class Object by using new method.
		MyComponent mycompo = new MyComponent();
		mycompo.getMessage();
		*/

		// Using @component annotation
//		MyComponent mycompo = context.getBean(MyComponent.class);
//		mycompo.getMessage();

		MyApp myapp = context.getBean(MyApp.class);
		myapp.run();

		System.out.println("Hello");

	}

}
