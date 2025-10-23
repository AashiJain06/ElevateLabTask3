package in.aj.library;

import java.util.ArrayList;
import java.util.List;

import in.aj.book.Book;
import in.aj.user.User;

public class Library {
  List<Book> books;
  List<User> users;
  public Library()
  {
	  books = new ArrayList<>();
	  users = new ArrayList<>();
  }
  public void addBook(Book book)
  {
	  books.add(book);
  }
  public void addUser(User user)
  {
	  users.add(user);
  }
  public Book findBookByIsbn(String isbn)
  {
	  for(Book findBook :books)
	  {
		  if(findBook.getIsbn().equals(isbn))
			  return findBook;
		 
	  }
	  return null;
  }
  public boolean issueBook(String isbn)
  {
	  Book book = findBookByIsbn(isbn);
	  if(book!=null && book.isAvailable())
	  {
		  book.setAvailable(false);
		  System.out.println("Book with title "+book.getTitle()+" has been issued");
		  return true;	  
	  }
	  else if(book!=null && !book.isAvailable())
	  {
		  System.out.println("Book with tile "+book.getTitle()+" is currently not available");
		  return false;
	  }
	  else
	  {
		  System.out.println("Book with ISBN "+isbn+" not found");
		  return false;
	  }
  }
  public boolean returnBook(String isbn)
  {
	  Book book = findBookByIsbn(isbn);
	  if(book !=null && !book.isAvailable())
	  {
		 book.setAvailable(true); 
		 System.out.println("Book "+book.getTitle()+" has been returned");
		 return true;
	  }
	  else if(book!=null && book.isAvailable())
	  {
		  System.out.println("Book "+book.getTitle()+" was not issued");
		  return false;
	  }
	  else
	  {
		  System.out.println("Book with ISBN "+isbn+" not found");
		  return false;
	  }
  }
}
