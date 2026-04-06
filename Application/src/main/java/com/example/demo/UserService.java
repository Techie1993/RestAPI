package com.example.demo;

import java.util.Optional;

public interface UserService {

	public Users CreateUser(Users user);
	
	public Optional GetById(int uid);
	
	public Users UpdateUser(int uid,Users newuser);
	
	public void DeleteById(int uid);
	
	public void DeleteAll();
	
	
	
	
}
