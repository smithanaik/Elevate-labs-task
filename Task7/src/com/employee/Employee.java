package com.employee;
import java.sql.*;
import java.util.Scanner;

public class Employee {
	static final String url = "jdbc:mysql://localhost:3306/employee_db";
	static final String username = "root";
	static final String password = "root";

	public static void menu() {
		System.out.println("1.Add Employee\n2.View Employee\n3.Update Employee\n4.Delete Employee\n5.Exit\n");
	}

	public static void main(String[] args) throws Exception {
		int choice;
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection(url, username, password);
		Scanner sc = new Scanner(System.in);
		EmployeeService es = new EmployeeService();

		do {
			System.out.println("Welcome to Employee App");
			menu();
			System.out.println("Enter your choice");
			choice = sc.nextInt();
			switch (choice) {
			case 1:
				es.addEmployee(con, sc);
				break;
			case 2:
				es.viewEmployee(con, sc);
				break;
			case 3:
				es.updateEmployee(con, sc);
				break;
			case 4:
				es.deleteEmployee(con, sc);
				break;
			case 5:
				System.out.println("Thank you for using Employee App");
				break;
			default:
				System.out.println("Invalid choice Try again");
			}
		} while (choice != 5);
	}
}
