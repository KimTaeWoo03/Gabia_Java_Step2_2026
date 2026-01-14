package chapter15.hashmap;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.Iterator;


public class HashMapMain_01 {
	public static void main(String[] args) {
		Map<String,Integer> map = new HashMap<String, Integer>();
		
		map.put("고 수", 30);
		map.put("서 근", 10);
		map.put("이 현", 80);
		map.put("김 우", 50);
		System.out.println("총 Entry 수 : " + map.size());
	
		//객체 찾기
		System.out.println("\n이 정: " + map.get("김 우"));
		System.out.println();
		
		//객체 키 모두 받기
		Set<String> keySet = map.keySet();
		//iterator 라는 반복구조로 형변환
		Iterator<String> keyIterator = keySet.iterator();
		
		while(keyIterator.hasNext()) {
			String key = keyIterator.next();
			Integer value =map.get(key);
			System.out.println(key + " : " + value);
		}//while
	
		//삭제
		map.clear();
		System.out.println("총 Entry 수 : " + map.size());
		
	}
}

