package ArrayListPractice;

import java.util.ArrayList;

public class RemoveElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> list = new ArrayList<>();
		// Adding Integer values
		list.add(2);
		list.add(3);
		list.add(4);
		list.add(5);
		System.out.println(list);
		int element = list.remove(3);
		System.out.println(element);

	}



}
