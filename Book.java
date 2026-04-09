public class Book {

	private String title;
	private boolean isBorrowed = false;
	
	public Book(String bookTitle) {
	title = bookTitle;
	isBorrowed = false;
		
	}
	
	public void borrowBook() {
	if (!isBorrowed) {
		System.out.println( title + "is already borrowed.");
		}
	}
	
	public void returnBook() {
	 isBorrowed = false;
	System.out.println("You've returned " + title + ".");
	}
	public String getTitle() {
		return title;
	}
	
	public boolean isBorrowed() {
		return borrowed;
	}
}
