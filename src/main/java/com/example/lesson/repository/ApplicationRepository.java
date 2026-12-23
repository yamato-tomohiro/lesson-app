package com.example.lesson.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.lesson.entity.Application;

public interface ApplicationRepository extends JpaRepository<Application, Integer> {
	boolean existsByLessonSlotIdAndCancelledFalse(Integer slotId);
	
	List<Application>findByCancelledFalseOrderByLessonSlotLessonDateAscLessonSlotStartTimeAsc();
}
