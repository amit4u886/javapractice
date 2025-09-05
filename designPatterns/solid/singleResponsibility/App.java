package solid.singleResponsibility;

public class App {

	public static void main(String[] args) {

		BookHandler book1 = new Book("Albert Camus", 120);
		book1.save();
	}

}
