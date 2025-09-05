package behavirol.observer;

public class WeatherObserver1 implements Observer,DataPresernter {
	private int temperature;
	private int pressure;
	private int humidity;
	private Subject subject;
	
	public WeatherObserver1(Subject subject) {
		this.subject = subject;
		this.subject.addObserver(this);
	}

	@Override
	public void update(int pressure, int temperature, int humidity) {
		this.temperature = temperature;
		this.pressure = pressure;
		this.humidity = humidity;
	}

	@Override
	public void showData() {
		System.out.println("Observer 1 details: Temperature = "+temperature+", Pressure = "+pressure+", Humidity = "+humidity);
	}
}
