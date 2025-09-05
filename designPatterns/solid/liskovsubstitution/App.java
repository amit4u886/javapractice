package solid.liskovsubstitution;

public class App {

	public static void main(String[] args) {
		NormalVechil car = new Car();
		ElectircVechile electricCar = new ElectricCar();
		
		car.speed();
		car.addFuel();
		electricCar.speed();
		electricCar.chargeBattery();
	}

}
