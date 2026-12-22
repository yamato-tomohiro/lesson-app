package com.example.lesson.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.lesson.form.ApplicationForm;
import com.example.lesson.service.SlotService;

import jakarta.validation.Valid;

@Controller
public class ApplyController {
	private final SlotService slotService;

	public ApplyController(SlotService slotService) {
	    this.slotService = slotService;
	}

	@GetMapping("/apply")
	public String apply(@RequestParam Integer slotId, Model model) {
	    ApplicationForm form = new ApplicationForm();
	    form.setSlotId(slotId);
	    model.addAttribute("applicationForm", form);
	    model.addAttribute("slot", slotService.getSlot(slotId));
	    return "apply";
	}
	
	@PostMapping("/apply/confirm")
	public String confirm(@Valid @ModelAttribute ApplicationForm form,
		BindingResult bindingResult, Model model) {
		if (bindingResult.hasErrors()) {
			model.addAttribute("slot", slotService.getSlot(form.getSlotId()));
			return "apply";
		}
		model.addAttribute("slot", slotService.getSlot(form.getSlotId()));
		return "confirm";
	}
}

