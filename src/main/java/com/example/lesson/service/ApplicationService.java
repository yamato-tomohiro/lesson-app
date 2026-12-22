package com.example.lesson.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.example.lesson.entity.Application;
import com.example.lesson.form.ApplicationForm;
import com.example.lesson.repository.ApplicationRepository;
import com.example.lesson.repository.LessonSlotRepository;

import jakarta.transaction.Transactional;

@Service
public class ApplicationService {
	private final LessonSlotRepository lessonSlotRepository;
	private final ApplicationRepository applicationRepository;

	public ApplicationService(LessonSlotRepository lessonSlotRepository,
	        ApplicationRepository applicationRepository) {
	    this.lessonSlotRepository = lessonSlotRepository;
	    this.applicationRepository = applicationRepository;
	}

	@Transactional
	public boolean apply(ApplicationForm form) {
	    if (applicationRepository
	            .existsByLessonSlotIdAndCancelledFalse(form.getSlotId())) {
	        return false;
	    }
	    Application application = new Application();
	    application.setLessonSlot(
	            lessonSlotRepository.findById(form.getSlotId()).orElseThrow());
	    application.setName(form.getName());
	    application.setEmail(form.getEmail());
	    application.setPhone(form.getPhone());
	    application.setNote(form.getNote());
	    application.setCancelled(false);
	    application.setAppliedAt(LocalDateTime.now());
	    applicationRepository.save(application);
	    return true;
	}
}
