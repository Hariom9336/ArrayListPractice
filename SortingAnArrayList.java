package ArrayListPractice;

import java.util.ArrayList;
import java.util.Collections;

public class SortingAnArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> list = new ArrayList<>();
		list.add(2);
		list.add(5);
		list.add(9);
		list.add(3);
		list.add(6);
		System.out.println(list);
		Collections.sort(list); // ascending order
		System.out.println(list);
		// descending order
		Collections.sort(list, Collections.reverseOrder()); // Comparator - inbuilt function logic 
		System.out.println(list);

	}

}
