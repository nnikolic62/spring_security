package com.example.todo_app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TodoAppApplication {

//	za kreiranje kljuceva, git bash iz foldera gde su projekti
//	openssl genrsa -out jwt-private.pem 2048
//	openssl rsa -in jwt-private.pem -pubout -out jwt-public.pem

	public static void main(String[] args) {
		SpringApplication.run(TodoAppApplication.class, args);
	}

}
