package com.example.starter;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

	record Greeting(String message) {
	}

	@GetMapping("/hello")
	Greeting hello() {
		return new Greeting("Hello, World!");
	}
}
