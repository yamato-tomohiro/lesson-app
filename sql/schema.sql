CREATE DATABASE lesson_app DEFAULT CHARACTER SET utf8mb4;
USE lesson_app;

CREATE TABLE lesson_slots (
  id INT AUTO_INCREMENT PRIMARY KEY,
  lesson_date DATE NOT NULL,
  start_time TIME NOT NULL,
  course_name VARCHAR(50) NOT NULL,
  instructor_name VARCHAR(50) NOT NULL
);

CREATE TABLE applications (
  id INT AUTO_INCREMENT PRIMARY KEY, 
  slot_id INT NOT NULL,
  name VARCHAR(20) NOT NULL,
  email VARCHAR(100) NOT NULL,
  phone VARCHAR(15) ,
  note VARCHAR(200) ,
  cancelled BOOLEAN NOT NULL,
  applied_at DATETIME NOT NULL,
  CONSTRAINT fk_applications_lesson_slots
    FOREIGN KEY (slot_id) REFERENCES lesson_slots(id)
    ON DELETE CASCADE
);