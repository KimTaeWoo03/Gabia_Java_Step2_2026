package chapter15.hashmap;

import java.util.Collections;
import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;

public class HashMapMain05 {
	public static void main(String[] args) {

		// Hashtable 객체 생성 및 데이터 추가
		Map<String, Integer> inventory = Collections.synchronizedMap(new HashMap<>());

		// 상품명과 재고 수량을 키와 값으로 Hashtable 에 추가
		inventory.put("apple", 50);
		inventory.put("Mango", 21);
		inventory.put("grape", 43);
		inventory.put("orange", 60);

		// 상품 재고 출력
		System.out.println("----------HashMap 출력(순서 무작위)---------");
		for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
			System.out.println(entry.getKey() + " : " + entry.getValue());
		}

		// 특정 삼품의 재고 확인
		Scanner scan = new Scanner(System.in);
		System.err.println("\n 재고를 확인할 상품명 입력");
		String product = scan.nextLine(); // Key

		if (inventory.contains(product)) {
			System.out.println(product + "의 재고는 :" + inventory.get(product) + "개 입니다");
		} else {
			System.out.println("없어요");
		}
		// 상품의 재고 업데이트
		System.out.print("\n재고를 업데이트할 상품명을 입력하세요: ");
		String updateProduct = scan.nextLine(); // key(Mango)

		if (inventory.contains(updateProduct)) {
			System.out.println("추가할 수량");
			int addQuantity = scan.nextInt(); // value(50)
			inventory.put(updateProduct, inventory.get(updateProduct) + addQuantity);
			System.out.println(updateProduct + "의 재고는 현재 " + inventory.get(updateProduct));
		} else {
			System.out.println("재고 X");
			System.out.println("수량 입력 : ");
			int addQuantity = scan.nextInt();
			inventory.put(updateProduct, addQuantity);
		}

	}
}
