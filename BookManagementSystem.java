package task29032026;

public class BookManagementSystem {

		public static void main(String[] args) {
			// TODO Auto-generated method stub
			Library library = new Library();
			
			
			Book book1 = new Book(1,"Physics","ABCD",true);
			Book book2 = new Book(2,"Chemistry","Dr.XYZ",false);
			Book book3= new Book(3,"Biology","Dr.XYZ",true);
			
			library.addBook(book1);
			library.addBook(book2);
			library.addBook(book3);
			
			//System.out.println("book1 -"+ book1 +"book2 -"+ book2 +"book3 -"+ book3);
			System.out.println();
			library.displayBook(book1);
			System.out.println();
			library.displayBook(book2);
			System.out.println();
			library.displayBook(book3);
			System.out.println();
			library.replaceBook(book1);
			
			library.displayBook(book1);
			System.out.println();
			library.displayBook(book2);
			System.out.println();
			library.displayBook(book3);
		
	}

}
