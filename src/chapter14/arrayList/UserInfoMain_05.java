package chapter14.arrayList;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class UserInfoMain_05 {

	public static void main(String[] args) {

		ArrayList<UserInfo> arr = new ArrayList<UserInfo>();

		while (true) {
			UserInfo ow= new UserInfo();
			
			
			System.out.print("아이디 생성(exit입력시 종료) : ");
			Scanner sc = new Scanner(System.in);
			ow.setId(sc.next());
			if(ow.getId().equals("exit")){
			System.out.println("프로그램 종료됩니다.");
				break;
			}
			
			
			System.out.print("패스워드 입력 : ");
			ow.setPwd(sc.nextInt());
			arr.add(ow);
			Iterator<UserInfo> it = arr.iterator();
			ow = it.next();
			
			System.out.println(ow.getId());
			System.out.println(ow.getPwd());
		}

	}
}
