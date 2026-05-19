package com.noteApp;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Main {

	static boolean order = true;
	static String filePath = "C:\\ELEVATE Lab\\task4";

	public static void menu() {
		System.out.println("1.Write note\n" + "2.read note\n" + "3.exit");
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		AppService app = new AppService();

		do {
			System.out.println("WELCOME TO NOTEAPP");
			menu();
			System.out.println("Enter your choice");
			int choice = sc.nextInt();

			switch (choice) {
			case 1:
				app.writeNote(filePath);
				break;
			case 2:
				app.readNote(filePath);
				break;
			case 3:
				System.out.println("Exit");
				break;

			default:

			}
		} while (order);
	}
}