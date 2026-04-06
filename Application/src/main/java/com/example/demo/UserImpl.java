package com.example.demo;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserImpl implements UserService {

	@Autowired
	private UserRepo urepo;
	
	
	@Override
	public Users CreateUser(Users user) {
		
		return urepo.save(user);
	}

	@Override
	public Optional<Users> GetById(int uid) {
		return urepo.findById(uid);
	}

	@Override
	public Users UpdateUser(int uid, Users newuser) {
		
		Optional<Users> updated=urepo.findById(uid);
		if(updated!=null) {
			urepo.save(newuser);
		}else {
			System.out.println("User Not Found:"+uid);
		}
		return newuser;	
	}

	@Override
	public void DeleteById(int uid) {
		urepo.deleteById(uid);
		
	}

	@Override
	public void DeleteAll() {
		urepo.deleteAll();
		
	}
}
