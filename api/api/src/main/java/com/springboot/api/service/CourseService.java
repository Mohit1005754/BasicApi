package com.springboot.api.service;

import java.util.List;

import com.springboot.api.entity.Courses;

public interface CourseService {
	public List<Courses>getCourses();
	public Courses getCourses(long courseId);
	public Courses addCourses(Courses courses);
	public Courses updateCourses(Courses courses);
	public void deleteCourses(long courseId);
	

}
