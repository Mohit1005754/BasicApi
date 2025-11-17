package com.springboot.api.service;

import java.util.List;
import java.util.Optional;

import com.springboot.api.entity.Users;

public interface UsersService {
	public Users addUsers(Users users);
	public List<Users> getallUsers();
	public Optional<Users> getUserId(int id);
	public Users updateUsers(int id, Users users);
	public void deleteUsers(int id);
	//public Users deleteUsers(int id);
	

}
