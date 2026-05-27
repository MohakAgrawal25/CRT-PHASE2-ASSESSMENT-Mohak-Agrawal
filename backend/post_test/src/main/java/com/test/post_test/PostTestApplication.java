package com.test.post_test;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class PostTestApplication 
{

	public static void main(String[] args) 
	{
		SpringApplication.run(PostTestApplication.class, args);
	}

}
