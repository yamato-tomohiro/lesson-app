package com.example.lesson.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.lesson.entity.Application;

public interface ApplicationRepository extends JpaRepository<Application, Integer> {
	boolean existsByLessonSlotIdAndCancelledFalse(Integer slotId);
}
