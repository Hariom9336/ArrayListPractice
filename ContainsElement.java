package ArrayListPractice;

import java.util.ArrayList;

public class ContainsElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> list = new ArrayList<>();
		list.add(2);
		list.add(3);
		list.add(4);
		list.add(5);
		System.out.println(list);
		System.out.println(list.contains(11));
		System.out.println(list.contains(5));
	}

}
