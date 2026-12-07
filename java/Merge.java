// Name: Steve Gray
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Merge {
	public static void main(String[] args) {
		List<Integer> num = Arrays.asList(9,85,1,849,0,27);
		List<String> abc = Arrays.asList("ghi","jkl","mno","abc", "def");
		List<Double> doubles = Arrays.asList(464.651D, 2342D, 2342.223D, 702D, 621.189D);
		System.out.println("Unsorted numbers: \t" + num + "\nUnsorted strings: \t" + abc + "\nUnsorted doubles: \t" + doubles);
		System.out.println("Sorted numbers: \t" + mergeSort(num));
		System.out.println("Smallest number: \t" + smallest(num));
		System.out.println("Sorted strings: \t" + mergeSort(abc));
		System.out.println("Smallest string: \t" + smallest(abc));
		System.out.println("Sorted doubles: \t" + mergeSort(doubles));
		System.out.println("Smallest double: \t" + smallest(doubles));
	}
	public static <E extends Comparable<E>> List<E> mergeSort (List<E> list) {
		// base case
		if (list.size() < 2) return list;
		// partition into two halves, and recurse
		// copy first half of the input list into 'half1', and sort 'half1'
		List<E> half1 = new ArrayList<>();
		for (int i = 0; i < list.size() / 2; i++) half1.add(list.get(i));
		half1 = mergeSort (half1);
		// copy first half of the input list into 'half1', and sort 'half1'
		List<E> half2 = new ArrayList<>(); 
		for (int i = list.size() / 2; i < list.size(); i++) half2.add(list.get(i));
		half2 = mergeSort (half2);
		// merge
		return merge (half1, half2);
	}
	public static <E extends Comparable<E>> List<E> merge (List<E> half1, List<E> half2) {
		List<E> result = new ArrayList<>(); int index1 = 0, index2 = 0;
		// loop until both halves are depleted
		while (index1 < half1.size() || index2 < half2.size()) {
			if (index1 == half1.size()) result.add(half2.get(index2++));
			else if (index2 == half2.size()) result.add(half1.get(index1++));
			else { 
				if (half1.get(index1).compareTo(half2.get(index2)) > 0) result.add(half2.get(index2++));
				else result.add(half1.get(index1++));
			}
		}
		return result;
	}
	public static <E extends Comparable<E>> E smallest(List<E> list) {
		// base case
		if (list.size() < 2) return list.get(0);
		// split & recurse
		List<E> half1 = new ArrayList<>();
		for (int i = 0; i < list.size() / 2; i++) half1.add(list.get(i));
		E smallest1 = smallest(half1);
		List<E> half2 = new ArrayList<>(); 
		for (int i = list.size() / 2; i < list.size(); i++) half2.add(list.get(i));
		E smallest2 = smallest(half2);
		// return smallest
		if (smallest1.compareTo(smallest2) < 0) return smallest1;
		else return smallest2;
	}
}