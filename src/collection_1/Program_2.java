package collection_1;

import java.util.*;

public class Program_2 {
	public static void main(String args[]) {
		PriorityQueue pq=new PriorityQueue();
		pq.add(10);
		pq.add(20);
		pq.add("java");
		pq.add(984.94f);
		pq.add(true);
		pq.add('A');
		System.out.println(pq);   // Exception - ClassCastException
	}
}
