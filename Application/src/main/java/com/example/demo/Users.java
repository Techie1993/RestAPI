package com.example.demo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="user_details")
public class Users {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="uid")
	private Integer uid;
	
	@Column(name="uname")
	private String uname;
	
	@Column(name="ucity")
	private String ucity;
	
	@Column(name="ucomp")
	private String ucomp;
	
	public Users() {
		System.out.println("Defualt");
	}

	public Users(Integer uid, String uname, String ucity, String ucomp) {
		super();
		this.uid = uid;
		this.uname = uname;
		this.ucity = ucity;
		this.ucomp = ucomp;
	}

	public Integer getUid() {
		return uid;
	}

	public void setUid(Integer uid) {
		this.uid = uid;
	}

	public String getUname() {
		return uname;
	}

	public void setUname(String uname) {
		this.uname = uname;
	}

	public String getUcity() {
		return ucity;
	}

	public void setUcity(String ucity) {
		this.ucity = ucity;
	}

	public String getUcomp() {
		return ucomp;
	}

	public void setUcomp(String ucomp) {
		this.ucomp = ucomp;
	}

	@Override
	public String toString() {
		return "Users [uid=" + uid + ", uname=" + uname + ", ucity=" + ucity + ", ucomp=" + ucomp + "]";
	}	
}
