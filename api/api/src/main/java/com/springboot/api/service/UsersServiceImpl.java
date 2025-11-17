package com.springboot.api.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.api.dao.UsersDao;
//import com.springboot.api.entity.Courses;
import com.springboot.api.entity.Users;
@Service
public class UsersServiceImpl implements UsersService {
	
	@Autowired
	private UsersDao usersDao;

	@Override
	public Users addUsers(Users users) {
		//usersDao.save(Users);
		// TODO Auto-generated method stub
		return usersDao.save(users);
	}

	@Override
	public List<Users> getallUsers() {
		
		return usersDao.findAll();
	}

	@Override
	public Optional<Users> getUserId(int id) {
		return usersDao.findById(id);
		// TODO Auto-generated method stub
		//return null;
	}

	@Override
	public Users updateUsers(int id, Users users) {
		
		Users userData =  usersDao.findById(id).orElse(null);
		if(userData != null)
		{
			return usersDao.save(users);
		}
		else
		{
			throw new RuntimeException("User not found with id : "+id);
		}
	}

	@Override
	public void deleteUsers(int id) {
		//Users deleteUsers = usersDao.findById(id).orElse(null);
		
		
		// TODO Auto-generated method stub
//		if(deleteUsers != null) {
//			return usersDao.save(users);
//		
		// usersDao.deleteById(id);
		//return usersDao.deleteById(id);
		Users entity = usersDao.findById(id).orElseThrow(() -> new RuntimeException("users not found with id: " + id));
		usersDao.delete(entity);
	}
	
	

}

