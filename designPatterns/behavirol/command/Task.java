package behavirol.command;

public class Task {
	
	private int id;
	
	public Task(int id) {
		this.id = id;
	}
	
	public void solvePoblem() {
		System.out.println("Solving the problem with Id: "+id);
	}
}
