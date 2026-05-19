package com.StudentRecordManagement;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentService {
	ArrayList<Student> studentlist=new ArrayList<Student>();
	Student student1=new Student(101,"Shital",345);
	Student student2=new Student(102,"Meena",545);
	Student student3=new Student(103,"Rohan",555);
	Student student4=new Student(104,"Rohit",489);
	Student student5=new Student(105,"Max",589);
	
	Scanner sc=new Scanner(System.in);
	boolean found=false;
	int id;
	String name;
	int marks;
	
	public StudentService()
	{
		studentlist.add(student1);
		studentlist.add(student2);
		studentlist.add(student3);
		studentlist.add(student4);
	}
		
//view student based on id
	public void viewStudent(){
		System.out.println("Enter id: ");
		id=sc.nextInt();
		for(Student stu: studentlist) {
			if(stu.getId()==id) {
		System.out.println(stu)	;
	    found=true;
		 }
		}
		if(!false){
			System.out.println("Student with this id is not present");
		}
		}
	
	//update Student
	public void UpdateStudent()
	{
		System.out.println("Enter id: ");
		id=sc.nextInt();
		boolean found=false;
		for(Student stu:studentlist) {
			if(stu.getId()==id){
			System.out.println("Enter marks");
			marks=sc.nextInt();
			stu.setMarks(marks);
			System.out.println("Updated details of students are: ");
			System.out.println(stu);
			found=true;
			}
		}
		if(!found) {
			System.out.println("Student is not present");
		}
		else
		{
			System.out.println("Student details updated successfully");
		}
	}
	
		//delete student record by id
		public void DeleteStudent() {
			System.out.println("Enter id; ");
			id=sc.nextInt();
			boolean found=false;
			Student studelete=null;
			for(Student stu:studentlist)
			{
				if(stu.getId()==id) {
			        studelete=stu;
					found=true;
				}
			}
			if(!found)
			{
				System.out.println("Student is not present");
			}
			else {
				studentlist.remove(studelete);
				System.out.println("Student details deleted successfully");
			}
		}
		
    //add new student record
		public void AddStudent()
		{
			System.out.println("Enter id: ");
			id=sc.nextInt();
			System.out.println("Enter name: ");
			name=sc.next();
			System.out.println("Enter marks: ");
			marks=sc.nextInt();
			
			Student stu=new Student(id,name,marks);
			studentlist.add(stu);
			System.out.println(stu);
			System.out.println("Student details added successfuly");
		}
		
		//view all the student records
		
		public void ViewAllStudent()
		{
			for(Student stu:studentlist) {
			System.out.println(stu);
			
		}
		}
	}
	
