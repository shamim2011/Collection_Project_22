package SortObject;
import java.util.*;
public class Program_1 {

	public static void main(String[] args) {
		ArrayList al=new ArrayList();
		al.add(10);
		al.add(30);
		al.add(40);
		al.add(50);
		al.add(20);
		System.out.println(al);   // [10, 30, 40, 50, 20]
		
		// For sorting we use Collections.sort(al) method
		Collections.sort(al);
		System.out.println(al);   ///  [10, 20, 30, 40, 50]
	}

}
