package com.springboot.api.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springboot.api.entity.Courses;

public interface CoursesDao extends JpaRepository<Courses,Long> {
	
	
}
	


