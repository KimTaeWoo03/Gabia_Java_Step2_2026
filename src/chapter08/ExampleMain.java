package chapter08;

import java.util.Scanner;

public class ExampleMain {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);

		Example[] calculators = { new CalPlus(), new CalMinus() };

		System.out.println("정수 A를 입력");
		int a = s.nextInt();
		System.out.println("정수 B를 입력");
		int b = s.nextInt();
		
		// 방법 1
		for (Example calc : calculators) {
			System.out.println("Result: " + calc.getResult(a, b));
		}
		System.out.println();

		// 메서드 활용방법 2
		int plus = calc(new CalPlus(), a, b);
		System.out.println("두수의 합: " + plus);
		int minus = calc(new CalPlus(), a, b);
		System.out.println("두수의 차: " + minus);
	}// main

	public static int calc(Example c1, int a, int b) {
		
		return c1.getResult(a, b);
	}
}
