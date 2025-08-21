package collection_1;

import java.util.PriorityQueue;

public class Program_4 {
	public static void main(String args[]) {
		// For storing the Integer value
		PriorityQueue<Integer> pq1=new PriorityQueue<Integer>();
		pq1.add("Java");
		pq1.add(10);
		pq1.add(98.87f);
		pq1.add(true);
		System.out.println(pq1);
		
		// For storing the String value
		PriorityQueue<String> pq2=new PriorityQueue<String>();
		pq2.add("Java");
		pq2.add(10);
		pq2.add(98.87f);
		pq2.add(true);
		System.out.println(pq2);
	}
}
