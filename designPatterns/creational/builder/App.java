package creational.builder;

public class App {

	public static void main(String[] args) {
		Person obj = new Person.Builder("Amit", "xyz@gmail.com").setAge(33).setAddress("Bihar").setNameOfMother("Vina kumari").build();
		System.out.println(obj);
	}

}
