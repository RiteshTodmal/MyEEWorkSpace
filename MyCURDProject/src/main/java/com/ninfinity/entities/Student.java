package com.ninfinity.entities;

public class Student {
	private int id;
	private String firstName;
	private String lastName;
	private String city;
	private String email;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public Student(int id, String firstName, String lastName, String city, String email) {
		super();
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.city = city;
		this.email = email;
	}
	public Student(String firstName, String lastName, String city, String email) {
		super();
		this.firstName = firstName;
		this.lastName = lastName;
		this.city = city;
		this.email = email;
	}
	public Student() {
		super();
	}

	

}
