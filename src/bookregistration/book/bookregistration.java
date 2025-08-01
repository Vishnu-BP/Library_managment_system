package bookregistration.book;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class bookregistration {
	private HashMap<String, book> bk = new HashMap<String, book>();
    
	void addbook()
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the ISBN");
		String isbn = sc.next();
		System.out.println("Enter the Author");
		String author = sc.next();
		System.out.println("Enter the Title");
		String title = sc.next();
		System.out.println("Enter the Year");
		String year = sc.next();
		book b = new book(isbn, author, title, year);
		if(!bk.containsKey(isbn)) {
			
			bk.put(isbn, b);
		}
		else
		{
			System.out.println("Book already exists");
		}
		
	}
	
	void removebook(String isbn)
	{
		if(bk.containsKey(isbn)) {
			bk.remove(isbn);
			System.out.println("Book is removed");
		}
		else {
			System.out.println("No book found");
		}
		
	}
	
	book search(String isbn) {
		
		return bk.get(isbn);
	}
	
	void printall() {
		
		
		System.out.println(this.bk);
	}
}
