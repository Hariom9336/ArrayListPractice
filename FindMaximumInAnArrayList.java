package ArrayListPractice;

import java.util.ArrayList;

public class FindMaximumInAnArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> list = new ArrayList<>();
		list.add(2);
		list.add(5);
		list.add(9);
		list.add(3);
		list.add(6);
		int max = Integer.MIN_VALUE; // -infinity
		for(int i = 0; i < list.size(); i++) {
			if(list.get(i) > max) { // or max = Math.max(max, list.get(i)); = will give same output
				max = list.get(i);
			}
		}
		System.out.println("Max element: " + max);
	}

}
