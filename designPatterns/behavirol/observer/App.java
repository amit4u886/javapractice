package behavirol.observer;

public class App {

	public static void main(String[] args) {

		WeatherStation station = new WeatherStation();
		WeatherObserver1 weatherObserver1 = new WeatherObserver1(station);
		WeatherObserver2 weatherObserver2 = new WeatherObserver2(station);

		station.setHumidity(100);
		station.setPressure(200);
		station.setTemperature(300);

		weatherObserver1.showData();
		weatherObserver2.showData();
	}
}
