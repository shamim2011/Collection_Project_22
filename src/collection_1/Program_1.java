package collection_1;
import java.util.*;
public class Program_1 {
	public static void main(String args[]) {
		PriorityQueue pq=new PriorityQueue();
		pq.add(40);
		pq.add(50);
		pq.add(20);
		pq.add(10);
		pq.add(30);
		System.out.println(pq);   // [10, 20, 40, 50, 30]
		pq.add(5);
		System.out.println(pq);   // [5, 20, 10, 50, 30, 40]
	}
}
