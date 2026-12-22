package com.example.lesson.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.lesson.dto.LessonSlotDto;
import com.example.lesson.entity.LessonSlot;
import com.example.lesson.repository.ApplicationRepository;
import com.example.lesson.repository.LessonSlotRepository;

@Service
public class SlotService {
	private final LessonSlotRepository lessonSlotRepository;
	private final ApplicationRepository applicationRepository;

	public SlotService(LessonSlotRepository lessonSlotRepository,
	        ApplicationRepository applicationRepository) {
	    this.lessonSlotRepository = lessonSlotRepository;
	    this.applicationRepository = applicationRepository;
	}

	public List<LessonSlotDto> getSlots() {
	    List<LessonSlot> slots = lessonSlotRepository
	            .findByLessonDateGreaterThanEqualOrderByLessonDateAscStartTimeAsc(LocalDate.now());
	    List<LessonSlotDto> dtos = new ArrayList<>();
	    for (LessonSlot slot : slots) {
	        LessonSlotDto dto = new LessonSlotDto();
	        dto.setId(slot.getId());
	        dto.setLessonDate(slot.getLessonDate());
	        dto.setStartTime(slot.getStartTime());
	        dto.setCourseName(slot.getCourseName());
	        dto.setInstructorName(slot.getInstructorName());
	        dto.setFull(applicationRepository
	                .existsByLessonSlotIdAndCancelledFalse(slot.getId()));
	        dtos.add(dto);
	    }
	    return dtos;
	}
	
	public LessonSlotDto getSlot(Integer id) {
		LessonSlot slot = lessonSlotRepository.findById(id).orElseThrow();
		LessonSlotDto dto = new LessonSlotDto();
		dto.setId(slot.getId());
		dto.setLessonDate(slot.getLessonDate());
		dto.setStartTime(slot.getStartTime());
		dto.setCourseName(slot.getCourseName());
		dto.setInstructorName(slot.getInstructorName());
		dto.setFull(applicationRepository
		.existsByLessonSlotIdAndCancelledFalse(slot.getId()));
		return dto;
		}
}
