package com.example.lesson.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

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
		return "admin";
	}
	
	@GetMapping("/admin/cancel")
	public String canselConfirm(@RequestParam Integer id,Model model) {
		model.addAttribute("app", applicationService.getApplication(id));
		return "cancel";
	}
	
	@PostMapping("/admin/cancel")
	public String cancel(@RequestParam Integer id) {
		applicationService.cancel(id);
		return "redirect:/admin";
	}
}
