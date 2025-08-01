package bookregistration.book;

import java.util.Scanner;

public class Library {
	public static void main(String[] args) {
		
	bookregistration lib = new bookregistration();
	Scanner sc = new Scanner(System.in);
	while(true)
	{
		System.out.println("\n 1. Add Book");
		System.out.println("\n 2. Remove Book");
		System.out.println("\n 3. Search Book");
		System.out.println("\n 4. Display Book");
		System.out.println("\n 5. Exit Book");
		System.out.println("\n Enter your choice");
		int ch = sc.nextInt();
		switch(ch)
		{
		
		case 1: 
		{       
			lib.addbook();
			break;
		}
		
		case 2: 
		{
			System.out.println("Enter the ISBN to delete");
			String isbn = sc.next();
			lib.removebook(isbn);
			break;
		}
		
		case 3: 
		{
			System.out.println("Enter the ISBN to search");
			String isbn = sc.next();
			book b=lib.search(isbn);
			if(b!=null) 
			{
				System.out.println(b);
			}
			else 
			{
				System.out.println("Not found");
			}
			break;
		}
		
		case 4:
		{
			lib.printall();
			break;
		}
		
		case 5: 
		{
			System.exit(0);
			sc.close();
			break;
		}
		default:
			throw new IllegalArgumentException("Unexpected input");
		}
		
	}
	
	}

}

