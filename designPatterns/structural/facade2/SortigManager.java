package structural.facade2;

public class SortigManager {

	private BubbleSort bubbleSort;
	private Mergesort mergesort;
	private Quicksort quicksort;
	
	public SortigManager() {
		this.bubbleSort = new BubbleSort();
		this.mergesort = new Mergesort();
		this.quicksort = new Quicksort();
	}
	
	public void doBubbleSort() {
		this.bubbleSort.sort();
	}
	
	public void doMergeSort() {
		this.mergesort.sort();
	}
	
	public void doQuickSort() {
		this.quicksort.sort();
	}
}
