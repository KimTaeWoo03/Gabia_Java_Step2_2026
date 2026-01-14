package chapter14;

import java.util.HashSet;
import java.util.Set;

public class HashSetMain_02 {
	public static void main(String[] args) {

		Set<String> hashSet = new HashSet<String>();

		// 요소 추가
		hashSet.add("Apple");
		hashSet.add("Banana");
		hashSet.add("Cherry");
		hashSet.add("Manggo");
	
	
		System.out.println(hashSet);
		
		if(hashSet.contains("Banana")) {
			System.out.println("Banana is in the HashSet");
		}
		
		// 요소 삭제
		hashSet.remove("Apple");
		System.out.println(hashSet);
	}
}
