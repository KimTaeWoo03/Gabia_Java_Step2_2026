package chapter11;

import java.util.Scanner;

public class EnumMain_08 {

	public enum Item {
		Start, Pause, Exit // static final 생략 -> 0,1,2
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		while(true) {
		System.out.print("숫자를 입력하세요[0:게임시작, 1:일시정지, 2:게임종료] :  ");

		int n = sc.nextInt();
		
		Item start = Item.Start;
		Item pause = Item.Pause;
		Item exit = Item.Exit;
		
		if(n == start.ordinal()) {
			System.out.println("게임이 시작됩니다.");
		}else if(n==pause.ordinal()) {
			System.out.println("게임이 일시정지");
		}else{if(n==exit.ordinal()) {
			System.out.println("게임이 종료됩니다.");
			return;
		}else {
			System.out.println("서비스 지원이 없는 번호");
		}
			
		}	
		}
	}
}
