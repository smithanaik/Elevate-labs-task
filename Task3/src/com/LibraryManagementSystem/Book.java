package com.LibraryManagementSystem;

public class Book {
	private String author;
	private String title;
	private boolean isIssued;
	
	public Book(String title ,String author) {
		super();
		this.author=author;
		this.title = title;
		this.isIssued = false;
	}

	public String getAuthor() {
		return author;
	}

	public void setId(String author) {
		this.author = author;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public boolean isIssued() {
		return isIssued;
	}

	public void setIssued(boolean isIssued) {
		this.isIssued = isIssued;
	}

	@Override
	public String toString() {
		return "Book [author=" + author + ", title=" + title + "isIssued=" + isIssued + "]";
	}

	
}
