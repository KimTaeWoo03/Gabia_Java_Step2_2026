package chapter10.Multilnterface;

import java.util.Scanner;

public class SchedulerMain_01 {
	private static final char[] Scheduler = null;

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		outer : while(true) {
			System.out.println();
			System.out.println("R or r : 한명씩 차례로 할당");
			System.out.println("L or l : 쉬고 있거나 대기가 가장 적은 상담원에게 할당");
			System.out.println("P or p : 업무 skill 값이 높은 상담원에게 할당");
			System.out.println("S or s : 종료");
			System.out.print("전화 상담 방식을 선택하세요 : ");
			
			
			// toUpperCase(): 대소문자 구분 X
			char input = sc.next().toUpperCase().charAt(0);

			switch (input) {
			case 'R':
				new RoundRobin().getNextCall();
				break;
			case 'L':
				new PriorityAllocation().getNextCall();
				break;
			case 'P':
				new LeastJob().getNextCall();
				break;
			case 'S':
				System.out.println("종료합니다");
				break outer;
			default:
				System.out.println("지원하지 않는 서비스 입니다.");
				break;
			}

		}
	}
}