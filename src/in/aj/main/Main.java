package in.aj.main;

import java.util.Scanner;

import in.aj.book.Book;
import in.aj.library.Library;

public class Main {
  public static void main(String[] args) {
	Library myLibrary = new Library();
	Scanner sc = new Scanner(System.in);
	int choice;
	myLibrary.addBook(new Book("Java Programming","Hiber schidet","En23cs301021",true));
	myLibrary.addBook(new Book("Web Programming","Rkesh Pandit","En23cs301022",true));
	myLibrary.addBook(new Book("Operating System","Galvin","En23cs301023",true));
	myLibrary.addBook(new Book("Computer Networks","Tanenbaum","En23cs301024",true));
	do
	{
		System.out.println("Library Management System menu:");
		System.out.println("1. Issue a book");
		System.out.println("2. Return a book");
		System.out.println("3. Exit");
		System.out.println("Enter your choice");
		choice = sc.nextInt();
		switch (choice) {
		case 1: {
			System.out.println("Enter isbn number");
			String isbn = sc.next();
			boolean status = myLibrary.issueBook(isbn);
			if(status)
			 System.out.println("Book issued successfully");
			else
				System.out.println("Book issue failed");
			break;
		}
		case 2:
			System.out.println("Enter ISBN of book");
			String isbn = sc.next();
			boolean status = myLibrary.returnBook(isbn);
		   break;
		case 3:
			System.out.println("Exiting Library Management System Thank You");
			break;
		default:
			throw new IllegalArgumentException("Unexpected value: " + choice);
		}
	}while(choice!=3);
}
}
