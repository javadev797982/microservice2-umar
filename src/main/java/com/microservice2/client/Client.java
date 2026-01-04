package com.microservice2.client;

import org.springframework.cloud.openfeign.FeignClient;

import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "microservice-1")
public interface Client {
	//here method rtn type should match with first microservice controller method
	@GetMapping("/message")// this should also match with first controller method 
	public String getData();

}
