package com.springboot.api.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.api.entity.Courses;
import com.springboot.api.entity.Product;
import com.springboot.api.entity.Users;
import com.springboot.api.service.CourseService;
import com.springboot.api.service.ProductService;
import com.springboot.api.service.UsersService;



@RestController
@RequestMapping("/api")
public class MyController {
	@Autowired
	private CourseService courseService;
	@Autowired
	private UsersService usersService;
	@Autowired
	private ProductService productService;
	// get the courses
	@GetMapping("/courses")
	public List<Courses> getCourses(){
		
		return this.courseService.getCourses();
		
	}
	@GetMapping("/courses/{courseId}")
	public Courses getCourses(@PathVariable String courseId) {
		return this.courseService.getCourses(Long.parseLong(courseId));
		
	}
	@PostMapping("/addCourses")
	public Courses addCourses(@RequestBody Courses courses) {
		return this.courseService.addCourses(courses);
		
	}
	@PutMapping("/updateCourses")
	public Courses updateCourses(@RequestBody Courses courses) {
		return this.courseService.updateCourses(courses);
	}
	@DeleteMapping("/courses/{courseId}")
	public ResponseEntity<HttpStatus> deleteCourses(@PathVariable String courseId){
		try {
			this.courseService.deleteCourses(Long.parseLong(courseId));
			return new ResponseEntity<>(HttpStatus.OK);
		}catch(Exception e) {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
		// for Users
	}
	@PostMapping("/addUsers")
  public Users addUserDetails(@RequestBody Users users) {
		return usersService.addUsers(users);
	}
	@GetMapping("/users")
	public List<Users> getAllDetails(){
		return usersService.getallUsers();
	}
	@GetMapping("/users/{id}")
	public ResponseEntity<Users> getUserId(@PathVariable int id) {
		 Users users = usersService.getUserId(id).orElse(null);
		if(users != null) {
			return ResponseEntity.ok().body(users);
		}
		else {
			return ResponseEntity.notFound().build();
		}
		
			
		}
	@PutMapping("/updateUsers/{id}")
	public ResponseEntity<Users> updateUsers(@PathVariable int id, @RequestBody Users users){
		//U =  usersService.updateUsers(id, users);
		//Users userData = usersDao
		Users updatedUser = usersService.updateUsers(id, users);
		if(updatedUser != null) {
			return ResponseEntity.ok(updatedUser);
		}
		else {
			return ResponseEntity.notFound().build();
		}
//		@DeleteMapping("/delete")
//		public ResponseEntity<Users> deleteUsers(@PathVariable int id) {
			
		}
	@DeleteMapping("/deleteUsers/{id}")
	public ResponseEntity<Void> deleteUsers(@PathVariable int id) {
		usersService.deleteUsers(id);
		//if(deletedUser != null) {
			//return ResponseEntity.ok(deleteUser);
			return ResponseEntity.noContent().build();
		
		//}
		//else {
			//return ResponseEntity.notFound().build();
		}
		
		// user management api
	
		@PostMapping("/products")
		public Product addProducts(@RequestBody Product product){
			return productService.addProduct(product);
			
		}
		@GetMapping("/allProducts")
		public List<Product> getAllProducts(){
		return productService.getAllProducts();
		
	}
		@GetMapping("/allProducts/{id}")
		public ResponseEntity<Product> getProductId(@PathVariable long id, @RequestBody Product product){
			Product productId = productService.getProductId(id).orElse(null);
			if(productId != null) {
				return ResponseEntity.ok().body(product);
			}
			else {
				return ResponseEntity.notFound().build();
			}
			
			}
		@PutMapping("/products/{id}")
		public ResponseEntity<Product> updateProducts(@PathVariable long id, @RequestBody Product product){
			//return null;
			Product newProduct = productService.updateProduct(id, product);
			if(newProduct != null) {
				return ResponseEntity.ok(newProduct);
			}
			else {
				return ResponseEntity.notFound().build();
			}
			
		}
}




