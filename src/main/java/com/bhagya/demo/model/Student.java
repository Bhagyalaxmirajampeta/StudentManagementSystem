package com.bhagya.demo.model;

public class Student {
	private int id1;
	private String name1;
	private String course1;
	public void student(int id,String name,String course){
		this.id1=id;
		this.name1=name;
		this.course1=course;
	}
public int getid() {
	return id1;
}


public String getName() {
	return name1;
}

public String getCourse() {
	return course1;
}

}
