package behavirol.nullObjectPattern;

import java.util.ArrayList;
import java.util.List;

public class Database {

	private List<String> customerNames;

	public Database() {
		this.customerNames = new ArrayList<>();
		this.customerNames.add("Daniel1");
		this.customerNames.add("Daniel2");
		this.customerNames.add("Daniel3");
		this.customerNames.add("Daniel4");
	}

	public boolean existCustomer(String name) {
		for(String s : customerNames)
			if(s.equals(name))
				return true;
		return false;
	}
}
