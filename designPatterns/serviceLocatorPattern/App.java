package serviceLocatorPattern;

public class App {

	public static void main(String[] args) {

		Service s = ServiceLocator.getService("databaseService");
		s.execute();
		
		s = ServiceLocator.getService("messagingService");
		s.execute();
	}

}
