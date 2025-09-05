package behavirol.command;

import javax.xml.crypto.AlgorithmMethod;

public class App {

	public static void main(String[] args) {

		//Invoker
		Switcher switcher = new Switcher();
		
		//Receiver
		Light light = new Light();
		
		//Create commands and pass the receiver in it.
		TurnedOnCommand onCommand = new TurnedOnCommand(light);
		TurnedOffCommand offCommand = new TurnedOffCommand(light);
		
		//Register command with invoker
		switcher.addCommand(onCommand);
		switcher.addCommand(offCommand);
		
		switcher.executeCommand();
		
		final Algorithm algorithm = new Algorithm();

		Thread t1 = new Thread(new Runnable() {
			@Override
			public void run() {
				algorithm.producer();
			}
		});
		
		Thread t2 = new Thread(new Runnable() {
			
			@Override
			public void run() {
				algorithm.consume();
			}
		});
		
		t1.start();
		t2.start();
	}

}
