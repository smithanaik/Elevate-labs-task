package com.account;

import java.util.Scanner;

public class Main {

	public static void menu() {
		System.out.println(
				"1.Deposit\n" + "2.Witdraw\n" + "3.View Balance\n" + "4.View Transaction History\n" + "5.Exit");
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("WELCOME TO ICICI BANK");
		System.out.println("Enter account holder name");
		String name = sc.nextLine();
		System.out.println("Enter account number");
		long accountNumber = sc.nextLong();
		System.out.println("Enter initial balance");
		double balance = sc.nextDouble();

		Account account = new Account(name, balance, accountNumber);
		int choice;
		do {
			menu();
			System.out.println("Enter your choice");
			choice = sc.nextInt();

			switch (choice) {
			case 1:
				System.out.println("Enter deposite amount: ");
				double depositeAmount = sc.nextDouble();
				account.Deposite(depositeAmount);
				break;
			case 2:
				System.out.println("Enter withdraw amount; ");
				double withdrawAmount = sc.nextDouble();
				account.withDraw(withdrawAmount);
				break;
			case 3:
				account.displayBalance();
				break;
			case 4:
				account.displayTransactionHistoy();
				break;
			case 5:
				System.out.println("Thank you for using ICICI BANK");
				break;
			default:
				System.out.println("Invalid choice Try again");
			}
		} while (choice != 5);
		sc.close();
	}
}
