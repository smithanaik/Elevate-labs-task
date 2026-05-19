package com.LibraryManagementSystem;

import java.util.ArrayList;
import java.util.List;

public class Library implements IssueBook,ReturnBook {
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<User> users = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public void addUser(User user) {
        users.add(user);
    }
    
    public void displayBooks() {
        System.out.println("Available Books");
        for (Book book : books) {
            String status = book.isIssued() ? "Issued" : "Available";
            System.out.println(book.getTitle() + "  by  " + book.getAuthor() + " (" + status + ")");
        }
    }

	@Override
	public void issueBook(String bookTitle, String userName) {
	        for (Book book : books) {
	            if (book.getTitle().equalsIgnoreCase(bookTitle)) {
	                if (!book.isIssued()) {
	                    book.setIssued(true);
	                    System.out.println(userName + " issued \"" + book.getTitle() + "\".");
	                } else {
	                    System.out.println("This book is already issued.");
	                }
	                return;
	            }
	        }
	        System.out.println("Book not found.");
	    }
	
		@Override
	  public void returnBook(String bookTitle, String userName) {
	        for (Book book : books) {
	            if (book.getTitle().equalsIgnoreCase(bookTitle)) {
	                if (book.isIssued()) {
	                    book.setIssued(false);
	                    System.out.println(userName + " returned \"" + book.getTitle() + "\".");
	                } else {
	                    System.out.println("This book was not issued.");
	                }
	                return;
	            }
	        }
	        System.out.println("Book not found.");
	    }
	}
	
		


	
	

	

