package chapter14.treeset;

import java.util.Set;
import java.util.TreeSet;

public class TreeSetMain_01 {
	public static void main(String[] args) {

		Set<String> treeSet = new TreeSet<String>();

		// 요소추가
		treeSet.add("Ap");
		treeSet.add("Ad");
		treeSet.add("TT");

		// 중복 허용 X
		treeSet.add("TT");
		
		if (treeSet.contains("Ad")) {
			System.out.println("Ad is in the treeSet");
		}

		// 요소 삭제
		treeSet.remove("Orange");
		System.out.println("After remove: " + treeSet);

		System.out.println("treeSet: " + treeSet);

	}
}
