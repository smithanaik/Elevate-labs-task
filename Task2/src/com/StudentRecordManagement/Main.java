package com.StudentRecordManagement;

import java.util.Scanner;

	public class Main {
		StudentService service=new StudentService();
	
		static boolean ordering=true;
		public static void menu()
		{
		System.out.println("Student Record Management System"+"\n1.Add Student"+"\n2.View Student"+"\n3.Update Student"+"\n4.delete Student"+"\n5.view all the records");
		}

		public static void main(String[] args)
		{
			Scanner sc=new Scanner(System.in);
			StudentService service=new StudentService();
		
		do {
			menu();
			System.out.println("Enter your choice");
			int choice=sc.nextInt();
			
			switch(choice) {
			case 1:
				System.out.println("Add Student");
				service.AddStudent();
				break;
			 case 2:
				 System.out.println("View Student");
				 service.viewStudent();
				 break;
		     case 3:
		    	 System.out.println("Update Student");
		    	 service.UpdateStudent();
		    	 break;
		     case 4:
		    	 System.out.println("Delete Student");
		    	 service.DeleteStudent();
		    	 break;
		     case 5:
		    	 System.out.println("View all the student record");
		    	 service.ViewAllStudent();
		    	 break;
		     default:
            	 System.out.println("please enter valid choice");
		}
		}
		while(ordering);
		}
}