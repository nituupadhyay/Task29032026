package task29032026;

public class Library {
	public Book[] book;
	
	Book book1 = new Book();
	
	public Library() {
		super();
	}

	public Library(Book[] books) {
		super();
		this.book = books;
	}
	
	public Book addBook(Book books)  {
		if(books != null) {
			return books;
		}
		return books;
	}
	
	public Book replaceBook(Book books) {
		books.setBookID(4);
		System.out.println("Your bookId " +books+ "has been replaced - "+books.getBookID());
		return books;
	}
	
	public Book displayBook(Book books) {
		System.out.println("--- Book Details ---");
        System.out.println("Title: " + books.getTitle());
        System.out.println("Author: " + books.getAuthor());
        System.out.println("bookID: " + books.getBookID());
        System.out.println("Available: " + (books.isAvailable()? "Yes" : "No"));
		return books;
	}
}
