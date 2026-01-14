package chapter14.linkedLisk;

import java.util.LinkedList;

public class LinkedList_02 {
	
	public static void main(String[] args) {
		
		LinkedList<String> myList = new LinkedList<String>();

		myList.add("A");
		myList.add("B");
		myList.add("C");
		System.out.println(myList);
		
		myList.add(1,"D");
		System.out.println(myList);
		
		myList.add(2,"E");
		System.out.println(myList);
	
		myList.addLast("T");
		System.out.println(myList);
		System.out.println(myList.removeFirst());
		System.out.println(myList);
	}
}
