package com.noteApp;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;
import java.io.BufferedReader;

public class AppService {

	public static void createFile(String filePath) {
		File file = new File(filePath);
		try {
			if (file.createNewFile()) {
				System.out.println("File created: " + file.getName());
			} else {
				System.out.println("File is already exists");
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public static void writeNote(String filePath) {
		try {
			FileWriter fw = new FileWriter(filePath);
			fw.write(
					"I have successfully implemented the core features using Java File I/O, including writing and reading notes from a file.");
			fw.close();
			System.out.println("Sucessfully wrote the note");
		} catch (IOException e) {
			System.out.println("an error occured");
		}
	}

	public static void readNote(String filePath) {
		try {
			BufferedReader br = new BufferedReader(new FileReader(filePath));
			String data;

			System.out.println("Reading note from file:");
			while ((data = br.readLine()) != null) {
				System.out.println(data);
			}
			br.close();
		} catch (IOException e) {
			System.out.println("An error occurred while reading the file.");
		}
	}
}
