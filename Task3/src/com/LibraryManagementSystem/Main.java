package com.LibraryManagementSystem;

import java.util.Scanner;

public class Main {
    static boolean order=true;
    
    public static void libraryMenu()
    {
 	   System.out.println("1.Display Books\n"+"2.Issue Book\n"+"3.Return Book\n"+"4.Exit");
    }
    
	public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
  
    Library library=new Library();
    library.addBook(new Book("JAVA","J.A.V.A"));
    library.addBook(new Book("SQL","S.Q.L"));
    library.addBook(new Book("Spring","sp"));
    library.addBook(new Book("Python","py"));
    
    System.out.print("Enter your name: ");
    String userName = sc.nextLine();
    User user = new User(userName);
    library.addUser(user);

    do {
    	System.out.println("Welcome To Library");
    	libraryMenu();
    	System.out.println("Enter your choice");
    	int choice=sc.nextInt();
    	
    	switch(choice) {
    	case 1:
    		library.displayBooks();
    		break;
    	case 2:
    		System.out.println("Enter book title to issue");
    		String issueTitle=sc.next();
    		library.issueBook(issueTitle,user.getName());
    		break;
    	case 3:
    		System.out.println("Enter book title to return");
    		String returntitle=sc.next();
    		library.returnBook(returntitle,user.getName());
    		break;
    	case 4:
    		System.out.println("Exit");
    		break;
    	default:
    		System.out.println("Invaild option");
    		
    	}
    }
    while(order);
    }
}
