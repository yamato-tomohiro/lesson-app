package com.example.lesson.controller;

import org.springframework.web.bind.annotation.GetMapping;

public class TopController {
	@GetMapping("/")
	public String top() {
	    return "index";
	}
}
