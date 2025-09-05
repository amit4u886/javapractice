package behavirol.template;

public class InsertionSort extends Algorithm {

	private int[] numbers;
	
	public InsertionSort(int[] numbers) {
		this.numbers = numbers;
	}
	
	@Override
	public void initialize() {
		System.out.println("Initializing Insertionn sort..");
	}

	@Override
	public void sorting() {
		int tmp;
		int j;
		
		for(int i=1; i<this.numbers.length; i++) {
			tmp =  this.numbers[i];
			j = i;
			
			while(j>0 && numbers[j-1]>tmp) {
				numbers[j] = numbers[j-1];
				j=j-1;
			}
			numbers[j] = tmp;
		}
	}

	@Override
	public void printResult() {
		for(int i=0; i<numbers.length; i++)
			System.out.print(numbers[i]+" ");
		System.out.println();
	}
	
}
