package structural.adapter;

public class BicycleAdapter implements Vechile {

	private Bicycle bicycle;
	
	public BicycleAdapter(Bicycle bicycle) {
		this.bicycle = bicycle;
	}
	
	@Override
	public void accelerate() {
		this.bicycle.go();
	}

}
