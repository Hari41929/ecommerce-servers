package com.ecomm.user_product;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class UserProductApplication {
	public static void main(String[] args) {
		SpringApplication.run(UserProductApplication.class, args);
	}
}
