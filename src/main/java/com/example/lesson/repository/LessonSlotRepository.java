package com.example.lesson.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.lesson.entity.LessonSlot;

public interface LessonSlotRepository extends JpaRepository<LessonSlot, Integer> {
	List<LessonSlot> findByLessonDateGreaterThanEqualOrderByLessonDateAscStartTimeAsc(LocalDate today);
}
