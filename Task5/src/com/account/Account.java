package com.account;

import java.util.ArrayList;

public class Account {
	long accountNumber;
	String holderName;
	static String bankName = "ICICI";
	double balance;
	private ArrayList<String> transactionHistory;

	public Account(String holderName, double initialBalance, long accountNumber) {
		this.accountNumber = accountNumber;
		this.holderName = holderName;
		this.balance = initialBalance;
		this.transactionHistory = new ArrayList<>();
	}

	public void Deposite(double amount) {
		if (amount > 0) {
			balance = balance + amount;
			transactionHistory.add("Deposited: " + amount + "| New Balance: " + balance);
			System.out.println("Successfully Deposited " + amount);
		} else {
			System.out.println("Deposite amount must be positive");
		}
	}

	public void withDraw(double amount) {
		if (amount > 0 && amount <= balance) {
			balance = balance - amount;
			transactionHistory.add("Withdraw: " + amount + " |New Balance: " + balance);
			System.out.println("Successfully withdraw " + amount);
		} else if (amount > balance) {
			System.out.println("Insuffient balance");
		} else {
			System.out.println("Withdraw amount must be positive");
		}
	}

	public void displayBalance() {
		System.out.println("current balance: " + balance);
	}

	public void displayTransactionHistoy() {
		System.out.println("Transaction History for " + holderName + ":" +"Account Number: "+ accountNumber + ":");
		for (String transaction : transactionHistory) {
			System.out.println(transaction);
		}
	}
}
