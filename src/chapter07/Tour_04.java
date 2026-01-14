package chapter07;

import java.util.Iterator;
import java.util.Scanner;

import chapter08.A_03;

public class Tour_04 {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		System.out.println("관광객 수 : ");
		int n = scan.nextInt();

		// 초기화를 통해서 참조 메모리 확보 (Guide 의 객체 객수)
		// guide.guest[0] ~ guide.guest[4]
		Guide guide = new Guide(n);

		System.out.println();
		System.out.println("관광객 등록");

		// 이름 성별
		for (int i = 0; i < n; i++) {
			System.out.println("입력");
			String name = scan.next();
			guide.guest[i].setName(name);

			System.out.println("입력");
			String gender = scan.next();
			guide.guest[i].setName(name);
		} // for
		System.out.println();

		// while
		outer:while (true) {
			System.out.println("1. 관광객 정보");
			System.out.println("2. 목적지 변경");
			System.out.println("3. 종료");
			System.out.print("선택>> ");

			int select = scan.nextInt();

			switch (select) {
			case 1:
				for (int i = 0; i < n; i++) {
					System.out.println((i + 1) + ". 이름:" + guide.guest[i].getName());
					System.out.println((i + 1) + ". 성별:" + guide.guest[i].getGender());
					System.out.println((i + 1) + ". 목적지:" + Guide.getPoint());
				}
				break;
			case 2:
				System.out.println("변경");
				Guide.point = scan.next();
				System.out.println(Guide.point + "로 변경 되었습니다.");
				System.out.println("===========================");
				break;
			case 3:
				System.out.println("시스템 종료");
				break outer;
			} //switch
		
		}// while
	}
}
