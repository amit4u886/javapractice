package solid.liskovsubstitution;

public class ElectricCar implements ElectircVechile{

	@Override
	public void speed() {
		System.out.println("Electric car speed...");		
	}

	@Override
	public void chargeBattery() {
		System.out.println("Charge the battery..");		
	}

}
