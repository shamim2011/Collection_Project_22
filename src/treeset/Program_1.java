package treeset;

import java.util.*;

public class Program_1 {
	public static void main(String args[]) {
//		TreeSet ts1=new TreeSet();
//		ts1.add(20);
//		ts1.add(10);
//		ts1.add(30);
//		ts1.add(50);
//		ts1.add(40);
//		System.out.println(ts1);    // [10, 20, 30, 40, 50]
		
//		TreeSet ts2=new TreeSet();
//		ts2.add(10);
//		ts2.add(20);
//		ts2.add("Java");
//		ts2.add(98.87f);
//		ts2.add(true);
//		System.out.println(ts2);    // ClassCastException
		
		
//		TreeSet<Integer> ts2=new TreeSet<Integer>();
//		ts2.add(10);
//		ts2.add(20);
//		ts2.add("Java");  // Error
//		ts2.add(98.87f);   // Error
//		ts2.add(true);   // Error
//		System.out.println(ts2);
		
		// Boxing of the object
		ArrayList al=new ArrayList();
		/// Array values can be storedcin the arrayList is getting 
		/// stored in the format of the object
		/// by doing auto boxing
		al.add(10);   // al.add(new Integer(10))
		al.add(20);
		al.add("JAVA");   // al.add(new String("JAVA"))
		al.add(63.56f);    // al.add(new Float(63.56f))
		al.add(true);         // al.add(new Boolean(true))
		System.out.println(al);
	}
}
