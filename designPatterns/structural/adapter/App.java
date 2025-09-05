package structural.adapter;

public class App {

	public static void main(String[] args) {
		Vechile bus = new Bus();
		Vechile car = new Car();
		Vechile bicycle = new BicycleAdapter(new Bicycle());
		
		bus.accelerate();
		car.accelerate();
		bicycle.accelerate();
	}

}
