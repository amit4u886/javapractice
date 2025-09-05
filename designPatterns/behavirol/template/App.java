package behavirol.template;

public class App {

	public static void main(String[] args) {
		int[] numbers = {1,5,3,8,2,-2,10};
		
		System.out.println("Bubble sort output: ");
		Algorithm bubbleSort = new BubbleSort(numbers);
		bubbleSort.sort();
		
		System.out.println("Insertion sort output: ");
		Algorithm insertionSort = new InsertionSort(numbers);
		insertionSort.sort();
	}

}
