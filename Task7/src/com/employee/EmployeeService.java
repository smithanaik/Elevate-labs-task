package com.employee;
import java.sql.*;
import java.util.Scanner;

public class EmployeeService {

	public static void addEmployee(Connection con, Scanner sc) throws SQLException {
		System.out.println("Enter id");
		int empid = sc.nextInt();
		System.out.println("Enter name");
		String empname = sc.next();
		System.out.println("Enter department");
		String empdpt = sc.next();
		System.out.println("Enter salay");
		double empsalary = sc.nextDouble();

		String query = "Insert into employee(empid,empname,empdpt,empsalary) values(?,?,?,?)";
		PreparedStatement ps = con.prepareStatement(query);
		ps.setInt(1, empid);
		ps.setString(2, empname);
		ps.setString(3, empdpt);
		ps.setDouble(4, empsalary);
		ps.executeUpdate();
		System.out.println("Employee added successfully");
	}

	public static void viewEmployee(Connection con, Scanner sc) throws SQLException {
		String query = "select*from employee";
		PreparedStatement ps = con.prepareStatement(query);
		ResultSet rs = ps.executeQuery();
		while (rs.next()) {
			System.out.println("empid:" + rs.getInt("empid") + " " + "empname: " + rs.getString("empname") + " "
					+ "empdept: " + rs.getString("empdpt") + " " + "empsalary: " + rs.getDouble("empsalary"));
		}
	}

	public static void updateEmployee(Connection con, Scanner sc) throws SQLException {
		System.out.println("Enter id to update");
		int empid = sc.nextInt();
		System.out.println("Enter new name");
		String empname = sc.next();
		System.out.println("Enter new department");
		String empdpt = sc.next();
		System.out.println("Enter new salary");
		double empsalary = sc.nextDouble();

		String query = "update employee set empname=?,empdpt=?,empsalary=? where empid=?";
		PreparedStatement ps = con.prepareStatement(query);
		ps.setString(1, empname);
		ps.setString(2, empdpt);
		ps.setDouble(3, empsalary);
		ps.setInt(4, empid);
		ps.executeUpdate();
		System.out.println("Employee updated successfully");
	}

	public static void deleteEmployee(Connection con, Scanner sc) throws SQLException {
		System.out.println("Enter id");
		int empid = sc.nextInt();
		String query = "delete from employee where empid=?";
		PreparedStatement ps = con.prepareStatement(query);
		ps.setInt(1, empid);
		ps.executeUpdate();
		System.out.println("employee record deleted successfully");
	}
}
