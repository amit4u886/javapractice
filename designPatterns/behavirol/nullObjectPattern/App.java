package behavirol.nullObjectPattern;

public class App {

	public static void main(String[] args) {
		CustomerFactory customerFactory = new CustomerFactory();
		
		System.out.println(customerFactory.getCustomer("Daniel5").getCustomer());
	}

}
