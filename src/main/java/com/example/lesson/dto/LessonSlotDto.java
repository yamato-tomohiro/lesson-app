package com.example.lesson.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class LessonSlotDto {
	private Integer id;
	private LocalDate lessonDate;
	private LocalTime startTime;
	private String courseName;
	private String instructorName;
	private boolean full;
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public LocalDate getLessonDate() {
		return lessonDate;
	}
	public void setLessonDate(LocalDate lessonDate) {
		this.lessonDate = lessonDate;
	}
	public LocalTime getStartTime() {
		return startTime;
	}
	public void setStartTime(LocalTime startTime) {
		this.startTime = startTime;
	}
	public String getCourseName() {
		return courseName;
	}
	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}
	public String getInstructorName() {
		return instructorName;
	}
	public void setInstructorName(String instructorName) {
		this.instructorName = instructorName;
	}
	public boolean isFull() {
		return full;
	}
	public void setFull(boolean full) {
		this.full = full;
	}
	
	
}
