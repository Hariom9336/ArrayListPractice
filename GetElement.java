package ArrayListPractice;
import java.util.ArrayList;
public class GetElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> list = new ArrayList<>();
		// Adding Integer values
		list.add(2);
		list.add(3);
		list.add(4);
		list.add(5);
		System.out.println(list);
		int element = list.get(2);
		System.out.println(element);
	}

}
