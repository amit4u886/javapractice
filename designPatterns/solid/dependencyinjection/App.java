package solid.dependencyinjection;

public class App {

	public static void main(String[] args) {

		DatabaseHandler databaseHandler = new DatabaseHandler(new MySQLDatabase());
		databaseHandler.connect();
		databaseHandler.disconnect();
		
		DatabaseHandler databaseHandler1 = new DatabaseHandler(new OracleDatabase());
		databaseHandler1.connect();
		databaseHandler1.disconnect();
	}

}
