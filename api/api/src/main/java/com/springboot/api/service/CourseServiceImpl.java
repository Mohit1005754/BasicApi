package com.springboot.api.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.api.dao.CoursesDao;
import com.springboot.api.entity.Courses;
@Service
public class CourseServiceImpl implements CourseService {
	@Autowired
	private CoursesDao coursesDao;
	
	//List<Courses> list;
	
	public CourseServiceImpl() {
	//	list = new ArrayList<>();
	//	list.add(new Courses(145, "Java Core Course", "This course is Java"));
	//	list.add(new Courses(146, "Spring Boot Course", "This course is Springboot"));
		
		
	}

	@Override
	public List<Courses> getCourses() {
		
		return coursesDao.findAll();
	}

	@Override
	public Courses getCourses(long courseId) {
//		Courses c = null;
//		for(Courses courses : list) {
//			if(courses.getId() == courseId) {
//				c = courses;
//				break;
//			}
//		}
		
		
		return coursesDao.findById(courseId).orElse(null);
	}

	@Override
	public Courses addCourses(Courses courses) {
//		list.add(courses);
//		
		
		
		coursesDao.save(courses);
		return courses;
	}

	@Override
	public Courses updateCourses( Courses courses) {
		coursesDao.save(courses);
//		list.forEach(e-> {
//			if(e.getId()== courses.getId()) {
//				
//			
//			e.setTitle(courses.getTitle());
//			e.setDesciption(courses.getDesciption());
//			}
//			
//		});
		
		
		return courses;
	}

	@Override
	public void deleteCourses(long courseId) {
		//list = this.list.stream().filter(e-> e.getId()!= parseLong).collect(Collectors.toList());
		Courses entity = coursesDao.findById(courseId).orElseThrow(() -> new RuntimeException("Course not found with id: " + courseId));
		coursesDao.delete(entity);
		
		
	}

}
