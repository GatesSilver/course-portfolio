// Name: Steve Gray

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LSBS {

	public static void main(String[] args) {
		List<Integer> someList = new ArrayList<>(); // Create Integer list, add data, sort list
		someList.add(44);
		someList.add(64);
		someList.add(4);
		someList.add(635);
		someList.add(12);
		someList.add(8);
		Collections.sort(someList);
		List<String> stringList = new ArrayList<>(); // Create String list, add data, sort list
		stringList.add("binary");
		stringList.add("search");
		stringList.add("code");
		stringList.add("test");
		stringList.add("list");
		stringList.add("strings");
		Collections.sort(stringList);
		
		for (Integer i : someList) { // For each element, print its index and the list.
			System.out.println(someList);
			System.out.println("Index of " + i + ": " + binarySearch(someList, i));
		}
		
		for (String s : stringList) { // For each element, print its index and the list.
			System.out.println(stringList);
			System.out.println("Index of " + s + ": " + binarySearch(stringList, s));
		}
	}
	// Takes list and search item, returns its index
	private static <E extends Comparable<E>> int binarySearch(List<E> list, E data) {
		if (list.isEmpty()) return -1;
		int U = list.size() - 1;
		int L = 0;

		while (U != L) {
			int M = (U + L) / 2;
			E midData = list.get(M);
			int compareResult = midData.compareTo(data);

			if (compareResult == 0) return M; 
			if (compareResult > 0)	U = M;
			else L = M;
			if (U == L + 1) {
				if (list.get(U).equals(data)) return U; 
				if (list.get(L).equals(data)) return L; 
				break;
			}
		}
		if (list.get(U).compareTo(data) != 0) return -1;
		return U;
	}
}