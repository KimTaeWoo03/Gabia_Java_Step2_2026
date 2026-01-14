package chapter15.treemap;

import java.util.Comparator;
import java.util.TreeMap;

public class TreeMapComparator {

	public static void main(String[] args) {
	
		//Comparator 사용 : key 내림차순
		TreeMap<String, Integer> scoreMap = new TreeMap<>(Comparator.reverseOrder());

		
		scoreMap.put(1003, 66);
		scoreMap.put(1002, 26);
		scoreMap.put(1001, 77);
		
		System.out.println("전체 출력" + scoreMap);
		
		// TreeMap 메서드
		System.out.println("가장 큰 학생 번호 : " + scoreMap.firstKey());
		System.out.println("가장 작은 학생 번호 : " + scoreMap.lastKey());
	}

}
