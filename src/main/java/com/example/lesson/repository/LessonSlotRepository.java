package com.example.lesson.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.lesson.entity.LessonSlot;

public interface LessonSlotRepository extends JpaRepository<LessonSlot, Integer> {

}
