package com.example.demo;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

	@Autowired
	private UserService userv;
	
	
	@PostMapping("/user")
	public Users AddUser(@RequestBody Users user) {
		return userv.CreateUser(user);
		
	}
	
	
	@GetMapping("/user/{uid}")
	public ResponseEntity<Object> GetById(@PathVariable int uid){
		  Object user=userv.GetById(uid).orElse(null);
		  if(user!=null) {
			 return  ResponseEntity.ok().body(user);
		  }else {
			 return  ResponseEntity.notFound().build();
		  }
	   }
	
	
	@PutMapping("/user/{uid}")
	public ResponseEntity<Users>UpdateUser(@PathVariable int uid,@RequestBody Users upuser){
		
		Users newuser=userv.UpdateUser(uid, upuser);
		if(newuser!=null) {
			return ResponseEntity.ok().body(newuser);
		}else {
			return ResponseEntity.notFound().build();
		}	
	}
	
	
	
	@DeleteMapping("/user/{uid}")
	public void DeleteById(@PathVariable int uid) {
		userv.DeleteById(uid);
	}
	
	@DeleteMapping
	public void DeleteAll() {
		userv.DeleteAll();
	}
	
	
	
	
	
	
}
