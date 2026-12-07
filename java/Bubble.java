// Name: Steve Gray
import static java.lang.System.out;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Bubble {
	public static void main(String[] args) {
		List<Integer> list = new ArrayList<>();
		for (int i = 0; i < 10; i++)
			list.add((int) (Math.random() * 20 + 1));
		out.println("Before sorting: " + list);
		bubbleSort (list);
		out.println("After sorting: " + list);

		List<String> names = new ArrayList<>();
		names.add("Samantha");
		names.add("Jon");
		names.add("Pierre");
		names.add("Chris");

		out.println("Names before sorting: "+names);
		bubbleSort(names);
		out.println("Names after sorting: "+names);

		List<Float> floats = new ArrayList<Float>();
		floats.add(3.14f);
		floats.add(2.7f);
		floats.add(11.11f);
		floats.add(-10000f);
		out.println("Floats before sorting: " + floats);
		bubbleSort(floats);
		out.println("Floats after sorting: "+floats);
	}
	public static <E extends Comparable<E>> void bubbleSort (List<E> list) {
		// Track swap occurrence
		boolean swapOccurred = false;
		// Outer loop
		for (int counter1 = 0; counter1<list.size(); counter1++) {
			// Inner loop
			for (int counter2 = 0; counter2< list.size() - counter1 - 1; counter2++) {
				// if we see 2 elements that are out of order, reverse them
				if (list.get(counter2).compareTo(list.get(counter2 + 1)) > 0) {
					E temp = list.get(counter2);
					list.set(counter2, list.get(counter2 + 1));
					list.set(counter2 + 1, temp);
					// A swap occurred
					swapOccurred = true;
				}
			}
			// Break if a swap did not occur.
			if (!swapOccurred) {
				System.out.print("(Broke loop) ");
				break;
			}
			// Require another swap
			swapOccurred = false;
		}
	}
}