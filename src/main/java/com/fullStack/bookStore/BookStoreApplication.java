package com.fullStack.bookStore;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*
@SpringBootApplication
	Combination of 3 Annotation
		1 Configuration
		2 Enable Auto Configuration
		3 Component Scan
*/
@SpringBootApplication
public class BookStoreApplication {

    public static void main(String[] args) {
        SpringApplication.run(BookStoreApplication.class, args);
        System.out.println("Book Store Application Started");
    }

}
