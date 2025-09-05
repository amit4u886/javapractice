package solid.dependencyinjection;

public class OracleDatabase implements Database {
	
	@Override
	public void connect() {
		System.out.println("Connected with Oracle database.");
	}
	
	@Override
	public void disconnect() {
		System.out.println("Disconnected with Oracle database");
	}

}
