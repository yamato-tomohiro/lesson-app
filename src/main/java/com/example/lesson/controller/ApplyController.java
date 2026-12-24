package com.example.lesson.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.lesson.form.ApplicationForm;
import com.example.lesson.service.ApplicationService;
import com.example.lesson.service.SlotService;

import jakarta.validation.Valid;

@Controller
public class ApplyController {
	private final SlotService slotService;
	private final ApplicationService applicationService;

	public ApplyController(SlotService slotService, ApplicationService applicationService) {
	    this.slotService = slotService;
	    this.applicationService = applicationService; 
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
	public String confirm(@Valid @ModelAttribute ApplicationForm form,BindingResult bindingResult, Model model) {
		if (bindingResult.hasErrors()) {
			model.addAttribute("slot", slotService.getSlot(form.getSlotId()));
			return "apply";
		}
		model.addAttribute("slot", slotService.getSlot(form.getSlotId()));
		return "confirm";
	}
	
	@PostMapping("/apply/complete")
	public String complete(@ModelAttribute ApplicationForm form,RedirectAttributes redirectAttributes) {
	boolean applied = applicationService.apply(form);
	if (!applied) {
	redirectAttributes.addAttribute("message",
	"この枠は先に申し込みがありました");
	return "redirect:/slots";
	}
	return "redirect:/apply/complete";
	}

	@GetMapping("/apply/complete")
	public String completePage() {
	return "complete";
	}
	
	@PostMapping("/apply/back")
	public String back(@ModelAttribute ApplicationForm form, Model model) {
		model.addAttribute("applicationForm" ,form);
		model.addAttribute("slot",slotService.getSlot(form.getSlotId()));
		return "apply";
	}
}

