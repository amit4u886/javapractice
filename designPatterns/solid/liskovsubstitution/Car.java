package solid.liskovsubstitution;

public class Car implements NormalVechil {

	@Override
	public void speed() {
		System.out.println("Speed a car...");		
	}

	@Override
	public void addFuel() {
		System.out.println("Add a fuel...");		
	}

}
