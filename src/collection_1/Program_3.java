package collection_1;

import java.util.*;

public class Program_3 {
	public static void main(String args[]) {
		PriorityQueue pq=new PriorityQueue();
//		pq.add("Java");
//		pq.add("SQL");
//		pq.add("HTML");
//		pq.add("CSS");
		System.out.println(pq);   // [CSS, HTML, Java, SQL]
		pq.add("Java");
		pq.add("Sql");
		pq.add("hTML");
		pq.add("CSS");
		System.out.println(pq);
	}
}
