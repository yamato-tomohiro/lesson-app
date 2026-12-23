package com.example.lesson.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class ApplicationDto {
	private Integer id;
	private LocalTime startTime;
	private LocalDate lessonDate;
	private String courseName;
	private String name;
	private String email;
	private String phone;
	private String note;
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public LocalTime getStartTime() {
		return startTime;
	}
	public void setStartTime(LocalTime startTime) {
		this.startTime = startTime;
	}
	public LocalDate getLessonDate() {
		return lessonDate;
	}
	public void setLessonDate(LocalDate lessonDate) {
		this.lessonDate = lessonDate;
	}
	public String getCourseName() {
		return courseName;
	}
	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getNote() {
		return note;
	}
	public void setNote(String note) {
		this.note = note;
	}
}
