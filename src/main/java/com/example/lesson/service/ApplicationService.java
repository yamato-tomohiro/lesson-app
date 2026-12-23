package com.example.lesson.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.lesson.dto.ApplicationDto;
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
	
	public List<ApplicationDto> getApplications(){
		List<Application> slots = applicationRepository.
				findByCancelledFalseOrderByLessonSlotLessonDateAscLessonSlotStartTimeAsc();
		List<ApplicationDto> dtos = new ArrayList<>();
		for (Application application : slots) {
			ApplicationDto dto = new ApplicationDto();
			dto.setId(application.getId());
			dto.setLessonDate(application.getLessonSlot().getLessonDate());
			dto.setStartTime(application.getLessonSlot().getStartTime());
			dto.setCourseName(application.getLessonSlot().getCourseName());
			dto.setName(application.getName());
			dto.setEmail(application.getEmail());
			dto.setPhone(application.getPhone());
			dto.setNote(application.getNote());
			dtos.add(dto);
		}
		return dtos;
	}
	
	public ApplicationDto getApplication(Integer id) {
		Application application = applicationRepository.findById(id).orElseThrow();
		ApplicationDto dto = new ApplicationDto();
		dto.setId(application.getId());
		dto.setLessonDate(application.getLessonSlot().getLessonDate());
		dto.setStartTime(application.getLessonSlot().getStartTime());
		dto.setCourseName(application.getLessonSlot().getCourseName());
		dto.setName(application.getName());
		dto.setEmail(application.getEmail());
		dto.setPhone(application.getPhone());
		dto.setNote(application.getNote());
		return dto;
	}
	
	@Transactional
	public void cancel(Integer id) {
		Application application = applicationRepository.findById(id).orElseThrow();
		application.setCancelled(true);
		applicationRepository.save(application);
	}
}