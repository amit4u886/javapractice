package solid.singleResponsibility;

public class Book implements BookHandler {

	private int numOfPages;
	private String authorName;
	private BookPersistance bookPersistance;	
	
	public Book(String authorName, int numOfPages) {
		this.numOfPages = numOfPages;
		this.authorName = authorName;
		this.bookPersistance = new BookPersistance();
	}

	public int getNumOfPages() {
		return numOfPages;
	}

	public void setNumOfPages(int numOfPages) {
		this.numOfPages = numOfPages;
	}

	public String getAuthorName() {
		return authorName;
	}

	public void setAuthorName(String authorName) {
		this.authorName = authorName;
	}

	@Override
	public String toString() {
		return authorName + " - "+ numOfPages;
	}
	
	@Override
	public void save() {
		this.bookPersistance.save(this);
	}
}