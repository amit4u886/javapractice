package structural.decorator;

public class App {

	public static void main(String[] args) {

		Beverage b = new Suger(new Milk(new PlainBeverage()));
		
		System.out.println(b.getCost());
		System.out.println(b.getDescription());
		
		//For adding two suggers and two milks
		Beverage b2 = new Suger(new Suger(new Milk(new Milk(new PlainBeverage()))));
		System.out.println(b2.getCost());
		System.out.println(b2.getDescription());
		
	}

}
