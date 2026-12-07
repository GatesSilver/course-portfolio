// Steve Gray

import java.util.Arrays;

public class Insertion {
	public static void insertionSort(int[] sortable) {
		// For each element except the first, which is considered "already sorted."
	    for (int i = 1; i < sortable.length; i++) { 
	        // Make a copy/key value.
	    	int key = sortable[i]; 
	    	// Make an index 1 smaller than i.
	        int j = i - 1;
	        // If j is an index within the array, and the element is greater than our key,
	        while (j >= 0 && sortable[j] > key) {
	        	// Shift the element to the right. 
	            sortable[j + 1] = sortable[j];
	            // And proceed to the next element.
	            j--;
	        }
	        // Place our key.
	        sortable[j + 1] = key; 
	    }
	}
	public static void main(String[] args) {
		// New integer array, 50 elements.
		int[] sortable = new int[50];
		// Fill it with 50 random numbers.
		for (int i = 0; i < 50; i++) {
			sortable[i] = (int) (Math.random() * 100);
		}
		// Make a copy of the array for comparing two sort methods.
		int[] sortableCopy = Arrays.copyOf(sortable, 50);
		// Print the array as-is, before sorting.
		System.out.println("Before sorting...");
		for (int i : sortable) System.out.print(i + " ");
		// Call the insertionSort() method to sort the array.
		insertionSort(sortable);
		// Print the newly-sorted elements of the array.
		System.out.println("\n\nAfter sorting via insertionSort()...");
		for (int i : sortable) System.out.print(i + " ");
		// Compare our sort method against the Java API's sort method to confirm it's working OK.
		Arrays.sort(sortableCopy);
		System.out.println("\n\nAgainst Java API's Arrays.sort()...");
		for (int i : sortableCopy) System.out.print(i + " ");
		// Confirm the arrays are equal.
		System.out.println(Arrays.equals(sortable, sortableCopy) ? "\n✅ insertionSort() matches the API's sort() method!" : "The test case failed.");
		// New integer array, descending elements.
		int[] testArray = { 5, 4, 3, 2, 1, 0 };
		// Copy for Arrays.sort() check.
		int[] testArrayCopy = { 5, 4, 3, 2, 1, 0 };
		// Print before sorting.
		System.out.println("\n\nTest 2:\nBefore sorting:\t\t" + Arrays.toString(testArray));
		// Sort via each method.
		insertionSort(testArray);
		Arrays.sort(testArrayCopy);
		// Print results.
		System.out.println("insertionSort():\t" + Arrays.toString(testArray) + "\nAPI sort:\t\t" + Arrays.toString(testArrayCopy));
		System.out.println(Arrays.equals(testArray, testArrayCopy) ? "✅ insertionSort() matches the API's sort() method!" : "The test case failed.");
	}
}
