package ArrayListPractice;
import java.util.ArrayList;

public class AddElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> list1  = new ArrayList<>();
		ArrayList<String> list2 = new ArrayList<>();
		ArrayList<Boolean> list3 = new ArrayList<>();
        // Adding Integer values
		list1.add(2);
		list1.add(3);
		list1.add(4);
		list1.add(5);
		// Adding String values
        list2.add("Apple");
        list2.add("Banana");
        list2.add("Orange");

        // Adding Boolean values
        list3.add(true);
        list3.add(false);
        list3.add(true);
        list1.add(1, 9);

        // Printing lists
        System.out.println("Integer List: " + list1);
        System.out.println("String List: " + list2);
        System.out.println("Boolean List: " + list3);
        System.out.println(list1);
	}

}
