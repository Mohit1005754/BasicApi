package com.springboot.api.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springboot.api.entity.Users;

public interface UsersDao extends JpaRepository<Users,Integer>{

}
