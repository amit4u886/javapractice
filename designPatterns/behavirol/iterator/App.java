package behavirol.iterator;

public class App {

	public static void main(String...strings ) {
		NameRepository nameRepository = new NameRepository();
		for(Iterator itr = nameRepository.getIterator();itr.hasNext();) {
			String name = (String)itr.next();
			System.out.println(name);
		}
	}
}
