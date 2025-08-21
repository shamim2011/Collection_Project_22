package SortObject;

import java.util.*;

public class Program_2 {
	public static void main(String[] args) {
		ArrayDeque ad=new ArrayDeque();
		ad.add(10);
		ad.add(30);
		ad.add(40);
		ad.add(50);
		ad.add(20);
		System.out.println("ad->"+ad);   // ad->[10, 30, 40, 50, 20]
		
		ArrayList al=new ArrayList();
		al.addAll(ad);
		Collections.sort(al);
		System.out.println("al->"+al);   // al->[10, 20, 30, 40, 50]
		
		ad.clear();
		ad.addAll(al);
		System.out.println("ad->"+ad);   ///  al->[10, 20, 30, 40, 50]
	}
}
