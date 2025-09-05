package solid.singleResponsibility;

public class BookPersistance {
	
	public void save(Book book) {
		System.out.println(book.getAuthorName()+" - "+book.getNumOfPages());
	}
}
