package com.example.lesson.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.lesson.service.ApplicationService;

@Controller

public class AdminController {
	private final ApplicationService applicationService;
	
	public AdminController(ApplicationService applicationService) {
		this.applicationService = applicationService;
	}
	
	@GetMapping("/admin")
	public String admin(Model model) {
		model.addAttribute("applications", applicationService.getApplications());
		return"admin";
	}
}
