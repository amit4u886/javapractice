package solid.dependencyinjection;

public class MySQLDatabase implements Database {
	
	@Override
	public void connect() {
		System.out.println("Connected with MySQL.");
	}
	
	@Override
	public void disconnect() {
		System.out.println("Disconnected with MySQL");
	}

}
